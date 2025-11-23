package com.finhub.profile_service.repository.impl;

import com.finhub.profile_service.entity.Profile;
import com.finhub.profile_service.repository.ProfileCriteriaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository // đánh dấu đây là bean repository, Spring sẽ quản lý
public class ProfileCriteriaRepositoryImpl implements ProfileCriteriaRepository {

    @PersistenceContext
    private EntityManager em; // EntityManager để thao tác với JPA/Hibernate

    @Override
    public Page<Profile> search(String keyword, Boolean isActive, Pageable pageable) {
        CriteriaBuilder cb = em.getCriteriaBuilder(); // tạo CriteriaBuilder để xây dựng query

        // ---------------- Query chính ----------------
        CriteriaQuery<Profile> cq = cb.createQuery(Profile.class); // query trả về entity Profile
        Root<Profile> root = cq.from(Profile.class); // root đại diện cho bảng Profile

        // build predicate (điều kiện WHERE) riêng cho query chính
        List<Predicate> predicates = buildPredicates(cb, root, keyword, isActive);
        cq.select(root)
                .where(predicates.toArray(new Predicate[0])) // convert list -> array
                .orderBy(cb.asc(root.get("fullName"))); // sắp xếp theo fullName tăng dần

        // tạo TypedQuery và apply pagination
        TypedQuery<Profile> query = em.createQuery(cq);
        query.setFirstResult((int) pageable.getOffset()); // offset = số bản ghi bỏ qua
        query.setMaxResults(pageable.getPageSize()); // số bản ghi lấy
        List<Profile> results = query.getResultList(); // execute query

        // ---------------- Count query ----------------
        // tạo count query riêng (không reuse predicates cũ, tránh lỗi TableGroup)
        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        Root<Profile> countRoot = countQuery.from(Profile.class);
        List<Predicate> countPredicates = buildPredicates(cb, countRoot, keyword, isActive);
        countQuery.select(cb.count(countRoot)) // select count(*)
                .where(countPredicates.toArray(new Predicate[0]));
        Long total = em.createQuery(countQuery).getSingleResult(); // execute count query

        // trả về PageImpl với results, pageable, tổng số bản ghi
        return new PageImpl<>(results, pageable, total);
    }

    /**
     * Hàm buildPredicates: tạo danh sách điều kiện WHERE dựa vào keyword và isActive
     * Lưu ý: predicate phải tạo mới cho mỗi query (không reuse) để tránh lỗi Hibernate TableGroup
     */
    private List<Predicate> buildPredicates(CriteriaBuilder cb, Root<Profile> root, String keyword, Boolean isActive) {
        List<Predicate> predicates = new ArrayList<>();

        // nếu có keyword -> tìm theo fullName hoặc phoneNumber (không phân biệt chữ hoa/chữ thường)
        if (keyword != null && !keyword.isBlank()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            predicates.add(cb.or(
                    cb.like(cb.lower(root.get("fullName")), pattern),   // fullName LIKE '%keyword%'
                    cb.like(cb.lower(root.get("phoneNumber")), pattern) // phoneNumber LIKE '%keyword%'
            ));
        }

        // filter theo active nếu có
        if (isActive != null) {
            predicates.add(cb.equal(root.get("active"), isActive));
        }

        return predicates;
    }
}

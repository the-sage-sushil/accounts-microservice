package com.sushil.accounts.entity;

import java.time.LocalDateTime;

import com.sushil.accounts.audit.AuditAwareImpl;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Setter;
import lombok.ToString;
import lombok.Getter;

@MappedSuperclass
@EntityListeners(AuditAwareImpl.class)
@Setter @Getter @ToString
public class BaseEntity {

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @CreatedBy
    @Column(updatable = false)
    private String createdBy;

    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime updatedAt;

    @LastModifiedDate
    @Column(insertable = false)
    private String updatedBy;

}

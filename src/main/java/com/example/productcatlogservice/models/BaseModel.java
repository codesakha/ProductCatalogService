package com.example.productcatlogservice.models;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.id.GUIDGenerator;

import java.util.Date;
import java.util.UUID;

@Setter
@Getter
@MappedSuperclass
public abstract class BaseModel {
    @Id
    private Long id;

    //private UUID id;
    private Date createdAt;
    private Date lastUpdatedAt;
    private State status;

    public BaseModel(){
        this.createdAt = new Date();
        this.lastUpdatedAt = new Date();
        this.status = State.ACTIVE;
    }
}

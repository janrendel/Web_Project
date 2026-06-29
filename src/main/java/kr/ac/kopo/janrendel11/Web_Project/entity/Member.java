package kr.ac.kopo.janrendel11.Web_Project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Member {
    @Id
    private String id;
    private String password;
    private String name;
}

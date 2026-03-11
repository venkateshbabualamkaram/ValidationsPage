package in.venkyit.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Builder.Default;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name="AIT_USER_DTLS")
@Data
public class User_Dtls {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="USER_ID")
    private Integer userId;

    @Column(name="NAME")
    private String name;

    @Column(name="EMAIL")
    private String email;

    @Column(name="PHNO")
    private String phno;

    @Column(name="PWD")
    private String pwd;

    @Column(name="ACC_STATUS")
    private String accStatus;

    @OneToMany(mappedBy="user", cascade=CascadeType.ALL)
    @ToString.Exclude
    private List<StudentEnquires> enquires;
}

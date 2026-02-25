package nhom_8_CMP184.vaccination.entity;


@Entity
@Table(name = "person")
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private LocalDate dateOfBirth;
    private String gender;
    private String cccd;
    private String bhyt;
    private String phone;
    private String address;
}
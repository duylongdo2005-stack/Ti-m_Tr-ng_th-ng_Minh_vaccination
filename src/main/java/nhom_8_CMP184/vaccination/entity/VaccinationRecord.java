package nhom_8_CMP184.vaccination.entity;

@Entity
@Table(
    name = "vaccination_record",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"person_id", "vaccine_id", "doseNumber"})
    }
)
public class VaccinationRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person person;

    @ManyToOne
    @JoinColumn(name = "vaccine_id")
    private Vaccine vaccine;

    private int doseNumber;
    private LocalDate injectionDate;
    private String lotNumber;
    private String reactionNote;
}
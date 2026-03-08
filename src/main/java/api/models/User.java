package api.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data                // Generiše getere, setere, toString, equals, hashCode
@NoArgsConstructor   // Potrebno za Jackson (deserijalizaciju)
@AllArgsConstructor  // Olakšava kreiranje objekta u testu
public class User {
    private Integer id; // Integer umesto int jer ID može biti null pre nego što se kreira
    private String name;
    private String email;
    private String gender;
    private String status;
}
package it3180.team19.walletapi.dto.Identity;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LoginParam{
    String username;
    String password;
    String grant_type;
    String client_id;
    String client_secret;
    String scope;
}

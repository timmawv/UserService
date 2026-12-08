package avlyakulov.timur.userservice.converter;

import avlyakulov.timur.userservice.entity.UserStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Objects;

@Converter(autoApply = true)
public class UserStatusConverter implements AttributeConverter<UserStatus, String> {

    @Override
    public String convertToDatabaseColumn(UserStatus userStatus) {
        return Objects.nonNull(userStatus) ? userStatus.getStatus() : null;
    }

    @Override
    public UserStatus convertToEntityAttribute(String userStatus) {
        return Objects.nonNull(userStatus) && !userStatus.isBlank() ? UserStatus.valueOf(userStatus.toUpperCase()) : null;
    }
}

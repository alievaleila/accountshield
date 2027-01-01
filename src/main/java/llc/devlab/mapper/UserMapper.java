package llc.devlab.mapper;

import llc.devlab.domain.entity.User;
import llc.devlab.dto.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User user);
}

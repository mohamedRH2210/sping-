package tn.esprit.nomprenomclasse3.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.nomprenomclasse3.Domain.Agence;
import tn.esprit.nomprenomclasse3.web.dto.AgenceDTO;

@Mapper(componentModel = "spring")
public interface AgenceMapper {

    AgenceDTO toDto(Agence agence);
}

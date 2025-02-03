package edu.bbte.idde.prim2283.dataaccess;

import edu.bbte.idde.prim2283.model.Token;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TokenRepository extends JpaRepository<Token, Integer> {
}

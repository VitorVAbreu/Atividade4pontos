package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    @Query("SELECT a FROM Aluno a WHERE a.status = 'ATIVO' ")
    public List<Aluno> findByStatusAtivo();

    @Query("SELECT i FROM Aluno i WHERE i.status = 'INATIVO' ")
    public List<Aluno> findByStatusInativo();


    public List<Aluno> findByNomeContainingIgnoreCase(String nome);

   @Query("SELECT AVG(a.Enade) FROM Aluno a WHERE a.status = 'Ativo'")
    public Double findMediaEnadeAtivos();

    @Query(value = "SELECT * FROM aluno a WHERE a.enade >= (SELECT AVG(a2.enade) FROM aluno a2)", nativeQuery = true)
    List<Aluno> alunosMediaEnade();
}

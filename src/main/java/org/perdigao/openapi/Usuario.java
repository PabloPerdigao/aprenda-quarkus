package org.perdigao.monitoramento.openapi;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.time.LocalDateTime;

@Entity
public class Usuario  extends PanacheEntity {

    @Schema(description = "Nome completo do usuário")
    private String name;

    @Schema(minimum = "0", exclusiveMinimum = true, required = true)
    private Long Idade;

    // esconder atributo no swagger-ui
    @Schema(hidden = true)
    private LocalDateTime dataAtualizacaoDados;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getIdade() {
        return Idade;
    }

    public void setIdade(Long idade) {
        Idade = idade;
    }

    public LocalDateTime getDataAtualizacaoDados() {
        return dataAtualizacaoDados;
    }

    public void setDataAtualizacaoDados(LocalDateTime dataAtualizacaoDados) {
        this.dataAtualizacaoDados = dataAtualizacaoDados;
    }
}

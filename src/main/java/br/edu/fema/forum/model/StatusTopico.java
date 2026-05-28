package br.edu.fema.forum.model;

/**
 * Enum que representa os possíveis status de um tópico no fórum.
 *
 * Enum é usado quando temos um conjunto fixo de valores possíveis.
 */
public enum StatusTopico {

    /**
     * O tópico ainda não recebeu nenhuma resposta.
     */
    NAO_RESPONDIDO,

    /**
     * O tópico recebeu resposta, mas ainda não foi solucionado.
     */
    NAO_SOLUCIONADO,

    /**
     * O tópico já foi solucionado.
     */
    SOLUCIONADO,

    /**
     * O tópico foi fechado.
     */
    FECHADO;
}


package school.sptech;

public class DiscoEspecial extends Disco {

    private Boolean edicaoLimitada;
    private Integer numeroEdicao;
    private String conteudoExtra;

    public DiscoEspecial(Integer id, String titulo, String artista,
                         String genero, Integer ano, Double precoLocacao,
                         Boolean disponivel, Boolean edicaoLimitada,
                         Integer numeroEdicao, String conteudoExtra) {

        super(id, titulo, artista, genero, ano,
                precoLocacao, disponivel);

        this.edicaoLimitada = edicaoLimitada;
        this.numeroEdicao = numeroEdicao;
        this.conteudoExtra = conteudoExtra;
    }

    public Boolean getEdicaoLimitada() {
        return edicaoLimitada;
    }

    public void setEdicaoLimitada(Boolean edicaoLimitada) {
        this.edicaoLimitada = edicaoLimitada;
    }

    public Integer getNumeroEdicao() {
        return numeroEdicao;
    }

    public void setNumeroEdicao(Integer numeroEdicao) {
        this.numeroEdicao = numeroEdicao;
    }

    public String getConteudoExtra() {
        return conteudoExtra;
    }

    public void setConteudoExtra(String conteudoExtra) {
        this.conteudoExtra = conteudoExtra;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nedição limitada: " + edicaoLimitada +
                "\nnúmero da edição: " + numeroEdicao +
                "\nconteúdo extra: " + conteudoExtra;
    }
    public DiscoEspecial() {
    }

}


package school.sptech;

public class Disco {

    private Integer id;
    private String titulo;
    private String artista;
    private String genero;
    private Integer ano;
    private Double precoLocacao;
    private Boolean disponivel;

    public Disco(Integer id, String titulo, String artista,
                 String genero, Integer ano, Double precoLocacao,
                 Boolean disponivel) {

        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.genero = genero;
        this.ano = ano;
        this.precoLocacao = precoLocacao;
        this.disponivel = disponivel;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Double getPrecoLocacao() {
        return precoLocacao;
    }

    public void setPrecoLocacao(Double precoLocacao) {
        this.precoLocacao = precoLocacao;
    }

    public Boolean getDisponivel() {
        return disponivel;
    }

    public void setDisponivel(Boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nTítulo: " + titulo +
                "\nArtista: " + artista +
                "\nGênero: " + genero +
                "\nAno: " + ano +
                "\nPreço da locação: R$ " + precoLocacao +
                "\nDisponível: " + disponivel;
    }
    public Disco() {
    }
}

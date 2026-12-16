package com.bunnies.backend.model;
import jakarta.persistence.*;

@Entity
public class Bunny {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String apelido;
    private String email;
    private String bio;
    private String cor;
    private String bias;
    private String album;
    private String musica;

    public Bunny() { }

    public Bunny(String nome, String apelido, String email, String bio,
                 String cor, String bias, String album, String musica) {
        this.nome = nome;
        this.apelido = apelido;
        this.email = email;
        this.bio = bio;
        this.cor = cor;
        this.bias = bias;
        this.album = album;
        this.musica = musica;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getApelido() { return apelido; }
    public void setApelido(String apelido) { this.apelido = apelido; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public String getBias() { return bias; }
    public void setBias(String bias) { this.bias = bias; }

    public String getAlbum() { return album; }
    public void setAlbum(String album) { this.album = album; }

    public String getMusica() { return musica; }
    public void setMusica(String musica) { this.musica = musica; }
}
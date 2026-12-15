const botaoCadastrar = document.getElementById("botaoCadastrar");

function adicionarLinha(cartao, rotulo, valor) {
    const linha = document.createElement("p");
    linha.textContent = rotulo + ": " + valor;
    cartao.appendChild(linha);
}

botaoCadastrar.addEventListener("click", async function () {
    const nome = document.getElementById("nome").value.trim();
    const apelido = document.getElementById("nome_de_usuario").value.trim();
    const email = document.getElementById("email").value.trim();
    const bio = document.getElementById("bio").value.trim();
    const cor = document.getElementById("cor_bunnie").value;
    const bias = document.getElementById("member").value;
    const album = document.getElementById("album").value;
    const musica = document.getElementById("musica").value;

    const mensagem = document.getElementById("mensagem");
    const erros = [];

    if (nome === "") {
        erros.push("Informe seu nome.");
    }
    if (apelido === "") {
        erros.push("Informe seu apelido de Bunny.");
    }
    if (!email.includes("@") || !email.includes(".")) {
        erros.push("Informe um e-mail válido.");
    }
    if (bio.length > 100) {
        erros.push("A bio pode ter no máximo 100 caracteres.");
    }
    if (cor === "" || bias === "" || album === "" || musica === "") {
        erros.push("Escolha uma opção em todas as listas.");
    }

    if (erros.length > 0) {
        mensagem.textContent = erros.join(" ");
        mensagem.style.color = "#f7a8c4";
        return;
    }

    mensagem.textContent = "Enviando cadastro...";
    mensagem.style.color = "#a9c4ff";

    let numeroCarteirinha = "Indisponível";

    try {
        const resposta = await fetch("https://jsonplaceholder.typicode.com/posts", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ nome: nome, apelido: apelido, email: email, bias: bias })
        });

        if (resposta.ok) {
            const resultado = await resposta.json();
            numeroCarteirinha = resultado.id;
        }
    } catch (erro) {
        console.log("Não foi possível enviar o cadastro.");
    }

    const cartao = document.getElementById("bunnie_club_card");
    cartao.textContent = "";
    const cores = {
        Amarelo: "#ffe27a",
        Rosa: "#f7a8c4",
        Verde: "#a8e6b8",
        Branco: "#ffffff",
        Azul: "#a9c4ff"
    };
    cartao.style.borderColor = cores[cor];

    const lateral = document.createElement("div");
    lateral.className = "card_lateral";
    cartao.appendChild(lateral);

    const coelho = document.createElement("img");
    coelho.src = "img/coelho.png";
    coelho.alt = "Coelho do NewJeans";
    lateral.appendChild(coelho);

    const titulo = document.createElement("h2");
    titulo.textContent = "Bunnies Club Card";
    lateral.appendChild(titulo);

    const destaque = document.createElement("p");
    destaque.className = "card_apelido";
    destaque.textContent = "@" + apelido;
    lateral.appendChild(destaque);

    const dados = document.createElement("div");
    dados.className = "card_dados";
    cartao.appendChild(dados);

    adicionarLinha(dados, "Nome", nome);
    adicionarLinha(dados, "E-mail", email);
    adicionarLinha(dados, "Bio", bio === "" ? "Sem bio" : bio);
    adicionarLinha(dados, "Cor do Bunny", cor);
    adicionarLinha(dados, "Bias", bias);
    adicionarLinha(dados, "Álbum favorito", album);
    adicionarLinha(dados, "Música favorita", musica);
    adicionarLinha(dados, "Nº da carteirinha", numeroCarteirinha);

    const botaoVoltar = document.createElement("button");
    botaoVoltar.textContent = "Voltar ao cadastro";
    cartao.appendChild(botaoVoltar);

    botaoVoltar.addEventListener("click", function () {
        cartao.style.display = "none";
        document.getElementById("conteudo").style.display = "flex";
        document.getElementById("bias_esquerda").style.display = "none";
        document.getElementById("bias_direita").style.display = "none";
    });

    mensagem.textContent = "";
    document.getElementById("conteudo").style.display = "none";
    cartao.style.display = "grid";

    const nomeArquivo = bias.toLowerCase();
    const fotoEsquerda = document.getElementById("bias_esquerda");
    const fotoDireita = document.getElementById("bias_direita");

    fotoEsquerda.src = "img/" + nomeArquivo + "1.png";
    fotoDireita.src = "img/" + nomeArquivo + "2.png";
    fotoEsquerda.alt = bias;
    fotoDireita.alt = bias;

    fotoEsquerda.style.display = "block";
    fotoDireita.style.display = "block";
});
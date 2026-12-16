const API = 'https://www.gamerpower.com/api/giveaways';

const lista = document.querySelector('#lista-jogos');
const modelo = document.querySelector('#modelo-card');
const mensagemStatus = document.querySelector('#status');
const plataforma = document.querySelector('#plataforma');
const btnBuscar = document.querySelector('#btn-buscar');
const btnContraste = document.querySelector('#btn-contraste');
const raiz = document.documentElement;
const btnDiminuirFonte = document.querySelector('#btn-diminuir-fonte');
const btnAumentarFonte = document.querySelector('#btn-aumentar-fonte');
const btnPretoBranco = document.querySelector('#btn-preto-branco');
const btnVerMais = document.querySelector('#btn-ver-mais');
const quantidadePorVez = 6;

let jogosEncontrados = [];
let quantidadeExibida = 0;

const fonteMinima = 80;
const fonteMaxima = 150;
let tamanhoFonte = 100;

function criarCard(jogo, priorizarCapa = false) {
    const card = modelo.content.cloneNode(true);
    const capa = card.querySelector('.capa');
    const oferta = card.querySelector('.oferta');
    const whatsapp = card.querySelector('.whatsapp');

    const urlOferta = jogo.gamerpower_url || jogo.open_giveaway_url;

    card.querySelector('h3').textContent = jogo.title;
    card.querySelector('.plataformas').textContent = jogo.platforms;
    card.querySelector('.descricao').textContent = jogo.description;

    const urlCapa = jogo.thumbnail || jogo.image;

    if (urlCapa) {
        if (priorizarCapa) {
            capa.loading = 'eager';
            capa.fetchPriority = 'high';
        }

        capa.src = urlCapa;
    } else {
        capa.remove();
    }

    oferta.href = urlOferta;
    oferta.setAttribute('aria-label', `Ver oferta de ${jogo.title} (nova aba)`);

    const mensagem = `Olha este jogo grátis: ${jogo.title}\n${urlOferta}`;
    whatsapp.href = `https://wa.me/?text=${encodeURIComponent(mensagem)}`;
    whatsapp.setAttribute(
        'aria-label',
        `Compartilhar no WhatsApp: ${jogo.title} (nova aba)`
    );

    return card;
}

function mostrarMaisJogos(moverFoco = false) {
  const proximosJogos = jogosEncontrados.slice(
    quantidadeExibida,
    quantidadeExibida + quantidadePorVez
  );

  if (proximosJogos.length === 0) {
    btnVerMais.hidden = true;
    return;
  }

  const cards = proximosJogos.map((jogo, indice) =>
        criarCard(jogo, quantidadeExibida === 0 && indice === 0)
  );
  const primeiroLinkNovo = cards[0].querySelector('.oferta');

  lista.append(...cards);
  quantidadeExibida += proximosJogos.length;

  mensagemStatus.textContent =
    `Mostrando ${quantidadeExibida} de ${jogosEncontrados.length} ofertas.`;

  if (moverFoco) {
    primeiroLinkNovo.focus();
  }

  btnVerMais.hidden = quantidadeExibida >= jogosEncontrados.length;
}

async function buscarJogos() {
    const url = new URL(API);
    url.searchParams.set('type', 'game');
    url.searchParams.set('sort-by', 'date');

    if (plataforma.value) {
        url.searchParams.set('platform', plataforma.value);
    }

    btnBuscar.disabled = true;
    plataforma.disabled = true;
    lista.setAttribute('aria-busy', 'true');
    jogosEncontrados = [];
    quantidadeExibida = 0;
    btnVerMais.hidden = true;
    lista.replaceChildren();
    mensagemStatus.textContent = 'Buscando ofertas…';

    try {
        const resposta = await fetch(url);

        if (resposta.status === 201 || resposta.status === 204) {
            mensagemStatus.textContent = 'Nenhuma oferta ativa para esta plataforma.';
            return;
        }

        if (!resposta.ok) {
            throw new Error(`HTTP ${resposta.status}`);
        }

        const jogos = await resposta.json();

        if (!Array.isArray(jogos)) {
            throw new Error('Formato inesperado na resposta da API');
        }

        jogosEncontrados = jogos;

        if (jogosEncontrados.length === 0) {
            mensagemStatus.textContent = 'Nenhuma oferta ativa para esta plataforma.';
        } else {
            mostrarMaisJogos();
        }

    } catch (erro) {
        console.error('Erro ao consultar a GamerPower:', erro);
        mensagemStatus.textContent = 'Não foi possível carregar as ofertas. Tente novamente.';
    } finally {
        btnBuscar.disabled = false;
        plataforma.disabled = false;
        lista.setAttribute('aria-busy', 'false');
    }
}

btnBuscar.addEventListener('click', buscarJogos);
btnVerMais.addEventListener('click', () => mostrarMaisJogos(true));

btnContraste.addEventListener('click', () => {
  const ativo = document.body.classList.toggle('alto-contraste');
  btnContraste.setAttribute('aria-pressed', String(ativo));
});

function ajustarFonte(passo) {
  tamanhoFonte = Math.min(
    fonteMaxima,
    Math.max(fonteMinima, tamanhoFonte + passo)
  );

  raiz.style.fontSize = `${tamanhoFonte}%`;
  btnDiminuirFonte.disabled = tamanhoFonte === fonteMinima;
  btnAumentarFonte.disabled = tamanhoFonte === fonteMaxima;
}

btnDiminuirFonte.addEventListener('click', () => ajustarFonte(-10));
btnAumentarFonte.addEventListener('click', () => ajustarFonte(10));

btnPretoBranco.addEventListener('click', () => {
  const ativo = raiz.classList.toggle('preto-e-branco');
  btnPretoBranco.setAttribute('aria-pressed', String(ativo));
});

buscarJogos();
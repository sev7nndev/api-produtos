/**
 * Lógica do Sistema de Produtos
 * Integração com a API Spring Boot usando Fetch API
 */

const API_URL = "http://localhost:8080/produtos";

// Captura de elementos da página
const form = document.getElementById('produto-form');
const inputId = document.getElementById('produto-id');
const inputNome = document.getElementById('nome');
const inputDescricao = document.getElementById('descricao');
const inputPreco = document.getElementById('preco');
const inputQuantidade = document.getElementById('quantidade');
const btnSalvar = document.getElementById('btn-salvar');
const btnCancelar = document.getElementById('btn-cancelar');
const tituloForm = document.getElementById('titulo-form');
const listaProdutos = document.getElementById('lista-produtos');

// Carregar produtos ao abrir a página
document.addEventListener('DOMContentLoaded', carregarProdutos);

// Função para listar produtos
async function carregarProdutos() {
    try {
        const response = await fetch(API_URL);
        const produtos = await response.json();
        renderizarProdutos(produtos);
    } catch (error) {
        console.error("Erro ao carregar produtos:", error);
    }
}

// Função para inserir os produtos na tabela HTML
function renderizarProdutos(produtos) {
    listaProdutos.innerHTML = "";
    produtos.forEach(p => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td>${p.id}</td>
            <td>${p.nome}</td>
            <td>${p.descricao || '-'}</td>
            <td>R$ ${p.preco.toFixed(2)}</td>
            <td>${p.quantidade}</td>
            <td class="actions">
                <button class="btn btn-edit" onclick="editarProduto(${p.id})">Editar</button>
                <button class="btn btn-delete" onclick="deletarProduto(${p.id})">Excluir</button>
            </td>
        `;
        listaProdutos.appendChild(tr);
    });
}

// Função para Salvar (Criar ou Atualizar)
form.addEventListener('submit', async (e) => {
    e.preventDefault();

    const produtoData = {
        nome: inputNome.value,
        descricao: inputDescricao.value,
        preco: parseFloat(inputPreco.value),
        quantidade: parseInt(inputQuantidade.value)
    };

    const id = inputId.value;
    const method = id ? 'PUT' : 'POST';
    const url = id ? `${API_URL}/${id}` : API_URL;

    try {
        const response = await fetch(url, {
            method: method,
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(produtoData)
        });

        if (response.ok) {
            alert(id ? "Produto atualizado!" : "Produto cadastrado!");
            resetarFormulario();
            carregarProdutos();
        } else {
            const erro = await response.json();
            alert("Erro: " + JSON.stringify(erro));
        }
    } catch (error) {
        console.error("Erro ao salvar:", error);
    }
});

// Função para preencher o formulário para edição
async function editarProduto(id) {
    try {
        const response = await fetch(`${API_URL}/${id}`);
        const p = await response.json();

        inputId.value = p.id;
        inputNome.value = p.nome;
        inputDescricao.value = p.descricao;
        inputPreco.value = p.preco;
        inputQuantidade.value = p.quantidade;

        tituloForm.innerText = "Editando Produto #" + id;
        btnSalvar.innerText = "Salvar Alterações";
        btnCancelar.style.display = "inline-block";
        window.scrollTo(0, 0); // Sobe para o formulário
    } catch (error) {
        alert("Erro ao buscar dados do produto.");
    }
}

// Função para Cancelar Edição
btnCancelar.addEventListener('click', resetarFormulario);

function resetarFormulario() {
    form.reset();
    inputId.value = "";
    tituloForm.innerText = "Cadastrar Novo Produto";
    btnSalvar.innerText = "Salvar Produto";
    btnCancelar.style.display = "none";
}

// Função para Deletar
async function deletarProduto(id) {
    if (confirm("Tem certeza que deseja excluir o produto #" + id + "?")) {
        try {
            const response = await fetch(`${API_URL}/${id}`, { method: 'DELETE' });
            if (response.ok) {
                carregarProdutos();
            }
        } catch (error) {
            alert("Erro ao deletar.");
        }
    }
}

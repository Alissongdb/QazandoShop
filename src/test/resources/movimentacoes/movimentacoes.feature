# language: pt

@movimentacoes
Funcionalidade: Lancar uma movimentacao de estoque

  Cenario: Realizar uma movimentacao de estoque do tipo saida com sucesso
    Dado que possuo um produto cadastrado
      E que estou na tela de movimentacoes de estoque
      E seleciono o produto
      E seleciono o tipo da movimentacao saida
      E seleciono a quantidade do produto
      E seleciono o motivo da movimentacao
    Quando clico no botao registrar movimentacao
    Entao deve exibir a mensagem "Saída registrada com sucesso!"
    E deve aparecer o registro da movimentacao na grid

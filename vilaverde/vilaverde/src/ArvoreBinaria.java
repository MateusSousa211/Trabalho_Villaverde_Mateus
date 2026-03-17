import java.sql.SQLOutput;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ArvoreBinaria {
    Node raiz;

    public ArvoreBinaria(){
        raiz=null;
    }

    /*
  Função inserir:
Recebe um nó atual da árvore e um valor a ser inserido.

Se o nó atual for nulo, cria e retorna um novo nó com o valor informado.

Caso contrário:
- Se o valor for menor que o valor do nó atual, chama a função
  recursivamente para inserir na subárvore esquerda.
- Se o valor for maior que o valor do nó atual, chama a função
  recursivamente para inserir na subárvore direita.

Ao final, retorna o nó atual para manter a estrutura da árvore.
Valores iguais não são inseridos.
     */
    public Node inserir(Node atual, int valor){
         if (atual ==  null) {
             return new Node(valor);
         }

         if (valor < atual.valor){
            atual.esquerda = inserir(atual.esquerda , valor);
         }
         else if (valor > atual.valor){
             atual.direita =inserir(atual.direita , valor);
         }
         return atual;
    }

    /*
  A função inserirValor funciona como uma interface para o usuário utilizar
  o método inserir.
  Ela inicia o processo de inserção sempre a partir da raiz da árvore.
  Quando a árvore está vazia (raiz == null), a função inserir cria o primeiro
  nó, que se torna a raiz da árvore.
  Nas próximas chamadas, como a raiz já existe, o método inserir percorre
  recursivamente a árvore a partir da raiz até encontrar a posição correta
  para inserir o novo valor.
  */
    public void inserirValor(int valor){

        raiz = inserir(raiz, valor);
    }


    /*
    A função de altura primeiro verifica se a árvore existe, verificando se a raiz é nula. Caso seja nula, retorna 0, indicando que a árvore está vazia.
    Caso exista raiz, é criada uma fila que será usada para percorrer os nós da árvore nível por nível.
    A raiz é adicionada na fila e, enquanto a fila não estiver vazia, o algoritmo verifica quantos nós existem no nível atual através da variável tamanhoNivel.
    Em seguida, um laço for percorre todos os nós daquele nível, removendo cada nó da fila e adicionando seus filhos (esquerda e direita) na fila.
    Após processar todos os nós daquele nível, a variável altura é incrementada.
    O processo continua até que todos os níveis da árvore sejam percorridos.
     */
    public int altura(){

        if (raiz ==null){
            return 0;
        }
        Queue<Node> fila = new LinkedList<>();
        fila.add(raiz);
        int altura = 0;
            while (!fila.isEmpty()){
                int tamanhoNivel = fila.size();
                    for (int i =0 ; i < tamanhoNivel; i++ ){
                        Node atual = fila.poll();

                            if(atual.esquerda != null)
                                fila.add(atual.esquerda);

                            if(atual.direita != null)
                                fila.add(atual.direita);
                    }
                        altura++;
            }
                return altura;
    }

    // Imprime os valores da arvore na seguiente ordem Raiz → Esquerda → Direita
    public void preOrdem(Node no ){
        if(no != null ){
            System.out.println(no.valor + " ");
            preOrdem(no.esquerda);
            preOrdem(no.direita);
        }

    }

    //Imprime os valores da arvore na seguiente ordem Raiz Esquerda → Raiz → Direita
    public void inOrdem(Node no ){
        if (no != null){
            inOrdem(no.esquerda);
            System.out.println(no.valor +" ");
            inOrdem(no.direita);

        }
    }

    //Imprime os valores da arvore na seguiente ordem Esquerda → Direita → Raiz
    public void posOrdem(Node no){
        if (no != null){
            posOrdem(no.esquerda);
            posOrdem(no.direita);

            System.out.println(no.valor + " ");
        }
    }
    /* A função BFS verifica se a árvore possui raiz. Caso não tenha, a função retorna.
    Em seguida, cria uma fila (Queue) para armazenar os nós a serem visitados e adiciona a raiz.
    Enquanto a fila não estiver vazia, o algoritmo remove o primeiro nó da fila, imprime seu valor e adiciona seus filhos (esquerda e direita) na fila, caso existam.
    Esse processo continua até que todos os nós da árvore sejam visitados.
    */
    public void bfs() {
        if (raiz == null)
            return;

        Queue<Node> fila = new LinkedList<>();

        fila.add(raiz);

        while(!fila.isEmpty()){
            Node atual = fila.poll();
            System.out.println(atual.valor + " ");

            if(atual.esquerda != null)
                fila.add(atual.esquerda);

            if(atual.direita != null)
                fila.add(atual.direita);
        }



    }
    /*
    A função DFS verifica se a árvore possui raiz. Caso não tenha, a função retorna.
    Em seguida, cria uma pilha (Stack) para armazenar os nós a serem visitados e adiciona a raiz.
    Enquanto a pilha não estiver vazia, o algoritmo remove o nó do topo da pilha, imprime seu valor
    e adiciona seus filhos na pilha.
    Primeiro é adicionado o filho da direita e depois o da esquerda, para que o filho da esquerda
    seja processado primeiro, devido ao comportamento LIFO (último a entrar, primeiro a sair) da pilha.
    Esse processo continua até que todos os nós da árvore sejam visitados, seguindo a ordem
    Raiz → Esquerda → Direita (pré-ordem).
    */
    public void dfs(){
        if(raiz == null)
            return;

        Stack<Node> pilha = new Stack<>();

        pilha.push(raiz);

        while (!pilha.isEmpty()){
            Node atual = pilha.pop();
            System.out.println(atual.valor + " ");

            if (atual.direita != null)
                pilha.push(atual.direita);

            if (atual.esquerda != null)
                pilha.push(atual.esquerda);
        }

    }

    /*
    A função buscar realiza uma busca recursiva em uma árvore binária de busca (BST).
    Se o nó atual for nulo, significa que o valor não foi encontrado na árvore, então retorna false.
    Se o valor buscado for igual ao valor do nó atual, retorna true.
    Caso contrário:
    - Se o valor for menor que o valor do nó atual, a função é chamada recursivamente
      para a subárvore esquerda.
    - Se o valor for maior, a função é chamada recursivamente para a subárvore direita.
    O processo continua até encontrar o valor ou até atingir um nó nulo.
*/
    public boolean buscar(Node no, int valor){
        if( no == null)
            return false;
        if (valor == no.valor)
            return true;
        if(valor < no.valor)
            return buscar(no.esquerda, valor);
        else
            return buscar(no.direita, valor);


    }




}



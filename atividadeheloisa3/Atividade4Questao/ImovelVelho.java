
package Atividade4Questao;

/**
 *
 * @author BILSÃ
 */
class ImovelVelho extends Imovel {
    double desconto;

    double precoFinal() {
        return preco - desconto;
    }
}

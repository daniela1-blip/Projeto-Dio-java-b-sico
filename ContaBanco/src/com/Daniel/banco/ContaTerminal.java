package com.Daniel.banco;
import java.util.Scanner;
public class ContaTerminal {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		
		int numero;
		String agencia;
		String nomeCliente;
		float  saldo;
		
		System.out.println("Por favor, digite o número da Agência!! ");
		agencia = leia.next();
		
		System.out.println("Agora por favor, insira seu nome: ");
		nomeCliente = leia.next();
		
		System.out.println("Agora, insira seu saldo disponível: ");
		saldo = leia.nextFloat();
		
		System.out.println("Agora insira o número da sua conta: ");
		numero = leia.nextInt();
		
		System.out.printf(
			    "Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %d e seu saldo %.2f já está disponível para saque.",
			    nomeCliente, agencia, numero, saldo
			);

		
		
		
	}

}

package org.example.baekjoon.BOJ2230;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader( new InputStreamReader( System.in ) );
		StringTokenizer st = new StringTokenizer( br.readLine(), " " );

		int N = Integer.parseInt( st.nextToken() );
		int M = Integer.parseInt( st.nextToken() );

		int[] numbers = new int[N];

		for ( int i = 0; i < N; i++ ) {
			numbers[i] = Integer.parseInt( br.readLine() );
		}

		Arrays.sort( numbers );
		int pointer1 = 0;
		int pointer2 = 0;
		int minDiff = Integer.MAX_VALUE;
		while ( pointer1 < N && pointer2 < N ) {
			if ( pointer1 == pointer2 ) {
				pointer1++;
			}
			else {
				int diff = Math.abs( numbers[pointer1] - numbers[pointer2] );
				if ( diff > M ) {
					minDiff = Math.min( minDiff, diff );
					pointer2++;
				}
				else if ( diff < M ) {
					pointer1++;
				}
				else {
					minDiff = diff;
					break;
				}
			}
		}

		System.out.println( minDiff );
	}
}

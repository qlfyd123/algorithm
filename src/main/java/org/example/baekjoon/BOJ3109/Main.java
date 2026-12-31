package org.example.baekjoon.BOJ3109;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	private static int R, C;
	private static int stride;
	private static int[] directions;
	private static boolean[] available;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(
				new InputStreamReader(System.in)
		);

		StringTokenizer st = new StringTokenizer(br.readLine());

		R = Integer.parseInt(st.nextToken());
		C = Integer.parseInt(st.nextToken());

		stride = C + 2;
		directions = new int[]{1 - stride, 1, 1 + stride};

		available = new boolean[(R + 2) * stride];

		for (int i = 0; i < R; i++) {
			String line = br.readLine();
			int start = encode(i, 0);

			for (int j = 0; j < C; j++) {
				available[start + j] = line.charAt(j) == '.';
			}
		}

		int answer = 0;

		for (int i = 0; i < R; i++) {
			if (dfs(encode(i, 0), 0)) {
				answer++;
			}
		}

		System.out.println(answer);
	}

	private static int encode(int x, int y) {
		return (x + 1) * stride + y + 1;
	}

	private static boolean dfs(int position, int col) {
		// 건물인 경우와 이미 방문한 경우 모두 필터링
		if (!available[position]) {
			return false;
		}

		available[position] = false;

		// 격자 끝에 도달한 경우
		if (col == C - 1) {
			return true;
		}

		for (int direction : directions) {
			if (dfs(position + direction, col + 1)) {
				return true;
			}
		}

		return false;
	}
}
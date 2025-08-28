package com.arraytwo;

import java.io.*;

public class ArrayEx05 {
	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] subname = { "국어점수", "영어점수", "수학점수" };
		int sub[][] = new int[3][subname.length + 1]; // 0: 첫번째 사람, 1: 두번째 사람, 2: 세번째 사람
		// 국어점수, 영어점수, 수학점수, 총점

		float[] avg = new float[3];

		for (int k = 0; k < sub.length; k++) {
			System.out.println(k + 1 + "번째 사람");
			for (int i = 0; i < sub[k].length - 1; i++) {
				do {
					System.out.print(subname[i] + ":");
					sub[k][i] = Integer.parseInt(br.readLine()); // 각 과목별 점수 입력

				} while (sub[k][i] < 0 || sub[k][i] > 100);
				// 입력받은 과목의 총점을 구함
				sub[k][sub[k].length - 1] += sub[k][i]; // (총점자리)sub[3] += sub[i] - 다시 공간을 맟줘주기 위해 -1을 붙임 -
			} // end for(i)
				// 한 사람의 평균을 구함
			avg[k] = sub[k][sub[k].length - 1] / (float) sub[k].length - 1;
			System.out.println("총점 : " + sub[k][sub[k].length - 1]);
			System.out.printf("평균 : %.3f%n", avg[k]);
		} // end for(k)

		for (int k = 0; k < sub.length; k++) {

		}

	}

}

package ushtrime;

import java.util.ArrayList;

public class ushtrime1 {

	public static void main(String[] args) {
		/*
		 * nese te duhen per mi pervu numrat:
		 * 
		 * 0.33333333 - me 4 shifra rrumbullakim 
		 * 128.4 - me 2 shifra rrumbullakim
		 * 0.67899 - me 4 shifra rrumbullakim
		 *
		 */

		double numri = 128.4; // numri
		String numriChars = "" + numri;
		ArrayList<Integer> lista = new ArrayList<>();
		int k = 0; // indeksi i "."
		int rrumbullakso = 2; // sa shifra me mbet mbas "." gjate rrumbullaksimit

		for (int i = 0; i < numriChars.length(); i++) { // e gjan & e run indeksin e "."
			if (numriChars.charAt(i) == '.') {
				k = i;
			}
		}

		lista.add(Integer.valueOf(numriChars.substring(0, k))); // e shton numrin para "." ne list

		for (int i = k + 1; i < numriChars.length(); i++) {

			lista.add(Integer.valueOf("" + numriChars.charAt(i))); // i shton numrat pas "." ne list

		}

		System.out.println("Numri origjinal: " + numriChars);

		String paraPike = "" + numriChars.substring(0, k); // e run gjatsin e numrit para pikes qe ne for loop posht me
															// u ndal qaty

		for (int i = lista.size() - 2; i >= k - paraPike.length(); i--) {

			if (lista.get(i + 1) >= 5) { // nese ma e madhe ose baraz me 5 shtoja 1 ne te majt

				lista.set(i, lista.get(i) + 1);
				lista.remove(i + 1);

				if (lista.get(i) == 10 && i > k) { // nese ka 10 mas pike baje 0 edhe shtoja 1 ne te majt
					lista.remove(i);
					lista.set(i - 1, lista.get(i - 1) + 1);
					lista.add(0);
				}

			} else {
				lista.remove(i + 1); // heke numrin e fundit nese <5
			}

			numriChars = "";
			for (int j = 0; j < lista.size(); j++) { // i kthen numrat e listes ne stringun numriChars
				numriChars += lista.get(j);
			}

			// pjesa qe e kam ndrryshu VVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVV

			if (lista.size() == 1 && rrumbullakso == 0) {
				System.out.println(numriChars); // printon numrin e fundit qe ka mbet

			} else if (lista.size() > rrumbullakso) { // per sa kohe qe lista eshte ma e madhe se 1 numer ka me printu =
														// numrin para pike + pika + numrat mas pikes

				numriChars = numriChars.substring(0, k) + '.' + numriChars.substring(k, numriChars.length());
				System.out.println(numriChars);

			} else if (rrumbullakso - k < 0 && lista.size() == 1) {

				numriChars = "" + lista.get(0);
				lista.remove(0);

				for (int j = 0; j < numriChars.length(); j++) {
					lista.add(Integer.valueOf("" + numriChars.charAt(j)));
				}
				// qtu o 1,2,8
				// 1 1>3-2
				numriChars = "";
				for (int j = lista.size() - 2; j >= lista.size() - rrumbullakso; j--) {
					// 1 2 8 = 0 1 2
					if (lista.get(j + 1) >= 5) {
						lista.set(j + 1, 0);
						lista.set(j, lista.get(j) + 1);
					} else {
						lista.remove(j + 1);
					}
				}
				for (int j = 0; j < lista.size(); j++) {
					numriChars += lista.get(j);
				}
				System.out.println(numriChars);
			}

		}

	}

}
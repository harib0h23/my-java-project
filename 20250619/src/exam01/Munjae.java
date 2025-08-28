package exam01;

/*n명이 참가하는 끝말잇기 게임프로그램

처음시작단어는 '아버지'

n명의 참가자들은 순서대로 자신의 단어를 입력
끗말잇기에서 끝말이 틀린 경우 게임을 끝내고, 게임에서 진 참가자를 화면에 출력

프로그램에서는 시간 지연은 구현하지 않음
그렇지만 참가자들이 스스로 시간을 제어보는 것도 좋겠다.

이문제의 핵심은 여러개의 객체와 배열을 사용하는 것.


메인함수를 포함한 WordApp클래스와 각 선수를 나타내는 Player 객체를 배열로 생성함
Player클래스는 게임 참가자의 이름 필드와 사용자로부터 단어를 입력받는 메소드 getWordFromUser()
끝말잇기의 성공여부와 게임을 지속할지를 판별하는 checkSuccess()메소드를 구현한다.

문자열의 마지막 문자와 첫번쨰 문자는 다음과 같은 방법으로 알아 낼 수 있음.

String word = '아버지';
int LastIndex = word.length() - 1;                    //마지막 문자에 대한 인덱스
char LastChar = word.charAt(lastIndex);         // 마지막 문자
char firstChar = word.charAt(0);                     // 첫번째 문자
*/

public class Munjae {

}

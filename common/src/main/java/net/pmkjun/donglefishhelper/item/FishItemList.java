package net.pmkjun.donglefishhelper.item;

import net.minecraft.network.chat.Component;

public class FishItemList {
    private static final int COMMON = 0;
    private static final int UNCOMMON = 1;
    private static final int RARE = 2;
    private static final int EPIC = 3;
    private static final int LEGENDARY = 4;
    private static final int MYTHIC = 5;

    public static final String[] COMMMON_FISH_LIST = {"잉어","대왕 대구","참치","석화","태양 물고기","송어","그린 새우","새우","그린 물고기",
            "얼음 물고기","용암 물고기","마그마 물고기","핑크 조개","딸기 붕어빵","소다 붕어빵","옥붕어","철붕어","레드 새우","블루 새우","멸치",
            "녹조 멸치","그레이 오카리나","퍼플 오카리나","녹조 멀록","삐진 복어","실러캔스","레드 오징어","퍼플 오징어","레드 해파리","깨구락지",
            "미니 불가사리","블루 불가사리","퍼플탱","옵시디언 피라냐","프리즘 엔젤피쉬","문어","빙해파리","빙해마","프리즈머린 장어","불꽃 베타",
            "크림슨 버블 물고기","가시고기","블루 니모","황금 랍스터","블루 뱀장어"};
    public static final String[] UNCOMMON_FISH_LIST = {"구라미","디스커스","엔젤피쉬","베타","버터플라이","비단잉어","분홍해마","카디널",
            "사자 물고기","산호 물고기","옵시디언 물고기","퍼플화염 물고기","로시 물고기","슬라임 물고기","버블껌 물고기","블루 조개","황금 붕어빵",
            "금붕어","황금 새우","랍스터","태양 멸치","황금 오카리나","핑크 멀록","멀록","삐진 블루 복어","황금 오징어","블루 해파리","흙 깨구락지",
            "황금 불가사리","블루 산호","메기","갑옷물고기","가자미","개구리","야광어","먹물 오징어","고등어","닌자물고기","무늬어"};
    public static final String[] RARE_FISH_LIST = {"퍼플 버터플라이","퍼플 장어","해파리","녹색해마","황금 꽃게","블루탱","피라냐","새꼬리 민태",
            "도미","버블 물고기","자리돔속","코랄 물고기","잔디 물고기","황금 조개","레드 구라미","뒤틀린 장어","불꽃 해파리","불꽃해마","황금 문어","불가사리","상어","녹조 니모"};
    public static final String[] EPIC_FISH_LIST = {"레드 니모","퍼플 랍스터","황금 멸치","황금 멀록","삐진 황금 복어","녹조 뱀장어","황금 해파리",
            "황금 깨구락지","피카어","분홍성게","아지르","개복치","화이트 엔젤","황금 뱀장어","레드 산호","황금 산호"};
    public static final String[] LEGENDARY_FISH_LIST = {"어젯밤 라면먹은 김봉식","니모","소라게","귀여운 상어","무지개 새우","머쉬룸 젤리문어","퍼플 젤리문어","무지개 해마","만타 가오리"};
    public static final String[] MYTHIC_FISH_LIST = {"아마테라스","아야나미","히비키","이치고","이노리","쿠루미","나미","나츠미","쿄코","시마카제","시노이","자야","제로투","코토리"};

    public static FishType getFishType(Component itemComponent){
        for (String fishName : FishItemList.MYTHIC_FISH_LIST) {
            if (itemComponent.getString().equals(fishName)) {
                return FishType.MYTHIC;
            }
        }
        for (String fishName : FishItemList.LEGENDARY_FISH_LIST) {
            if (itemComponent.getString().equals(fishName)) {
                return FishType.LEGENDARY;
            }
        }
        for (String fishName : FishItemList.EPIC_FISH_LIST) {
            if (itemComponent.getString().equals(fishName)) {
                return FishType.EPIC;
            }
        }
        for (String fishName : FishItemList.RARE_FISH_LIST) {
            if (itemComponent.getString().equals(fishName)) {
                return FishType.RARE;
            }
        }
        for (String fishName : FishItemList.UNCOMMON_FISH_LIST) {
            if (itemComponent.getString().equals(fishName)) {
                return FishType.UNCOMMON;
            }
        }
        for (String fishName : FishItemList.COMMMON_FISH_LIST) {
            if (itemComponent.getString().equals(fishName)) {
                return FishType.COMMON;
            }
        }
        return null;
    }

    public static FishType getFishType(String itemname){
        for (String fishName : FishItemList.MYTHIC_FISH_LIST) {
            if (itemname.equals(fishName)) {
                return FishType.MYTHIC;
            }
        }
        for (String fishName : FishItemList.LEGENDARY_FISH_LIST) {
            if (itemname.equals(fishName)) {
                return FishType.LEGENDARY;
            }
        }
        for (String fishName : FishItemList.EPIC_FISH_LIST) {
            if (itemname.equals(fishName)) {
                return FishType.EPIC;
            }
        }
        for (String fishName : FishItemList.RARE_FISH_LIST) {
            if (itemname.equals(fishName)) {
                return FishType.RARE;
            }
        }
        for (String fishName : FishItemList.UNCOMMON_FISH_LIST) {
            if (itemname.equals(fishName)) {
                return FishType.UNCOMMON;
            }
        }
        for (String fishName : FishItemList.COMMMON_FISH_LIST) {
            if (itemname.equals(fishName)) {
                return FishType.COMMON;
            }
        }
        return null;
    }

    /*public static String getFishName(Component message){
        for (String fishName : FishItemList.MYTHIC_FISH_LIST) {
            if (message.getString().contains(fishName)) {
                return fishName;
            }
        }
        for (String fishName : FishItemList.LEGENDARY_FISH_LIST) {
            if (message.getString().contains(fishName)) {
                return fishName;
            }
        }
        for (String fishName : FishItemList.EPIC_FISH_LIST) {
            if (message.getString().contains(fishName)) {
                return fishName;
            }
        }
        for (String fishName : FishItemList.RARE_FISH_LIST) {
            if (message.getString().contains(fishName)) {
                return fishName;
            }
        }
        for (String fishName : FishItemList.UNCOMMON_FISH_LIST) {
            if (message.getString().contains(fishName)) {}
        }
        for (String fishName : FishItemList.COMMMON_FISH_LIST) {
            if (message.getString().contains(fishName)) {
                return fishName;
            }
        }
        return null;
    }*/


}

# ModUiFixes (NeoForge)

**Summary (EN):** Makes hardcoded English UI text in popular tech and magic mods translatable (NeoForge 1.21.1 and 26.1.2). Korean included.

**요약 (KO):** 여러 모드에서 영어로 고정된 화면 문구를 번역할 수 있게 합니다 (NeoForge 1.21.1, 26.1.2). 한국어 번역 포함.

---

## English

Mod UI Fixes is a small client-side mod for NeoForge modpacks. Several mods draw parts of their screens from fixed English text instead of translation keys, so a resource pack cannot change it. This mod switches those spots to translation keys. It adds no blocks, items or recipes.

**What is fixed depends on your Minecraft version.** Pick the file that matches it.

### Minecraft 1.21.1

**McJtyLib mods (RFTools, XNet and others)**
* GUI labels, buttons, toggle buttons, window tooltips and item tooltip lines can be translated. Each piece of text is looked up as a `moduifixes.mcjty.<original text>` key.
* The "\<Press F1 for help>" line in item tooltips can be translated.
* Item icons in filter tooltips no longer overlap the tooltip text, and the empty space left at the bottom of those tooltips is removed.

**Custom Machinery**
* Requirement ranges in JEI, such as a recipe's temperature ("Greater than 450.0", "Between 1 and 5", "Any"), can be translated through `moduifixes.custommachinery.range.*` keys.
* Blocks in a machine's structure list show the mod that adds them, for example `Casing (Mekanism)`, so blocks with the same name can be told apart.

**Refined Types**
* Resource type names such as Soul and Source now use Refined Types' own translation keys, in JEI and in storage screens. Types without a key, such as FE, keep their original name.

**Mekanism + JEI**
* Fluid and chemical gauges in Mekanism's JEI recipes respond to clicks again. Left-click shows recipes and right-click shows uses, like any other JEI ingredient. Before, only the R and U keys worked on gauges.

### Minecraft 26.1.2 (made for FTB Evolution 2)

**Anima**
* Deity screens (Pantheon, god creation, shrine journeys, Priest Rod abilities), shrine and priest messages, Cosmic God attack warnings.
* Souls, spells, spell books, astral projection HUD, item tooltips.
* JEI: Soul Infusion, Soul Sources, Blow Molding, Golem Part Assembler, Soul Forge, Circuit Stamper.

**Neo Vitae**
* Dungeon Seal information, Ritual Designer messages and tooltip.
* JEI athanor bonuses and meteor ritual details, guidebook recipe page labels.

**Nodeworks**
* Device screens (Network Controller, Terminal, Inventory Terminal, Diagnostic, Processing, Crafting Core and more).
* Storage and Transfer card settings, item tooltips, crafting script errors.

**Architectural Building Wand**
* Radial menu, build mode and Planner screens, Totem and Infuser screens.
* Build, erase and Planner Mode messages.

**Stellaris**
* Tablet planet information, wiki application, boss cinematics, pumpjack.
* A resource pack can replace the English wiki pages per language with `assets/<namespace>/wiki/<language>/<path>.md`. Translated pages are not included in the mod.

**Chisel**
* Builder's handbook guide titles and descriptions.

### Languages
* A **Korean** translation is included.
* For another language, add the `moduifixes.*` keys to a resource pack. When a key is missing, the original English text is shown. Key formats are described on GitHub ([1.21.1](https://github.com/Strawberry-Sushi/moduifixes-1.21.1), [26.1.2](https://github.com/Strawberry-Sushi/moduifixes-26.1.2)).
* This mod only covers hardcoded text. Item names and other text that already use translation keys are translated by resource packs as usual.

### Client and server
* **Client:** required.
* **Server:** not needed, and players without the mod can still join. On 26.1.2, messages sent by a dedicated server stay in English.

### Requirements
* No required dependencies. Each fix applies only when its mod is installed; if a mod is missing or has changed, that fix is skipped.
* **1.21.1:** NeoForge 21.1 or newer. Tested with McJtyLib 1.21-9.0.21, Custom Machinery 0.10.74, Refined Types 1.21.1-0.3.2, Mekanism 1.21.1-10.7.19.85, JEI 19.69.0.456.
* **26.1.2:** NeoForge 26.1.2. Built against Anima 1.0.3, Nodeworks 0.11.3, Architectural Building Wand 1.3.2, Neo Vitae 1.1.60, Stellaris 2.0.11, Chisel 26.1.2.22.

### License
Copyright (c) 2026 StrawberrySushi_

[LGPL-3.0-only](https://www.gnu.org/licenses/lgpl-3.0.html). You may include this mod in any modpack. If you distribute a modified version, you must publish its source under the same license. 1.21.1 versions up to 1.3.2 were released under MIT.

---

## 한국어

Mod UI Fixes는 NeoForge 모드팩용 작은 클라이언트 전용 모드입니다. 일부 모드는 화면 문구를 번역 키가 아닌 영어 문자열로 직접 그려서 리소스팩으로는 바꿀 수 없습니다. 이 모드는 그런 곳이 번역 키를 읽도록 바꿉니다. 블록, 아이템, 레시피는 추가하지 않습니다.

**고치는 대상은 마인크래프트 버전마다 다릅니다.** 버전에 맞는 파일을 받으세요.

### 마인크래프트 1.21.1

**McJtyLib 기반 모드 (RFTools, XNet 등)**
* GUI 라벨, 버튼, 토글 버튼, 창 툴팁, 아이템 툴팁 줄을 번역할 수 있습니다. 각 문구는 `moduifixes.mcjty.<원문>` 키로 찾습니다.
* 아이템 툴팁의 "\<Press F1 for help>" 줄을 번역할 수 있습니다.
* 필터 툴팁에서 아이템 아이콘이 글자 위에 겹치지 않고, 툴팁 아래쪽에 생기던 빈칸도 없어집니다.

**Custom Machinery**
* JEI에 나오는 레시피 조건 범위(예: 온도 "Greater than 450.0", "Between 1 and 5", "Any")를 `moduifixes.custommachinery.range.*` 키로 번역할 수 있습니다.
* 기계의 구조물 목록에 블록마다 그 블록을 추가한 모드 이름이 함께 나옵니다(예: `Casing (Mekanism)`). 이름이 같은 블록도 구별할 수 있습니다.

**Refined Types**
* Soul, Source 같은 자원 종류 이름이 JEI와 저장 장치 화면에서 Refined Types의 번역 키를 사용합니다. FE처럼 키가 없는 종류는 원래 이름이 그대로 나옵니다.

**Mekanism + JEI**
* Mekanism JEI 레시피의 유체·화학물질 게이지를 다시 클릭할 수 있습니다. 다른 JEI 재료처럼 왼쪽 클릭은 레시피, 오른쪽 클릭은 용도를 보여 줍니다. 전에는 게이지에서 R, U 키만 통했습니다.

### 마인크래프트 26.1.2 (FTB Evolution 2 기준)

**Anima**
* 신 관련 화면(판테온, 신 만들기, 성소 순례, 사제 지팡이 권능), 성소·사제 메시지, 우주신 공격 경고.
* 영혼, 주문, 주문서, 유체 이탈 HUD, 아이템 설명.
* JEI: 영혼 주입, 영혼 공급원, 블로우 성형, 골렘 부품 조립기, 영혼 대장간, 회로 스탬퍼.

**Neo Vitae**
* 던전 봉인 정보, 의식 설계기 메시지와 설명.
* JEI 아타노르 추가 생산과 운석 의식 정보, 가이드북 조합법 라벨.

**Nodeworks**
* 장치 화면(네트워크 컨트롤러, 터미널, 인벤토리 터미널, 진단, 가공, 제작 코어 등).
* 저장·전송 카드 설정, 아이템 설명, 제작 스크립트 오류.

**Architectural Building Wand**
* 방사형 메뉴, 건축 모드와 플래너 화면, 토템과 주입기 화면.
* 건축·삭제·플래너 모드 메시지.

**Stellaris**
* 태블릿 행성 정보, 위키 앱, 보스 연출 자막, 펌프잭.
* 영어 위키 본문은 리소스팩의 `assets/<namespace>/wiki/<언어>/<경로>.md`로 언어별 교체가 가능합니다. 번역된 본문은 모드에 들어 있지 않습니다.

**Chisel**
* 건축가 핸드북 안내서의 제목과 설명.

### 언어
* **한국어** 번역이 들어 있습니다.
* 다른 언어는 리소스팩에 `moduifixes.*` 키를 추가하면 됩니다. 키가 없으면 원래 영어가 나옵니다. 키 형식은 GitHub에 설명되어 있습니다([1.21.1](https://github.com/Strawberry-Sushi/moduifixes-1.21.1), [26.1.2](https://github.com/Strawberry-Sushi/moduifixes-26.1.2)).
* 이 모드는 코드에 박힌 문구만 다룹니다. 아이템 이름처럼 원래 번역 키를 쓰는 문구는 리소스팩으로 번역합니다.

### 클라이언트와 서버
* **클라이언트:** 필수입니다.
* **서버:** 필요 없고, 모드가 없는 플레이어도 접속할 수 있습니다. 26.1.2에서 전용 서버가 보내는 메시지는 영어로 남습니다.

### 요구 사항
* 꼭 필요한 선행 모드는 없습니다. 설치된 대상 모드에만 적용되며, 모드가 없거나 바뀌었으면 그 수정만 건너뜁니다.
* **1.21.1:** NeoForge 21.1 이상. 테스트한 버전은 McJtyLib 1.21-9.0.21, Custom Machinery 0.10.74, Refined Types 1.21.1-0.3.2, Mekanism 1.21.1-10.7.19.85, JEI 19.69.0.456.
* **26.1.2:** NeoForge 26.1.2. 기준 버전은 Anima 1.0.3, Nodeworks 0.11.3, Architectural Building Wand 1.3.2, Neo Vitae 1.1.60, Stellaris 2.0.11, Chisel 26.1.2.22.

### 라이선스
Copyright (c) 2026 StrawberrySushi_

[LGPL-3.0-only](https://www.gnu.org/licenses/lgpl-3.0.html). 모드팩에 자유롭게 넣을 수 있습니다. 수정한 버전을 배포할 때는 같은 라이선스로 소스를 공개해야 합니다. 1.21.1 버전 1.3.2까지는 MIT로 배포했습니다.

# ModUiFixes (NeoForge 26.1.2)

Mod UI Fixes is a small mod for NeoForge 26.1.2 modpacks. It was made for **FTB Evolution 2**, but works in any 26.1.2 pack that has the mods it patches.

Several mods draw text from fixed English strings instead of translation keys, so a resource pack cannot translate it. This mod switches those spots to translation keys. It adds no blocks, items or recipes.

[한국어 설명](#한국어)

### Features

Every line below was fixed English text that a resource pack could not change. It is now looked up as a `moduifixes.text.<original English text>` key. Korean is included for all of them.

#### Magic

**Anima**
* **Pantheon screen:** "Pantheon", "No god has been made in this world yet.", "✦ most worshipped: its priests may invoke its power".
* **God creation:** the Deity Fabricator screen ("Create a god", "God name", sacred item, blessing, curse, sound and shrine colour help) and its messages ("The fabricator must stand on Soul Stone", "A new god has risen").
* **Journeys screen:** "Click a shrine to travel there.", "You have no worship left. Worship to travel.".
* **Priest Rod screen:** the power, curse and blessing list with targets, range, duration, cost, cooldown and requirements, plus devotion and worship totals.
* **Shrine and priest messages:** offering setup ("Place Offering Plates on three sides"), becoming devout or a priest, travel between shrines, and why a power, curse or blessing did nothing.
* **Cosmic God fight:** every attack warning ("SUPERNOVA · Beware the collapsing star", "EVENT HORIZON · Jump over the expanding ring!" and more).
* **Souls:** bottling a free soul, the soul filter screen of machines ("Filter workers", "Keep", "Use").
* **Astral projection and possession:** the HUD ("Body", "Host", "Astral Form", "Leave host", "Possess") and messages such as "There is no room for your body.".
* **Spells:** the spell screen, spell book messages and Soul Focus hint.
* **Items:** tooltips of the Priest Rod, crystal armor, projection items, Ring of Power and village detector, and the golem cargo screen.
* **JEI:** Soul Infusion (including the plinth directions), Soul Sources, Blow Molding, Golem Part Assembler, Soul Forge and Circuit Stamper.

**Neo Vitae**
* **Dungeon Seal:** key and portal information, room and depth thresholds, "The Foreman: ALIVE at …".
* **Ritual Designer:** corner selection, scan results, "CONFLICT: This pattern matches existing ritual:" and its tooltip.
* **JEI:** athanor bonus outputs ("Raw Spiritus Bonus", "Spiritus Boost" and the chance explanation) and meteor ritual catalyst, outputs, cost, explosion and size.
* **Guidebook recipe pages:** "Tier", "EV", "Spiritus:", "Drain:", "Downgrade Catalyst:", "Target:" labels.

#### Automation and building

**Nodeworks**
* **Diagnostic screen:** tabs, topology, node details, CPUs, terminals, handlers, live errors and jobs.
* **Inventory Terminal:** search, sort, layout, filter and auto-pull settings, and connection states such as "No Link Crystal", "Out of Range" and "Network Unreachable".
* **Device screens:** Network Controller, Terminal, Instruction Set, Processing Set, Processing Handler, Multi-Processing Handler, Crafting Core, Craft Requester and antennas.
* **Cards and world devices:** Storage and Transfer card settings (including the filter rule help), Breaker, Placer, User, Variable, Export Chest, Import Chest and Storage Meter screens.
* **Shared widgets:** channel, face and redstone pickers, job status and color picker.
* **Item tooltips:** cards, Link Crystal, Network Wrench, Portable Inventory Terminal and terminal blocks.
* **Script errors:** crafting and processing handler failures, such as "No Crafting CPU on the network." or "Handler '{}' failed", and LuaCode errors in the guidebook.

**Architectural Building Wand**
* **Screens:** the build mode screen and radial menu (shapes, erase, build), planner options and vision range, required materials, Planner Totem, Arcane Totem and Arcane Infuser.
* **Build and erase messages:** "Selection is too far away.", "Not enough blocks! Need {}", "Building {} blocks with {} tier...", wand mana, cooldown and durability.
* **Planner Mode:** entering and leaving the zone, "Eraser Mode ON/OFF", plan limits and Planner Totem levels.

#### Space

**Stellaris**
* **Tablet:** planet information ("Planet:", "Dimension:", "Gravity:", "Has Oxygen:") and the wiki application.
* **Cinematics:** Heart of Luna and Star Crawler titles ("THE HEART GOES STILL", "THE LUNAR ABOMINATION") and the skip hints.
* **Pumpjack:** "Oil Level".
* **Wiki pages:** the server sends them in English. A resource pack can replace any page per language with `assets/<namespace>/wiki/<language>/<path>.md`. The mod itself does not include translated pages.

#### Decoration

**Chisel**
* **Builder's handbook:** the titles and descriptions of the guides, such as "Weathered Castle", "Desert Temple" and "Ocean Sanctuary".

### Languages
* A **Korean** translation is included.
* For another language, add the `moduifixes.*` keys to a resource pack, or put `<language>.json` in `assets/moduifixes/lang/`. The easiest way is to copy `ko_kr.json` and change only the values.
* The key must match the original text exactly, including spaces, letter case and `§` color codes. `{}` stands for a variable part; the translation refers to them as `{}` in order, or as `{0}`, `{1}` to reorder them.
* Without a translation the original English text is shown.
* This mod only covers hardcoded text. Item names and other text that already use translation keys are translated by resource packs as usual.

### Client and server
* **Client:** required.
* **Server:** not needed. The patches only run on the client. In single player, messages from the game's built-in server are translated too; messages sent by a dedicated server stay in English.
* Players without the mod can still join, and see the original English.

### Requirements
* Minecraft 26.1.2, NeoForge 26.1.2
* No required dependencies. Each fix applies only when its mod is installed; if a mod is missing or has changed, that fix is skipped.
* Built against: Anima 1.0.3, Nodeworks 0.11.3, Architectural Building Wand 1.3.2, Neo Vitae 1.1.60, Stellaris 2.0.11, Chisel 26.1.2.22

### License
Copyright (c) 2026 StrawberrySushi_

[LGPL-3.0-only](https://www.gnu.org/licenses/lgpl-3.0.html). You may include this mod in any modpack. If you distribute a modified version, you must publish its source under the same license.

## Screenshots

Left: without the mod. Right: with Mod UI Fixes 1.0.0. The game language is Korean in both.

### Anima: Soul Infusion in JEI and the Priest Rod tooltip
![Anima: Soul Infusion in JEI and the Priest Rod tooltip](art/compare/side/01_anima.png)

### Nodeworks: Network Wrench tooltip
![Nodeworks: Network Wrench tooltip](art/compare/side/02_nodeworks.png)

### Architectural Building Wand: radial menu
![Architectural Building Wand: radial menu](art/compare/side/03_building_wand.png)

### Neo Vitae: Ritual Designer tooltip
![Neo Vitae: Ritual Designer tooltip](art/compare/side/04_neovitae.png)

### Stellaris: planet information
![Stellaris: planet information](art/compare/side/05_stellaris.png)

### Chisel: builder's handbook
![Chisel: builder's handbook](art/compare/side/06_chisel.png)

## Building

Run `./gradlew build` (on Windows, `gradlew.bat build`) with JDK 25. The jar is written to `build/libs/moduifixes-<version>-neoforge-26.1.2.jar`.

When a target mod updates, run these from the repository root with the pack's `mods` folder:

* `python -I tools/targets.py <mods>` regenerates the mixin target class list.
* `python -I tools/strings.py <mods> <out>` lists the English strings of those classes.
* Add translations to `src/main/resources/assets/moduifixes/lang/ko_kr.json`.

---

## 한국어

[전후 비교 스크린샷](#screenshots)

Mod UI Fixes는 NeoForge 26.1.2 모드팩용 작은 모드입니다. **FTB Evolution 2**를 위해 만들었지만, 대상 모드를 쓰는 26.1.2 팩이면 어디서든 적용됩니다.

일부 모드는 문구를 번역 키가 아닌 영어 문자열로 직접 표시해서 리소스팩으로는 바꿀 수 없습니다. 이 모드는 그런 곳이 번역 키를 읽도록 바꿉니다. 블록, 아이템, 레시피는 추가하지 않습니다.

### 기능

아래 문구는 모두 코드나 데이터에 영어로 고정되어 리소스팩으로 바꿀 수 없던 것입니다. 이제 `moduifixes.text.<영어 원문>` 번역 키를 사용하며, 한국어 번역이 모두 들어 있습니다.

#### 마법

**Anima**
* **판테온 화면:** "Pantheon", "No god has been made in this world yet.", "✦ most worshipped: its priests may invoke its power".
* **신 만들기:** 신 제작기 화면("Create a god", "God name", 성물·축복·저주·소리·성소 색 설명)과 그 메시지("The fabricator must stand on Soul Stone", "A new god has risen").
* **순례 화면:** "Click a shrine to travel there.", "You have no worship left. Worship to travel.".
* **사제 지팡이 화면:** 권능·저주·축복 목록의 대상, 범위, 지속 시간, 비용, 재사용 대기시간, 요구 조건, 그리고 신앙심과 숭배 횟수.
* **성소와 사제 메시지:** 제물 배치 안내("Place Offering Plates on three sides"), 신자·사제가 될 때, 성소 간 이동, 권능·저주·축복이 발동하지 않은 이유.
* **우주신 전투:** 모든 공격 경고("SUPERNOVA · Beware the collapsing star", "EVENT HORIZON · Jump over the expanding ring!" 등).
* **영혼:** 떠도는 영혼 담기, 기계의 영혼 필터 화면("Filter workers", "Keep", "Use").
* **유체 이탈과 빙의:** HUD("Body", "Host", "Astral Form", "Leave host", "Possess")와 "There is no room for your body." 같은 메시지.
* **주문:** 주문 화면, 주문서 메시지, 영혼 초점구 안내.
* **아이템:** 사제 지팡이, 수정 방어구, 투영 아이템, 권능의 반지, 마을 탐지기의 설명과 골렘 짐 화면.
* **JEI:** 영혼 주입(받침대 방향 포함), 영혼 공급원, 블로우 성형, 골렘 부품 조립기, 영혼 대장간, 회로 스탬퍼.

**Neo Vitae**
* **던전 봉인:** 열쇠와 포탈 정보, 방·깊이 조건, "The Foreman: ALIVE at …".
* **의식 설계기:** 모서리 지정, 탐색 결과, "CONFLICT: This pattern matches existing ritual:", 아이템 설명.
* **JEI:** 아타노르 추가 생산("Raw Spiritus Bonus", "Spiritus Boost"와 확률 설명), 운석 의식의 촉매·결과물·비용·폭발·크기.
* **가이드북 조합법 쪽:** "Tier", "EV", "Spiritus:", "Drain:", "Downgrade Catalyst:", "Target:" 라벨.

#### 자동화와 건축

**Nodeworks**
* **진단 화면:** 탭, 연결 구조도, 노드 정보, CPU, 터미널, 처리기, 실시간 오류, 작업 목록.
* **인벤토리 터미널:** 검색, 정렬, 배치, 필터, 자동 회수 설정과 "No Link Crystal", "Out of Range", "Network Unreachable" 같은 연결 상태.
* **장치 화면:** 네트워크 컨트롤러, 터미널, 명령 세트, 가공 세트, 가공 처리기, 다중 가공 처리기, 제작 코어, 제작 요청기, 안테나.
* **카드와 월드 장치:** 저장·전송 카드 설정(필터 규칙 도움말 포함), 파괴기, 설치기, 사용기, 변수, 내보내기·가져오기 상자, 저장량 측정기 화면.
* **공용 위젯:** 채널·면·레드스톤 선택, 작업 상태, 색상 선택기.
* **아이템 설명:** 카드, 링크 수정, 네트워크 렌치, 휴대용 인벤토리 터미널, 터미널 블록.
* **스크립트 오류:** "No Crafting CPU on the network.", "Handler '{}' failed" 같은 제작·가공 처리 실패 메시지와 가이드북의 LuaCode 오류.

**Architectural Building Wand**
* **화면:** 건축 모드 화면과 방사형 메뉴(모양, 지우기, 짓기), 플래너 설정과 표시 범위, 필요 재료, 플래너 토템, 비전 토템, 비전 주입기.
* **건축·삭제 메시지:** "Selection is too far away.", "Not enough blocks! Need {}", "Building {} blocks with {} tier...", 지팡이의 마나·재사용 대기·내구도.
* **플래너 모드:** 구역 출입, "Eraser Mode ON/OFF", 설계 한도, 플래너 토템 레벨.

#### 우주

**Stellaris**
* **태블릿:** 행성 정보("Planet:", "Dimension:", "Gravity:", "Has Oxygen:")와 위키 앱.
* **연출 장면:** Heart of Luna와 Star Crawler의 제목("THE HEART GOES STILL", "THE LUNAR ABOMINATION")과 건너뛰기 안내.
* **펌프잭:** "Oil Level".
* **위키 본문:** 서버가 영어로 보냅니다. 리소스팩에 `assets/<namespace>/wiki/<언어>/<경로>.md`를 넣으면 언어별로 바꿀 수 있습니다. 번역된 본문은 이 모드에 들어 있지 않습니다.

#### 장식

**Chisel**
* **건축가 핸드북:** "Weathered Castle", "Desert Temple", "Ocean Sanctuary" 같은 안내서의 제목과 설명.

### 언어
* **한국어** 번역이 들어 있습니다.
* 다른 언어는 리소스팩에 `moduifixes.*` 키를 추가하거나 `assets/moduifixes/lang/`에 `<언어>.json`을 넣으면 됩니다. `ko_kr.json`을 복사해 값만 바꾸는 것이 가장 쉽습니다.
* 키는 공백, 대소문자, `§` 색상 코드까지 원문과 똑같아야 합니다. `{}`는 바뀌는 부분이며, 번역에서는 순서대로 `{}`로 쓰거나 `{0}`, `{1}`로 순서를 바꿀 수 있습니다.
* 번역이 없으면 원래 영어가 나옵니다.
* 이 모드는 코드에 박힌 문구만 다룹니다. 아이템 이름처럼 원래 번역 키를 쓰는 문구는 리소스팩으로 번역합니다.

### 클라이언트와 서버
* **클라이언트:** 필수입니다.
* **서버:** 필요 없습니다. 수정은 클라이언트에서만 작동합니다. 싱글플레이에서는 내장 서버가 보내는 메시지도 번역되지만, 전용 서버가 보내는 메시지는 영어로 남습니다.
* 모드가 없는 플레이어도 접속할 수 있고, 영어 원문이 보입니다.

### 요구 사항
* Minecraft 26.1.2, NeoForge 26.1.2
* 꼭 필요한 선행 모드는 없습니다. 설치된 대상 모드에만 적용되며, 모드가 없거나 바뀌었으면 그 수정만 건너뜁니다.
* 기준 버전: Anima 1.0.3, Nodeworks 0.11.3, Architectural Building Wand 1.3.2, Neo Vitae 1.1.60, Stellaris 2.0.11, Chisel 26.1.2.22

### 라이선스
Copyright (c) 2026 StrawberrySushi_

[LGPL-3.0-only](https://www.gnu.org/licenses/lgpl-3.0.html). 모드팩에 자유롭게 넣을 수 있습니다. 수정한 버전을 배포할 때는 같은 라이선스로 소스를 공개해야 합니다.

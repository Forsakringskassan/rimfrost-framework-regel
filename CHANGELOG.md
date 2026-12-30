# rimfrost-framework-regel changelog

Changelog of rimfrost-framework-regel.

## 1.8.1 (2026-12-30)

### Bug Fixes

-  bump rimfrost-framework-handlaggning-adapter to 2.1.0, rimfrost-framework-referensdata-interface to 1.2.0, rimfrost-framework-sid-adapter to 0.1.0 ([3dab6](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/3dab6a3cdfd5f4a) Ulf Slunga)  

## 1.8.0 (2026-12-29)

### Features

-  lägg till dep-check workflow för interna beroenden ([9e836](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/9e836c66d07a393) Ulf Slunga)  

### Dependency updates

- update forsakringskassan/.github digest to 28e041c ([5c6c7](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/5c6c7867623a656) renovate[bot])  
- update dependency org.awaitility:awaitility to v4.4.0 ([da138](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/da13817e5cacc1f) renovate[bot])  
- update forsakringskassan/.github digest to 1c8b290 ([484c6](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/484c68e775cc73b) renovate[bot])  
## 1.7.2 (2026-12-03)

### Bug Fixes

-  Bump rimfrost-framework-regel-asyncapi to 2.0.0 ([5a1f5](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/5a1f5c10cd24938) Lars Persson)  

## 1.7.1 (2026-11-30)

### Bug Fixes

-  update test helpers to support per-request handlaggningInstanceBaseUrl ([f4210](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/f421032e00561e0) Ulf Slunga)  

## 1.7.0 (2026-11-27)

### Features

-  add per-request handlaggningInstanceBaseUrl support (FRALL-FR-07) ([9d149](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/9d1492c465b4cd1) Ulf Slunga)  

## rimfrost-1_3 (2026-11-19)

## 1.6.2 (2026-11-19)

### Bug Fixes

-  bump rimfrost-framework-sid-adapter to 0.0.4 ([6262a](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/6262a2a6421cfc8) Ulf Slunga)  
-  **deps**  update dependency se.fk.rimfrost.framework.handlaggning:rimfrost-framework-handlaggning-adapter to v1.2.9 ([a878f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/a878fa99fe0c907) renovate[bot])  

### Dependency updates

- update forsakringskassan/.github digest to cbc0db8 ([45750](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/457507c7906dc47) renovate[bot])  
## 1.6.1 (2026-11-06)

### Bug Fixes

-  vänta på kvittens från Kafka för regelsvar och kasta vidare fel (FKPOC-1320) ([c1dbd](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/c1dbd8ca00d4d59) julolsso)  
-  logga regelsvar som Kafka nekar i stället för att tappa dem tyst (FKPOC-1320) ([e09f6](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e09f6db44fe503c) julolsso)  

## 1.6.0 (2026-11-04)

### Features

-  Remove replyTo from RegelDataRequest ([b90a0](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/b90a0217b58f659) Lars Persson)  

## 1.5.0 (2026-11-02)

### Features

-  read optional processvyUrl from regel request (FKPOC-1158) ([012df](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/012df0030aba200) LisaWedin_Ductus)  

### Other changes


## 1.4.6 (2026-10-30)

### Bug Fixes

-  update workflows ([e307f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e307fc004b8981b) Nils Elveros)  

## 1.4.5 (2026-10-30)

### Bug Fixes

-  update handlaggning-adapter version ([e401e](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e401e4600370509) Nils Elveros)  
-  rename of SakfragaStallningstagande ([c7fff](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/c7fff13af7b66ab) Nils Elveros)  
-  remove duplicate getLastPutHandlaggning from WireMockHandlaggning ([7ff68](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/7ff68df40b20edc) Ulf Slunga)  
-  restore RegelUtils with updated model types and tests ([34e27](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/34e27d89796c5c7) Ulf Slunga)  
-  migrate to handlaggning adapter 1.2.5-SNAPSHOT breaking changes ([ba03c](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/ba03c5aa53c6d0d) Ulf Slunga)  

### Dependency updates

- update dependency org.immutables:value-processor to v2.12.3 ([e4ffd](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e4ffda1858d730a) renovate[bot])  
- update forsakringskassan/.github digest to cbd74f1 ([c93b7](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/c93b7d062e7feb6) renovate[bot])  
- update forsakringskassan/.github digest to bfb01f7 ([e33d9](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e33d93331902496) renovate[bot])  
## rimfrost-1_2 (2026-09-22)

## 1.4.4 (2026-09-22)

### Bug Fixes

-  Bump rimfrost-framework-regel-asyncapi to 1.1.4 ([0c300](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/0c300b4055f8d59) Ulf Slunga)  

## 1.4.3 (2026-09-15)

### Bug Fixes

-  Bump rimfrost-framework-handlaggning-adapter version ([e34b9](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e34b9977333b93a) Lars Persson)  

### Dependency updates

- update dependency org.apache.maven.plugins:maven-compiler-plugin to v3.16.0 ([5b47e](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/5b47eb96d694784) renovate[bot])  
- pin dependencies ([683d0](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/683d0f0733786c6) renovate[bot])  
## 1.4.2 (2026-09-03)

### Bug Fixes

-  Remove komplettering functionality from rimfrost-framework-regel ([a12b7](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/a12b75f45e4f3ef) Lars Persson)  

## 1.4.1 (2026-09-02)

### Bug Fixes

-  exclude inner test classes from test-jar (FKPOC-963) ([f0f88](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/f0f88ebab0d7f24) Ulf Slunga)  

## 1.4.0 (2026-09-01)

### Features

-  add shared ErbjudandeReferensdataTestService fixture (FKPOC-963) ([8d8c1](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/8d8c10a622e7df2) Ulf Slunga)  

## 1.3.4 (2026-09-01)

### Bug Fixes

-  use FRALL-FR-04.1 in CloudEventAttributesMapperTest DisplayName (FKPOC-961) ([bfe64](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/bfe64d542f71555) Ulf Slunga)  
-  add CloudEventAttributesMapperTest moved from manuell (FKPOC-961) ([3bafb](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/3bafb51d7c16e60) Ulf Slunga)  

## 1.3.3 (2026-09-01)

### Bug Fixes

-  compensate orphaned OUL task on storage failure (FKPOC-960) ([b52c2](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/b52c237d56ea299) Ulf Slunga)  
-  move config loading tests to core and add health test (FKPOC-949) ([58ac3](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/58ac30c62cb5490) Ulf Slunga)  

## 1.3.2 (2026-08-27)

### Bug Fixes

-  collapse KompletteringSvarServiceInterface to a single type parameter ([939b4](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/939b43c6a903531) Ulf Slunga)  

## 1.3.1 (2026-08-21)

### Bug Fixes

-  Store RegelDataRequest directly in KompletteringTillstand (FKPOC-947) ([b83fb](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/b83fb8938672ae8) Ulf Slunga)  

## 1.3.0 (2026-08-21)

### Features

-  Update KompletteringKontrollInterface Javadoc for new contract ([ac847](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/ac8472ba330424d) Ulf Slunga)  
-  Remove DefaultKompletteringKontroll — regler must provide their own bean ([59e68](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/59e68e5f6a76a14) Ulf Slunga)  
-  Add komplettering foundation — storage, OUL handler, timeout service, and REST controller (FKPOC-928) ([ad6ca](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/ad6cad994cd7cc3) Ulf Slunga)  

### Bug Fixes

-  small fixes ([64c81](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/64c81cfb1c983f1) Nils Elveros)  
-  tests ([776e2](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/776e2b39167e789) Nils Elveros)  
-  refactor common methods from manuell and maskinell ([410d1](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/410d1e945639b6d) Nils Elveros)  
-  **deps**  update dependency com.networknt:json-schema-validator to v1.5.9 ([0bc26](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/0bc265e72b9465d) renovate[bot])  
-  validate config against JSON Schema on startup (FR-02.3)(FR-02.2) ([f6b6b](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/f6b6b9bd6af10e8) Ulf Slunga)  
-  add tests for FR-02.1, FR-04.3 ([5b6e5](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/5b6e5ffc95c4bbb) Ulf Slunga)  
-  correct README module structure and class name ([1cd78](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/1cd789e0a2a9063) Ulf Slunga)  

### Dependency updates

- update dependency org.apache.maven.plugins:maven-jar-plugin to v3.5.1 ([fa663](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/fa663f4225d2112) renovate[bot])  
### Other changes

**Apply suggestions from code review**

* Co-authored-by: Ulf Slunga &lt;98820233+UlfSlunga-Sinetiq@users.noreply.github.com&gt; 

[4363e](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/4363efe1f42ff99) NilsElveros *2026-08-21 09:22:00*


## 1.2.4 (2026-06-26)

### Bug Fixes

-  Bump rimfrost-framework-handlaggning-adapter version ([16b0c](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/16b0cf908bac427) Lars Persson)  

## 1.2.3 (2026-06-26)

### Bug Fixes

-  trigger patch release for validate-config workflow fix ([66631](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/6663108d4e658f7) Ulf Slunga)  

## 1.2.2 (2026-06-25)

### Bug Fixes

-  framework-ref input for framework repo checkout in validate-config ([648ff](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/648ff9a09490aa8) Ulf Slunga)  
-  framework-ref input for framework repo checkout in validate-config ([a070a](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/a070a6f7b5060bc) Ulf Slunga)  

## 1.2.1 (2026-06-25)

### Bug Fixes

-  use workflow_sha to checkout framework repo at pinned commit ([243fa](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/243fa923a9e8b0c) Ulf Slunga)  

## 1.2.0 (2026-06-25)

### Features

-  add config.yaml validation workflow ([e6916](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e69162b3e0e9643) Ulf Slunga)  

### Bug Fixes

-  use github.workflow_ref context to get called workflow ref ([ba905](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/ba905ac3b99e36b) Ulf Slunga)  

## 1.1.6 (2026-06-25)

### Bug Fixes

-  replace check-jsonschema action with pip run step ([6afba](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/6afba284245cd04) Ulf Slunga)  

## 1.1.5 (2026-06-25)

### Bug Fixes

-  **deps**  update dependency se.fk.rimfrost.framework.handlaggning:rimfrost-framework-handlaggning-adapter to v1.2.1 ([2ef9e](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/2ef9e1e9c044ea9) renovate[bot])  

### Other changes


## 1.1.4 (2026-06-16)

### Bug Fixes

-  correct path to config.yaml in application.properties ([c1364](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/c1364634a654782) Ulf Slunga)  

## 1.1.3 (2026-06-15)

### Bug Fixes

-  Bump rimfrost-framework-handlaggning-adapter version ([35a47](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/35a479c8e2f5a27) Lars Persson)  
-  make uppgift.path optional and document it for manual rules only ([fd544](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/fd544895cc276c9) Ulf Slunga)  

## 1.1.2 (2026-06-10)

### Bug Fixes

-  Bump rimfrost-framework-regel-error-codes version ([e9def](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e9def6e152edcb7) Lars Persson)  

## 1.1.1 (2026-06-10)

### Bug Fixes

-  Add support for replyTo ([61dd2](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/61dd21b3aab7718) Lars Persson)  

## rimfrost-1.1 (2026-06-04)

### Bug Fixes

-  Bump rimfrost-framework-regel-error-codes version ([b883e](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/b883ebb40158c7a) Lars Persson)  

## 1.0.7 (2026-06-02)

### Bug Fixes

-  bump regel asyncapi ([90dbf](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/90dbfe5cdfb7b36) Nils Elveros)  

## 1.0.6 (2026-06-01)

### Bug Fixes

-  bump regel asyncapi ([23a1f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/23a1f897f89f179) Nils Elveros)  

## 1.0.5 (2026-05-28)

### Bug Fixes

-  bump rimfrost-framework-handlaggning-adapter to 1.0.3 ([4f12a](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/4f12afa95958f6e) Ulf Slunga)  
-  **deps**  update dependency se.fk.maven:fk-code-standard-java to v1.12.0 ([4c211](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/4c211aff9c3c82a) renovate[bot])  

### Dependency updates

- update dependency org.immutables:value-processor to v2.12.2 ([0debf](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/0debf3567bb5cc4) renovate[bot])  
- update dependency org.awaitility:awaitility to v4.3.0 ([a1ea3](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/a1ea3237ed443ff) renovate[bot])  
## 1.0.4 (2026-05-12)

### Bug Fixes

-  Bump dependency versions ([6a7ef](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/6a7ef2ada9df7e9) Lars Persson)  
-  Bump rimfrost-framework-regel-asyncapi version ([f4dbc](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/f4dbc74af2540d4) Lars Persson)  

## 1.0.3 (2026-05-11)

### Bug Fixes

-  Use error codes defined in rimfrost-framework-regel-error-codes ([123e0](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/123e001ca017273) Lars Persson)  
-  Add basic tests for RegelConsumer and RegelMessageHandler ([8999d](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/8999d6e3d617140) Lars Persson)  
-  Add a simple test for verifying RegelRequestHandlerBase functionality ([6f5a2](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/6f5a21efebedc11) Lars Persson)  

### Dependency updates

- update dependency org.apache.maven.plugins:maven-jar-plugin to v3.5.0 ([6b5d2](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/6b5d2c6510d80a2) renovate[bot])  
- update dependency org.apache.maven.plugins:maven-compiler-plugin to v3.15.0 ([7639d](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/7639d42ff02699b) renovate[bot])  
- add renovate.json ([37a0b](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/37a0bb6e4706808) renovate[bot])  
## 1.0.2 (2026-05-05)

### Bug Fixes

-  Bump rimfrost-framework-handlaggning-adapter version ([e7a19](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e7a19647565fab7) Lars Persson)  

## 1.0.1 (2026-05-04)

### Bug Fixes

-  Logg an error if a rule response could not be sent ([24490](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/24490865cb39177) Lars Persson)  

## 1.0.0 (2026-04-28)

### Breaking changes

-  release 1.0 ([223de](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/223de30da5ccf49) Ulf Slunga)  

### Features

-  release 1.0 ([223de](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/223de30da5ccf49) Ulf Slunga)  

## 0.4.6 (2026-04-28)

### Bug Fixes

-  bumpar till releasade versioner ([35127](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/35127581e0b05a9) Ulf Slunga)  

## 0.4.5 (2026-04-27)

### Bug Fixes

-  Bump rimfrost-framework-regel-asyncapi version ([926aa](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/926aa015bfbca64) Lars Persson)  

## 0.4.4 (2026-04-27)

### Bug Fixes

-  Add support for sending regel response with RegelErrorInformation ([63f3f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/63f3f7673dd3dfc) Lars Persson)  

## 0.4.3 (2026-04-27)

### Bug Fixes

-  Bump rimfrost-framework-regel-asyncapi version ([2dd53](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/2dd5329351e3512) Lars Persson)  

## 0.4.2 (2026-04-23)

### Bug Fixes

-  använd org.awaitility.Awaitility.await; ([9a34f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/9a34ffd07bd37b7) Ulf Slunga)  

## 0.4.1 (2026-04-23)

### Bug Fixes

-  avslutar javadoc paragraphs med </p> ([0c6ae](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/0c6ae171769a3ef) Ulf Slunga)  
-  tar bort RegelRequesthandler ([17146](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/1714659a9d75fa4) Ulf Slunga)  
-  excluding test classes from test-jar. skipping BeforeEach in resetState ([5f5e1](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/5f5e1f953c42cbd) Ulf Slunga)  

## 0.4.0 (2026-04-22)

### Features

-  trigger build ([5035a](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/5035ae79c2bd995) Nils Elveros)  

## v0.3.40 (2026-04-22)

### Bug Fixes

-  trigger new build ([973e5](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/973e57ea8b7303b) Nils Elveros)  
-  cherry changelog ([f8c29](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/f8c29492cde83a8) Nils Elveros)  
-  add handlaggning base api url ([8ce53](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/8ce538dde1d8bc7) Nils Elveros)  
-  add common regel properties to framework ([8814f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/8814f0e9a2433d1) Nils Elveros)  
-  utökad readme och javadoc ([80a07](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/80a07e86c2f9d2c) Ulf Slunga)  

## 0.3.38 (2026-04-20)

### Bug Fixes

-  removing unused imports ([a1025](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/a10254f5bf3f054) Ulf Slunga)  
-  refactoring flyttar regelKafkaConnector ([101b8](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/101b85a819fbaf8) Ulf Slunga)  

## 0.3.37 (2026-04-16)

### Bug Fixes

-  Remove UppgiftStatus due to it being replace by UppgiftStatusProvider ([6ef91](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/6ef91c81b8eefce) Lars Persson)  

## 0.3.36 (2026-04-14)

### Bug Fixes

-  refactor wiremockMapping metod ([00fbe](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/00fbe1a87a1b180) Ulf Slunga)  

## 0.3.35 (2026-04-13)

### Bug Fixes

-  get-metoder ist för verify-metoder i test-helpers ([6b336](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/6b3368c8331ec7f) Ulf Slunga)  

## 0.3.34 (2026-04-10)

### Bug Fixes

-  lägger till strängar för UppgiftStatus ([a9d5c](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/a9d5c69044fed2a) Ulf Slunga)  

## 0.3.33 (2026-04-10)

### Bug Fixes

-  javadoc fix för getLastHandlaggningRequest ([2caeb](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/2caebc11962205c) Ulf Slunga)  
-  filtrerar på request-metod i hjälpklasser för WireMockHandlaggning. ([addc2](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/addc20065a4772a) Ulf Slunga)  
-  flyttar handlaggningEndpoint till WireMockHandlaggning. ersätter UppgiftStatus med String. fix för utforarId. ([4721a](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/4721aaf0f3c2473) Ulf Slunga)  
-  refaktorerar för användning av framework regel manuell ([25a0e](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/25a0e243292a7a5) Ulf Slunga)  

## 0.3.32 (2026-04-08)

### Bug Fixes

-  Bump rimfrost-framework-handlaggning-adapter version ([41316](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/41316efca88c9ac) Lars Persson)  

## 0.3.31 (2026-04-07)

### Bug Fixes

-  lägger till loadTestProperties till setup. renaming RegelTest to AbstractRegelTest ([e7c98](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e7c9840b9d2f968) Ulf Slunga)  

## 0.3.30 (2026-04-02)

### Bug Fixes

-  Bump rimfrost-framework-handlaggning-adapter version ([1ebb6](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/1ebb632dc442c47) Lars Persson)  

## 0.3.29 (2026-04-02)

### Bug Fixes

-  handlaggning adapter 0.1.16 ([bffcf](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/bffcf61ba3ed659) Ulf Slunga)  
-  handlaggning adapter 0.1.16 ([53b75](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/53b758359a42159) Ulf Slunga)  

## 0.3.28 (2026-04-01)

### Bug Fixes

-  helper för regel test data ([9aa47](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/9aa47a986a200fb) Ulf Slunga)  

## 0.3.27 (2026-04-01)

### Bug Fixes

-  spotless ([3329a](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/3329a9c59a4806b) Nils Elveros)  
-  add createProduceratResultatData to RegelUtils ([6886a](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/6886a9fa4d4e82c) Nils Elveros)  

## 0.3.26 (2026-04-01)

### Bug Fixes

-  add createUnderlag to RegelUtils ([a8355](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/a83554c39c63d47) Nils Elveros)  

## 0.3.25 (2026-04-01)

### Bug Fixes

-  handlaggning adapter 0.1.15 ([e70b0](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e70b0a1621811ba) Ulf Slunga)  

## 0.3.24 (2026-04-01)

### Bug Fixes

-  döper om till RegelUtils. Lägger till tester av utils ([c8ff5](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/c8ff549d5fc286b) Ulf Slunga)  
-  lägger till helper för producerade resultat ([c2b22](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/c2b22d7bfdf43dc) Ulf Slunga)  

## 0.3.23 (2026-04-01)

### Bug Fixes

-  Bump handlaggning adapter version ([73e18](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/73e18ade8f70ab3) Lars Persson)  

## 0.3.22 (2026-03-25)

### Bug Fixes

-  bump handlaggning adapter även för test base ([43a46](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/43a4638a246f4c2) Ulf Slunga)  

## 0.3.21 (2026-03-25)

### Bug Fixes

-  bump handlaggning adapter ([ef49f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/ef49f56eaa202dc) Nils Elveros)  

## 0.3.20 (2026-03-19)

### Bug Fixes

-  Bump handlaggning adapter version ([61a28](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/61a287e352d082e) Lars Persson)  

## 0.3.19 (2026-03-19)

### Bug Fixes

-  Bump handlaggning adapter version ([c1b8f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/c1b8f5d07f7f300) Lars Persson)  

## 0.3.18 (2026-03-19)

### Bug Fixes

-  Bump handlaggning adapter version ([39dc0](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/39dc00b1e38d273) Lars Persson)  

## 0.3.17 (2026-03-18)

### Bug Fixes

-  Add uppgift id ([d92eb](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/d92eb7947df04f4) Lars Persson)  

## 0.3.16 (2026-03-18)

### Bug Fixes

-  Suppress unread field warning ([be1ab](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/be1ab0b9ae9354d) Lars Persson)  

## 0.3.15 (2026-03-18)

### Bug Fixes

-  Update handlaggning adapter to 0.1.9 ([41bbf](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/41bbf052cb0affe) Lars Persson)  

## 0.3.14 (2026-03-13)

### Bug Fixes

-  Add aktivitetId to RegelDataRequest ([0b0f1](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/0b0f15ecc302b50) Lars Persson)  

## 0.3.13 (2026-03-12)

### Bug Fixes

-  roll ([57550](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/57550622f84775e) Nils Elveros)  
-  nullpointer in mapping enum that is nullable ([00416](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/00416c7477ca9d4) Nils Elveros)  

## 0.3.12 (2026-03-09)

### Bug Fixes

-  spotless ([3934c](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/3934cc0afa6c2d0) Nils Elveros)  
-  able to patch ersattningstatus ([137ce](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/137cebbcf1e0937) Nils Elveros)  

## 0.3.11 (2026-03-03)

### Bug Fixes

-  Rename kundbehovsflode to handlaggning ([30bd6](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/30bd63288e178b0) Lars Persson)  

## 0.3.10 (2026-02-26)

### Bug Fixes

-  set responsetopic as type ([6018f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/6018f05d629124e) Nils Elveros)  
-  added logger to kafkaproducer ([76842](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/76842e9029bb162) Nils Elveros)  

## 0.3.9 (2026-02-25)

### Bug Fixes

-  quarkus.build.skip för core pom.xml ([0394a](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/0394a2d9bf9c22f) Ulf Slunga)  

## 0.3.8 (2026-02-24)

### Bug Fixes

-  Remove explicit kundbehovsflode jaxrs dependency ([897ec](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/897ec80bf73a222) Lars Persson)  

## 0.3.7 (2026-02-24)

### Bug Fixes

-  flytta test-definitioner från framework maskinell ([dbcc7](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/dbcc717f7dbd4eb) Ulf Slunga)  

## 0.3.6 (2026-02-24)

### Bug Fixes

-  bump adapter version ([e0a6f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e0a6f8502d9bcc2) Nils Elveros)  

## 0.3.5 (2026-02-23)

### Bug Fixes

-  dependency management till parent pom ([dc0c8](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/dc0c80c2e0d33d3) Ulf Slunga)  

## 0.3.4 (2026-02-23)

### Bug Fixes

-  FKPOC-406 lägger till base-class för test & delat upp i multi-naven repo ([18faf](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/18faf5dac9b17ec) Ulf Slunga)  

### Other changes

**Tar bort dependency jersey-apache-connector och lägger till kundbehovsflode-artifakt till application.properties**


[fca0f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/fca0fe0a65929f2) Ulf Slunga *2026-02-23 13:59:22*

**Tar bort RegelServiceInterface.java och ProcessRegelRequest.java**


[e5312](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/e5312590da6d700) Ulf Slunga *2026-02-23 13:19:08*

**Ny kundbehovsflöde adapter samt använder jersey apache connector**


[4f0e9](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/4f0e92421b92d8c) Ulf Slunga *2026-02-23 13:19:08*

**spotless apply**


[2e4c3](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/2e4c31acf201ece) Ulf Slunga *2026-02-23 13:19:08*


## 0.3.3 (2026-02-23)

### Bug Fixes

-  update kundbehovadapter version ([85d5d](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/85d5d41a1f59cda) Nils Elveros)  

## 0.3.2 (2026-02-23)

### Bug Fixes

-  Set utforarId on kundbehovsflode PUT request ([0d2d5](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/0d2d5393c5f75a9) Lars Persson)  

## 0.3.1 (2026-02-20)

### Bug Fixes

-  Update functionality to work with manual framework ([235f6](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/235f6456f89f36b) Lars Persson)  

## 0.3.0 (2026-02-19)

### Features

-  Updated kundbehovsadapter with new patch and put ([83a11](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/83a1193bc24bd43) Nils Elveros)  

### Bug Fixes

-  some small changes ([37e2c](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/37e2cb12db604bd) Nils Elveros)  
-  moving some stuff to framework-regel-maskinell ([9a81d](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/9a81d63633ec13c) Nils Elveros)  
-  renamed file ([7783d](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/7783d4c03f3d3b6) Nils Elveros)  

### Other changes

**Merge branch 'main' into feat/fkpoc-403-use-new-kundbehovsadapter**


[ce09e](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/ce09e581cbcdc99) Nils Elveros *2026-02-19 09:16:25*


## 0.2.3 (2026-02-18)

### Bug Fixes

-  FKPOC-400 handleRegelRequest i separat framework för maskinell regel ([46bec](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/46bec6e92786281) Ulf Slunga)  

### Other changes

**regelService injectas i extendande klasser istället**


[bc4c3](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/bc4c3b89c76b11e) Ulf Slunga *2026-02-18 12:25:56*


## 0.2.2 (2026-02-17)

### Bug Fixes

-  Rename init -> initRegelRequestHandlerBase to avoid shadowing by child classes ([cf628](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/cf628e156981efc) Lars Persson)  

## 0.2.1 (2026-02-16)

### Bug Fixes

-  sendResponse och updateKundbehovsflodeInfo protected för reusability ([22aa0](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/22aa0558f99ca28) Ulf Slunga)  

## 0.2.0 (2026-02-16)

### Features

-  Update RegelRequestHandler and interface for rule implementation ([70dfb](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/70dfbb71db2eb56) Nils Elveros)  

### Bug Fixes

-  spotless ([80b49](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/80b4997079cce4f) Nils Elveros)  

### Other changes

**renamed class and removed applicationscope**


[36394](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/36394ba58fcc16a) Nils Elveros *2026-02-16 09:00:05*


## 0.1.12 (2026-02-13)

### Bug Fixes

-  bumpar kundbehovsflöde adapter för att fixa beslutsutfall null ([1f1f2](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/1f1f2a02a26ff2c) Ulf Slunga)  

## 0.1.11 (2026-02-12)

### Bug Fixes

-  removed unused import ([0b0a5](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/0b0a5744a76afcb) Nils Elveros)  
-  Add kundbehovsflode mapping and removed dependency towrads kundbehovsflode openapi ([0715f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/0715f0b8455df1b) Nils Elveros)  

## 0.1.10 (2026-02-12)

### Bug Fixes

-  Readd classpath config discovery ([d4a1c](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/d4a1c77ba53ce6d) Lars Persson)  

## 0.1.9 (2026-02-12)

### Bug Fixes

-  UtokadUppgiftBeskrivning -> UtokadUppgiftsbeskrivning ([5f2ed](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/5f2ed008b5a5395) Lars Persson)  

## 0.1.8 (2026-02-11)

### Bug Fixes

-  Lägger till kundbehovsflöde adapter ([eb275](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/eb275eb72aad897) Ulf Slunga)  
-  lägger till schema för config-filen ([d0ee0](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/d0ee0526262849d) Ulf Slunga)  

## 0.1.7 (2026-02-11)

### Bug Fixes

-  Include UtokadUppgiftBeskrivning in RegelConfig ([1fe2e](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/1fe2ee6c9ac8034) Lars Persson)  

## 0.1.6 (2026-02-09)

### Bug Fixes

-  Lägger till regelhantering till ramverket ([4d28f](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/4d28f89b2a0e068) Ulf Slunga)  

## 0.1.5 (2026-02-09)

### Bug Fixes

-  Rework config discovery handling ([ba2df](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/ba2df031beb4faf) Lars Persson)  

## 0.1.4 (2026-02-09)

### Bug Fixes

-  Lägger till regel handler ([78d09](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/78d093fe028cbae) Ulf Slunga)  
-  README uppdatering ([25706](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/257060d31738258) Ulf Slunga)  

## 0.1.3 (2026-02-05)

### Bug Fixes

-  lägger till RegelData till ramverket ([cbef3](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/cbef311d0ead95c) Ulf Slunga)  

## 0.1.2 (2026-02-04)

### Bug Fixes

-  tar bort onödiga interface ([687d2](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/687d20b4432eed0) Ulf Slunga)  
-  Move kafka folder to presentation/kafka in order to match declared package ([0a829](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/0a82920ca641f66) Lars Persson)  

## 0.1.1 (2026-02-04)

### Bug Fixes

-  Skippa generic DTOs (behövs ej) ([538c3](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/538c31ab051b30a) Ulf Slunga)  

### Other changes

**spotless apply**


[cc261](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/cc261eb71ee2a0b) Ulf Slunga *2026-02-04 06:20:04*


## 0.1.0 (2026-02-02)

### Features

-  Add support for GET/PUT rest operations against kundbehovsflode ([4994c](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/4994c91dad9b1a7) Lars Persson)  

## 0.0.5 (2026-02-02)

### Bug Fixes

-  files in correct directory ([eaee6](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/eaee6ddb8366c5b) Nils Elveros)  
-  Replace regel.common imports with framework.regel imports ([cc137](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/cc137e57c41bae6) Lars Persson)  

## 0.0.4 (2026-01-30)

### Bug Fixes

-  update to groupid se.fk.rimfrost.framework.regel ([00448](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/00448a2b2808ab0) Nils Elveros)  

## 0.0.3 (2026-01-29)

### Bug Fixes

-  add source to cloudevent ([98b09](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/98b09d26a3aa0a0) Nils Elveros)  

## 0.0.2 (2026-01-27)

### Bug Fixes

-  RegelKafkaProducer saknades ([75bb0](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/75bb0abf28dd042) Ulf Slunga)  

## 0.0.1 (2026-01-27)

### Bug Fixes

-  endast bundle maven lib workflows ([ed14d](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/ed14ddd87c9dc56) Ulf Slunga)  
-  Lägger till maven projekt ([aef3a](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/aef3ad3713e0090) Ulf Slunga)  
-  Lägger till github workflow ([03ed7](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/03ed7aca6742c6c) Ulf Slunga)  

### Other changes

**spotless apply**


[55b56](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/55b5605bd855ed5) Ulf Slunga *2026-01-27 10:26:53*

**Anväd regelns unika topic som type i kogito-meddelande**


[31a40](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/31a40b3545d9aed) Ulf Slunga *2026-01-27 10:19:53*

**Använd regelns unika topic som type i kogito-meddelande**


[464f9](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/464f9ac37370abe) Ulf Slunga *2026-01-27 10:12:07*

**uppdaterar RegelConfig från rimfrost-common**


[f2e6c](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/f2e6c34ee5c6947) Ulf Slunga *2026-01-27 07:23:11*

**spotless apply**


[78939](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/7893966948dbede) Ulf Slunga *2026-01-27 07:01:48*

**Utfall ist för RattTillForsakring**


[dbb6a](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/dbb6af00e30cc8f) Ulf Slunga *2026-01-27 06:54:18*

**spotless apply**


[f9497](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/f949777099be282) Ulf Slunga *2026-01-27 05:29:51*

**Config file**


[dcc40](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/dcc408de7a803c8) Ulf Slunga *2026-01-26 13:22:44*

**Implementation kopierad från rimfrost-common**


[caf94](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/caf94b82a9ac4cb) Ulf Slunga *2026-01-26 13:22:44*

**Create CODEOWNERS**


[1358e](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/1358e69058c72e3) Ulf Slunga *2026-01-26 13:13:50*

**Create maven-release.yaml**


[38570](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/38570055a4825a2) Ulf Slunga *2026-01-26 13:13:02*

**Create maven-ci.yaml**


[5e9ff](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/5e9ff37a0f943dc) Ulf Slunga *2026-01-26 13:12:28*

**Initial commit**


[9b433](https://github.com/Forsakringskassan/rimfrost-framework-regel/commit/9b433f4fb73b633) Ulf Slunga *2026-01-26 11:58:29*



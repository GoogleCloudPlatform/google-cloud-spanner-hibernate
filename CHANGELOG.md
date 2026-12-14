# Changelog


## [4.3.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v4.3.0...v4.3.1) (2026-12-14)


### Bug Fixes

* **codelab:** cast date string literal in HQL query ([#2034](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2034)) ([71efed4](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/71efed4ede21d4b4c6059f42cd4a5f2ea0a4e7e6))
* **deps:** update dependency com.google.cloud.opentelemetry:exporter-trace to v0.37.0 ([#2026](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2026)) ([88a359e](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/88a359e008d1abd73366552c17984244588a1368))
* **deps:** update dependency com.google.guava:guava to v33.8.0 [security] ([#2039](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2039)) ([426b4a8](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/426b4a89621a8441b62d23b36caeee68225e7471))
* **deps:** update Maven dependencies, plugins, and GitHub Actions ([#2047](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2047)) ([5537675](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/55376753085909ce9771878cd770df0a4ce0fd41))
* **hints:** validate and quote string arguments in Hints builders ([#2042](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2042)) ([f0f705e](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/f0f705e797b7d5edde6572449c3d167cc9bbc881))
* instantiate SpannerSchemaManagementTool per ServiceRegistry ([#2043](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2043)) ([157ec98](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/157ec98b5ccf69391415e7e183f7cd04b3be9c4c)), refs [#406](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/406)

## [4.3.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v4.2.3...v4.3.0) (2026-08-06)


### Features

* upgrade Hibernate ORM to version 7.4.5.Final ([#2020](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2020)) ([b5689ba](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/b5689baf6e4a185b2e9d7ee037b9b1f93d5f629c))


### Bug Fixes

* **deps:** update dependency com.fasterxml.jackson.datatype:jackson-datatype-hibernate7 to v2.22.1 ([#2014](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2014)) ([a4a715e](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/a4a715e7a6dc656a1292ac226f40bd74bd507e26))
* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.42.0 ([#2025](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2025)) ([83ff8b1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/83ff8b15641575ec8c68fcfa295c232ef8714ea3))
* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.64.0 ([#2027](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2027)) ([fe17762](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/fe1776297a3ebe893e1c966c6e59c439e8fb7398))
* **deps:** update dependency io.undertow:undertow-core to v2.4.2.final ([#2028](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2028)) ([88b34c4](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/88b34c491f6aa691e36f3df49ad736ce62696d0d))
* **deps:** update log4j.version to v2.25.4 [security] ([#2000](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2000)) ([016ac60](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/016ac60651757d5d7bda3128d2cc6c965edb8c7e))
* **deps:** update quarkus.platform.version to v3.38.1 ([#2029](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2029)) ([d317a32](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d317a32c8d022435b1a4d1ac2e56b149c558822a))
* **deps:** update spring boot to v4.1.0 ([#2030](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2030)) ([aa11427](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/aa11427f346d25a5ef4953a310697d05da45b04b))

## [4.2.3](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v4.2.2...v4.2.3) (2026-06-01)


### Bug Fixes

* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.39.0 ([#2009](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2009)) ([6a7a1c7](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/6a7a1c7d49558e50eaa4e27c43ceec2cbee22d7b))
* **deps:** update dependency org.jboss.logging:jboss-logging to v3.6.3.final ([#2013](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2013)) ([4399df7](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/4399df7d75d2de32ccc6e0c5ec736f98b90f25da))
* **deps:** update quarkus.platform.version to v3.36.0 ([#2011](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2011)) ([ce37c1b](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/ce37c1b1808b735374dcb38db6c2e26c31274edd))
* **deps:** update spring boot to v4.0.6 ([#2004](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2004)) ([8fc158e](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/8fc158e222023057c8874cafb4774ca6839d447d))
* update hibernate to 7.3.6.Final ([#2016](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/2016)) ([fd142bb](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/fd142bb0686d0c28b76db2b8a24eac5e559cad58))

## [4.2.2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v4.2.1...v4.2.2) (2026-03-03)


### Bug Fixes

* release fix ([#1995](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1995)) ([450ec1a](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/450ec1a5b00034c75768f7775d971154b6a27581))

## [4.2.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v4.2.0...v4.2.1) (2026-02-27)


### Bug Fixes

* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.35.3 ([#1986](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1986)) ([d212e94](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d212e94bbc3914e99f08e0318b692e2d69ab90e9))
* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.59.0 ([#1987](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1987)) ([dfa67ee](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/dfa67ee497c3e4ec725935b9e20a5161b6a0ab6f))
* **deps:** update dependency io.undertow:undertow-core to v2.3.21.final [security] ([#1974](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1974)) ([742ea34](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/742ea3462ed34bbb1c595e1d5fc7fb17a8926854))
* **deps:** update dependency io.undertow:undertow-core to v2.3.23.final ([#1981](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1981)) ([fc462e4](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/fc462e4b9b1dcd3979b96dd86e750f6a870295dd))
* **deps:** update dependency org.jboss.logging:jboss-logging to v3.6.2.final ([#1982](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1982)) ([987341c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/987341cc10010bac49917855d8913dbb45b96fd6))
* **deps:** update jackson monorepo to v2.21.1 ([#1988](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1988)) ([b0ec9b8](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/b0ec9b8cb57ee2eafb3114c0788033e50ae4aaba))
* **deps:** update spring boot to v4.0.3 ([#1983](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1983)) ([32dfd69](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/32dfd69bc4fefd0660fcf789aaa67dc87fa527a7))
* update to hibernate 7.2 ([#1979](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1979)) ([68d4235](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/68d4235ca4e76310fae5732e8eae1b079d32ba69))

## [4.2.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v4.1.1...v4.2.0) (2026-01-05)


### Features

* support named schemas ([#1946](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1946)) ([1267049](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/1267049d8f70a736f1e072137f969deae0257ee7))


### Bug Fixes

* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.34.1 ([#1956](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1956)) ([cba566c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/cba566c7e2cff2458617403670c38253ab9d1b48))
* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.57.0 ([#1957](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1957)) ([4c356d0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/4c356d0e13b87cbac9e56f669fe9b739e0c3510f))
* **deps:** update dependency org.apache.commons:commons-lang3 to v3.20.0 ([#1958](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1958)) ([dd5d986](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/dd5d986dcc039f216e4650ab7e45c64045d4694c))
* **deps:** update hibernate-orm monorepo to v7.1.14.final ([#1962](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1962)) ([1ca5d65](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/1ca5d65399a464dfa8d8a22d16188dae4e883431))
* **deps:** update jackson monorepo to v2.20.1 ([#1954](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1954)) ([8b63925](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/8b639251d497d335df556f368c56ef1c585f07c3))
* **deps:** update spring boot to v4.0.1 ([#1951](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1951)) ([6674bf0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/6674bf0766c65e44b37b6f8c5375663d70aeacb8))


### Dependencies

* bump com.puppycrawl.tools:checkstyle ([#1947](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1947)) ([0a7df08](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/0a7df0866ad3da58a5024ea2a649bdf494e2476c))
* bump hibernate.version in /google-cloud-spanner-hibernate-dialect ([#1938](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1938)) ([091189a](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/091189a45d252c45f6207e326cd1e0f23aec9c1b))

## [4.1.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v4.1.0...v4.1.1) (2025-11-10)


### Bug Fixes

* **deps:** update dependency io.undertow:undertow-core to v2.3.20.final [security] ([#1926](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1926)) ([533f046](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/533f046f28f30eec9f3c5903f5abb9e27a3836c2))
* **deps:** update hibernate-orm monorepo to v7.1.4.final ([#1898](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1898)) ([f8ad420](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/f8ad420e52c9da20f476127623b13921dfc8a615))
* **deps:** update hibernate-orm monorepo to v7.1.5.final ([#1920](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1920)) ([adfc02e](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/adfc02ebf1612aff2704c5c7bf1c98d184207065))
* **deps:** update log4j2 monorepo to v2.25.2 ([#1927](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1927)) ([94dea7f](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/94dea7f361f5676e5577ca9641d97c8d9826ca33))


### Dependencies

* bump com.puppycrawl.tools:checkstyle ([#1916](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1916)) ([ce6c3d9](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/ce6c3d94e7c0bba16595dc1985fb9b0efb238ba8))
* bump hibernate.version in /google-cloud-spanner-hibernate-dialect ([#1933](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1933)) ([528e91d](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/528e91d942cb57acb5c60c386a3fa9b259130176))
* bump org.apache.commons:commons-lang3 ([#1887](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1887)) ([aa6365e](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/aa6365e126392d740bb254b44cb533baa42eca88))

## [4.1.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v4.0.1...v4.1.0) (2025-10-03)


### Features

* hibernate 7.1 update ([#1836](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1836)) ([92263e1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/92263e17f64593c25fdc212f141107ea9b43158b))


### Bug Fixes

* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.32.3 ([#1863](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1863)) ([94638c2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/94638c22454fd01e7e8a5a8e285a5cf0f25b4aaa))
* **deps:** update spring boot to v4.0.0-m3 ([#1876](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1876)) ([dc85cbb](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/dc85cbbe5cd4ac8095de01e59e70dd7b81b5c5af))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1889](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1889)) ([0ea56e0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/0ea56e0a8c2cc28926b04b97ce5b973d42181026))

## [4.0.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v4.0.0...v4.0.1) (2025-09-03)


### Bug Fixes

* **deps:** update spring boot to v4.0.0-m2 ([#1828](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1828)) ([ee4314a](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/ee4314a77310dc3887821d94104fd524cec971ab))

## [4.0.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.9.7...v4.0.0) (2025-09-02)


### ⚠ BREAKING CHANGES

* Hibernate version 7 update ([#1803](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1803))

### Features

* Hibernate version 7 update ([#1803](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1803)) ([b65ec64](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/b65ec64e1b854626af91500c673247b833c89daa))

## [3.9.7](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.9.6...v3.9.7) (2025-09-02)


### Bug Fixes

* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.32.2 ([#1817](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1817)) ([8c3d255](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/8c3d2554d6458630995123d9f83b7da8bc2f4ffa))
* **deps:** update dependency org.apache.commons:commons-lang3 to v3.18.0 [security] ([#1745](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1745)) ([8f18be1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/8f18be1e86f92b0b719ded663383489640d9f9a1))
* **deps:** update hibernate-orm monorepo to v6.6.27.final ([#1806](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1806)) ([cf4ac61](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/cf4ac6153a9264652dd0270bd1ddab7427848897))
* **deps:** update hibernate-orm monorepo to v6.6.28.final ([#1822](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1822)) ([406d521](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/406d521788bf71a31913b008406143205d2dfe68))
* **deps:** update log4j2 monorepo to v2.25.1 ([#1807](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1807)) ([ae3ff1c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/ae3ff1cced88090669db0f16e102a420a770d377))
* **deps:** update spring boot to v3.5.5 ([#1808](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1808)) ([5929138](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/592913895f847daf3c20f60c069c793f25b1b00d))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1788](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1788)) ([6085928](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/60859288ed07463a692025f23e572dd2380ee576))
* bump org.apache.maven.plugins:maven-gpg-plugin ([#1735](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1735)) ([6e21349](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/6e21349883a0e1ea67489d088b96c1d50eb3262b))
* bump org.apache.maven.plugins:maven-javadoc-plugin ([#1802](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1802)) ([eefbc8b](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/eefbc8b14cf9035f54cabe418f459408a4775289))


### Documentation

* update readme for usage of @GeneratedValue and select for update ([#1785](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1785)) ([8481848](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/8481848537c88955749a27f661d212bddb1f8bab))

## [3.9.6](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.9.5...v3.9.6) (2025-06-20)


### Bug Fixes

* **deps:** update hibernate.version to v6.6.18.final ([#1670](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1670)) ([c684004](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c6840048941688d720cf6401642e157c301e5646))
* **deps:** update spring boot to v3.5.3 ([#1706](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1706)) ([da04f07](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/da04f07056ae2e51a147ed72ead08a4509bc03f5))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1686](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1686)) ([2d371aa](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/2d371aa8436c388c91077526490b39a418832302))
* bump org.codehaus.mojo:exec-maven-plugin ([#1669](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1669)) ([6c18ba5](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/6c18ba5bdb1d76d4fab509807fdd4385f4ef30ad))

## [3.9.5](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.9.4...v3.9.5) (2025-05-26)


### Bug Fixes

* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.30.2 ([#1656](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1656)) ([f2e071f](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/f2e071fe63009824342fc43f68733daf9e586ab5))
* **deps:** update hibernate.version to v6.6.16.final ([#1661](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1661)) ([4c76354](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/4c763548a7f920d3eab382b4f5ef96634031630e))
* **deps:** update spring boot ([#1654](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1654)) ([cac1eac](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/cac1eac764c7fe2fdef9880ed9704e426188f22b))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1659](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1659)) ([84eb304](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/84eb304f7d45e72a647e663e11fcc7c0627c6fee))

## [3.9.4](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.9.3...v3.9.4) (2025-05-20)


### Bug Fixes

* **deps:** update hibernate.version to v6.6.15.final ([#1639](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1639)) ([2f7ec4d](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/2f7ec4dc08bc331d0ca2ea980e1b7d7bcd614606))

## [3.9.3](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.9.2...v3.9.3) (2025-05-13)


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1631](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1631)) ([390aacd](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/390aacd61076d657baff2b5bd29f27efcca1af7d))
* bump hibernate.version in /google-cloud-spanner-hibernate-dialect ([#1630](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1630)) ([db5de9e](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/db5de9e64bacc8d5a9348b7337780c618d33d166))

## [3.9.2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.9.1...v3.9.2) (2025-05-07)


### Bug Fixes

* **deps:** update spring boot to v3.4.5 ([#1597](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1597)) ([bb219cc](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/bb219cc05ef003fd3c0eea163fb2efb009ba9253))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1606](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1606)) ([dbe4f76](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/dbe4f765774b0d7b117fd2fab367292ddd00c0a0))


### Documentation

* add isolation level performance hint to README ([#1623](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1623)) ([a94def0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/a94def08991a4ceda02cc069a3760645ee52edfa))

## [3.9.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.9.0...v3.9.1) (2025-04-23)


### Bug Fixes

* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.28.0 ([#1559](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1559)) ([3342b3b](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/3342b3b68f05e165159e8dcbfea97843bb553e0f))
* **deps:** update hibernate.version to v6.6.13.final ([#1565](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1565)) ([195af6f](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/195af6f37a4b917772e81be42644de4e7003d0d1))
* **deps:** update spring boot to v3.4.4 ([#1558](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1558)) ([d815665](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d81566537bf07202be2d4a9d6f415acb76430e45))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1587](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1587)) ([cfaa85b](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/cfaa85bb1948f2875078911ba51ae8d605e0fb3e))
* bump hibernate.version in /google-cloud-spanner-hibernate-dialect ([#1584](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1584)) ([5913190](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/591319083340b92e713a6db952efce4670750eb2))
* bump org.apache.maven.plugins:maven-surefire-plugin ([#1575](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1575)) ([a3d92f9](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/a3d92f97bb651cfe3d7c7d9db6c6ce5d817620b4))


### Documentation

* add sample for isolation level repeatable read ([#1592](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1592)) ([60fd39f](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/60fd39fdda26ca60ed24927f4f697829fb01e37a))
* add sample for unwrapping DatabaseClient ([#1591](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1591)) ([267bf68](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/267bf6899a97e7a8e91978ca23d4c9f2798e3edc))

## [3.9.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.8.0...v3.9.0) (2025-03-18)


### Features

* support FOR UPDATE clauses ([#1495](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1495)) ([515bce3](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/515bce30c914d555d82222ab1cf399b2a2decce9))


### Bug Fixes

* **deps:** update dependency com.google.cloud.opentelemetry:exporter-trace to v0.34.0 ([#1553](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1553)) ([c3bb37a](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c3bb37a398c9f732340df1503a49b2eede8ad932))
* **deps:** update hibernate.version to v6.6.11.final ([#1548](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1548)) ([464d434](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/464d4349279e1971e9991e58d896cedad0efa3a1))
* use unnest instead of array_contains ([#1552](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1552)) ([83f1a84](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/83f1a84dd4e0994237114a97937c8d8c5ad71122)), closes [#1546](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1546)


### Dependencies

* bump hibernate.version in /google-cloud-spanner-hibernate-dialect ([#1536](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1536)) ([609beab](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/609beab927fef369e427bd3b16cd90682cbae533))
* bump hibernate.version in /google-cloud-spanner-hibernate-dialect ([#1550](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1550)) ([a63b423](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/a63b4238233974cdeb68ff902624bebaf9ea06c7))

## [3.8.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.7.2...v3.8.0) (2025-03-03)


### Features

* add support for identity columns ([#1523](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1523)) ([deb01d5](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/deb01d53d9ef776217d53d980050f37592af5956))


### Bug Fixes

* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.27.1 ([#1522](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1522)) ([c531e24](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c531e24e1c2976ce3ba4be611a1cd299edc27550))
* **deps:** update spring boot to v3.4.3 ([#1497](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1497)) ([e5fa7bc](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/e5fa7bc6efb1848f36d473163dc7fdbb1d499b55))


### Dependencies

* bump hibernate.version in /google-cloud-spanner-hibernate-dialect ([#1505](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1505)) ([2920879](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/2920879c36062f3bf5de71656b625666903a5a5a))
* bump org.apache.maven.plugins:maven-deploy-plugin ([#1518](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1518)) ([9fd4845](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/9fd4845627fc8ba86bd2db691e2e9f2fadbb7a2e))


### Documentation

* max_commit_delay sample ([#1515](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1515)) ([adab42c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/adab42cf9e88ccb17034f83bfffe5776aee7a49f))

## [3.7.2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.7.1...v3.7.2) (2025-02-17)


### Bug Fixes

* **deps:** update dependency com.google.guava:guava to v33.4.0-jre ([#1455](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1455)) ([7820c20](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/7820c207a95ccb6547e004a331c34e8a69486943))
* **deps:** update hibernate.version to v6.6.8.final ([#1492](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1492)) ([b078deb](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/b078deb7bb3e545be2c9be5de925544aeaa73ad7))
* **deps:** update log4j2 monorepo to v2.24.3 ([#1450](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1450)) ([955ca49](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/955ca497fde8a3f9b703f8055963a36f8317653f))
* **deps:** update spring boot to v3.4.2 ([#1456](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1456)) ([b57ed07](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/b57ed07447d31473bfd32b22ec0b5eac71a308fe))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1444](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1444)) ([3a19432](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/3a194326f39819163bc9b27e12c22677169ad830))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#1481](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1481)) ([193b807](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/193b807b619204f5e6686c528b4751c76f71f067))
* bump hibernate.version in /google-cloud-spanner-hibernate-dialect ([#1488](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1488)) ([eb0fbae](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/eb0fbaef00b85853ee25574708c11e2d48858065))
* bump org.apache.maven.plugins:maven-checkstyle-plugin ([#1385](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1385)) ([0d79fbd](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/0d79fbd6e0a009d81aa0018dc56140bae977aeec))
* bump org.apache.maven.plugins:maven-failsafe-plugin ([#1404](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1404)) ([e83253b](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/e83253b741833f74168176f39fe7e50d754da5ac))
* bump org.apache.maven.plugins:maven-javadoc-plugin ([#1425](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1425)) ([a0be2fc](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/a0be2fc90a7e22bc9f492df752dfc6ed949f6c1f))
* bump org.apache.maven.plugins:maven-surefire-plugin ([#1406](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1406)) ([c968a81](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c968a8187f3b4caf16737a8e183377ee4c0df7d2))

## [3.7.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.7.0...v3.7.1) (2024-10-25)


### Bug Fixes

* **deps:** update dependency com.fasterxml.jackson.datatype:jackson-datatype-hibernate6 to v2.18.0 ([#1316](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1316)) ([d42b9d7](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d42b9d765b5daa9119cb7c1cce0110d3873f940a))
* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.22.0 ([#1296](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1296)) ([856b79a](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/856b79a8953e128ef20d9840baaeae9ba57b6c94))
* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.23.0 ([#1337](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1337)) ([07601b0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/07601b021ffd6d16fbccbdf4316b706ea44d6312))
* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.24.0 ([#1377](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1377)) ([7a7bff5](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/7a7bff5dcefd663f1edfd6296d6b83705b2656d5))
* **deps:** update dependency com.google.guava:guava to v33.3.1-jre ([#1307](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1307)) ([11b21c9](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/11b21c956718bd966ff25bc0ccb8e0c1e24ffc61))
* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.43.0 ([#1364](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1364)) ([4b21c43](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/4b21c43464c9ed1b2cb265367cb65ce17b5352e5))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1299](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1299)) ([228aabf](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/228aabf28b8f6813dd39772d10bc221d587d10d5))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#1362](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1362)) ([69ca8fc](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/69ca8fc4a2d72ada7cd35bf6eb6ef1ff04a9e24a))
* bump hibernate.version in /google-cloud-spanner-hibernate-dialect ([#1301](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1301)) ([d4bb318](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d4bb318a1004fd4a8830627159eaa8fc46295c5a))
* bump org.apache.maven.plugins:maven-failsafe-plugin ([#1354](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1354)) ([b3bc0bf](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/b3bc0bf29061b267ad97616c33f292b6518040cc))
* bump org.apache.maven.plugins:maven-gpg-plugin ([#1292](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1292)) ([cdca005](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/cdca0054e33dec6cfb434233b4afcb75f92a0c40))
* bump org.apache.maven.plugins:maven-surefire-plugin ([#1352](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1352)) ([7dae2a2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/7dae2a20b56a3623809917a49011d47354ae01df))
* bump org.codehaus.mojo:exec-maven-plugin ([#1368](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1368)) ([72dc041](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/72dc041f7725232a6971d05ebe0f0fad7d1fd0dd))


### Documentation

* add sample for automatic DML batching ([#1366](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1366)) ([727e5c2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/727e5c2ecdb1c0f8b70170f12931d252418a98dd))
* add sample for ColumnDefault ([#1365](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1365)) ([233dd3e](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/233dd3e2a339138140d213418a1f0714dc42a80f)), closes [#75](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/75)

## [3.7.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.6.0...v3.7.0) (2024-09-12)


### Features

* support Hibernate 6.6.0.Final ([#1288](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1288)) ([7286c26](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/7286c2672ec3f2dffe39bd527dd2f347426e7a61))


### Bug Fixes

* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.42.1 ([#1284](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1284)) ([d6e59de](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d6e59de8ac465cb24adf8ab798a29fce3b1b8224))
* **deps:** update hibernate.version to v6.6.0.final ([#1249](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1249)) ([decd928](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/decd928af6dd55e4f9d9d5a2e6750eb76a905d6f))

## [3.6.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.5.0...v3.6.0) (2024-09-12)


### Features

* add latency debugging guide and sample ([#1268](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1268)) ([053f89d](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/053f89defcfb1f0bf1e61e0afa7d688ebec13806))


### Bug Fixes

* **deps:** update dependency com.google.guava:guava to v33.3.0-jre ([#1248](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1248)) ([33ac45a](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/33ac45ad1a3167b36c7333f0a26328337ffb5cbd))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1244](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1244)) ([303595c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/303595cc227d9e5437388afae2e9f6b6b46e792c))
* bump org.apache.commons:commons-lang3 ([#1214](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1214)) ([40035e0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/40035e0939932515019206f6ffdc7e5e72ecf037))
* bump org.apache.commons:commons-lang3 ([#1270](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1270)) ([6072e9d](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/6072e9d73e47093c00a074f8e4cfd3e02381f8a3))
* bump org.apache.maven.plugins:maven-gpg-plugin ([#1220](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1220)) ([62cf023](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/62cf023f54594a49bd69a802a067819a20c9ee9d))
* bump org.apache.maven.plugins:maven-javadoc-plugin ([#1199](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1199)) ([3d3216d](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/3d3216d24f6df1af609b4ad95ffa3ba41ba6df99))
* bump org.apache.maven.plugins:maven-javadoc-plugin ([#1264](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1264)) ([f7fe6cf](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/f7fe6cfb13888c217ecf11cb6017276b5376882f))
* bump org.apache.maven.plugins:maven-surefire-plugin ([#1233](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1233)) ([821a27e](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/821a27e28dba78cb1682c81466784d90419ab4f3))
* bump org.codehaus.mojo:exec-maven-plugin ([#1222](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1222)) ([e089c40](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/e089c4072f4aac2a1550c5e9f951fdad9feed153))
* bump org.jboss.logging:jboss-logging ([#1280](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1280)) ([f26d279](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/f26d27995ebc47be5efaecbdcdf3074ae510e7ca))

## [3.5.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.4.2...v3.5.0) (2024-07-18)


### Features

* support float32 type ([#1180](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1180)) ([ada40bb](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/ada40bb924a0cf663ef0edf4c2430b61689be3bd))
* support statement tags ([#1157](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1157)) ([aa3efb6](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/aa3efb6dfc43533205e7ba8967c1aa2614a95193))


### Bug Fixes

* **deps:** update dependency com.fasterxml.jackson.datatype:jackson-datatype-hibernate6 to v2.17.2 ([#1175](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1175)) ([0055511](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/005551118aaf026fedf4fd8b6908b7caf8088fc7))
* **deps:** update dependency com.google.cloud:google-cloud-spanner-jdbc to v2.20.1 ([#1170](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1170)) ([2f0b804](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/2f0b8043782977db850158f656f85d58484028ab))
* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.40.0 ([#1176](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1176)) ([d673cc8](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d673cc8a3d4fdad6d831b4e2e98ab124efd04a3d))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1133](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1133)) ([f045bd8](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/f045bd837ba497280e44e015bd9944a3d999c718))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#1154](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1154)) ([054c935](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/054c935af781645b57c669f9d43b409099d9bbe7))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#1167](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1167)) ([eedef97](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/eedef9750d7b0c5e35fa0add810d14d213f77ed6))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#1173](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1173)) ([d958e25](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d958e25c560240f279a149ee0d2432bcedec52f6))
* bump org.apache.commons:commons-lang3 ([#1192](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1192)) ([12cc61c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/12cc61cbe9cfcb78e967246bdbdc6b5a276d65f0))
* bump org.apache.maven.plugins:maven-failsafe-plugin ([#1140](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1140)) ([02c3b18](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/02c3b187a8d814a18029718108068cb0bd56c18b))
* bump org.apache.maven.plugins:maven-failsafe-plugin ([#1191](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1191)) ([f41a798](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/f41a798d42055638d50cc490a8f19fe1872b5b12))
* bump org.apache.maven.plugins:maven-jar-plugin ([#1147](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1147)) ([1b2a3d0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/1b2a3d0bbbe5043754ce898ab36e66cd41728490))
* bump org.apache.maven.plugins:maven-surefire-plugin ([#1139](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1139)) ([871bd39](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/871bd39e790275625dfbfe24223d1c671ba0087b))
* bump org.apache.maven.plugins:maven-surefire-plugin ([#1190](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1190)) ([b9e8a43](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/b9e8a43dcb8103f7937bcb66015b0ec5eb092ec0))


### Documentation

* advertize the Spring Data JPA sample as the main source of truth ([#1161](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1161)) ([14db9bc](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/14db9bcc3d461465f1fa0602fe8f5970ca8d88cf))
* fix typo in hint in README ([#1156](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1156)) ([756ed50](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/756ed501333bd836d7abc19db62285884bd313ed))

## [3.4.2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.4.1...v3.4.2) (2024-06-09)


### Bug Fixes

* **deps:** update dependency com.google.guava:guava to v33.2.1-jre ([#1108](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1108)) ([af0912f](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/af0912ffcb294626a4fd34bc7c6120739f24a7a1))
* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.39.0 ([#1127](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1127)) ([75b46c5](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/75b46c5620371f30198e3bcc8f0e09584468f052))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#1095](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1095)) ([9bd958c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/9bd958c5ddb920acc15fb45f2f3cceac2fc7aec1))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#1120](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1120)) ([65f8b95](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/65f8b9579fe5bd86df619560c714668dea90c243))
* bump org.apache.maven.plugins:maven-checkstyle-plugin ([#1124](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1124)) ([db4ca40](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/db4ca407af24011f71e93adb847c8572f6d7f497))
* bump org.apache.maven.plugins:maven-javadoc-plugin ([#1117](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1117)) ([4d8cbe9](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/4d8cbe988c27d4d90339a686945c863c5c62100c))
* bump org.sonatype.plugins:nexus-staging-maven-plugin ([#1105](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1105)) ([17e0a7c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/17e0a7c1d265c6cac79433030124bf5b39c27d92))

## [3.4.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.4.0...v3.4.1) (2024-05-21)


### Bug Fixes

* **deps:** update dependency com.google.guava:guava to v33 ([#1073](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1073)) ([d4f755c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d4f755cc20f9fbb1a93e3d1ff9c0ea9e81051858))
* **deps:** update dependency jakarta.enterprise:jakarta.enterprise.cdi-api to v4 ([#1080](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1080)) ([7741b23](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/7741b23c5bee7c9ca4bbf525cfc996f9985dd2a0))
* **deps:** update hibernate.version to v6.5.2.final ([#1079](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1079)) ([e5449b4](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/e5449b4f349181f505cf90c2fcef1a4db88f3b26))

## [3.4.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.3.2...v3.4.0) (2024-05-16)


### Features

* support Hibernate 6.5 ([#1058](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1058)) ([d376680](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d3766807d042fc2b806fb6eb663d1fe11c0529f6))


### Dependencies

* bump hibernate.version from 6.3.1.Final to 6.5.1.Final in /google-cloud-spanner-hibernate-dialect ([#1037](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1037)) ([5be5aca](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/5be5aca938abd8971018d4fd9b4a99b7da17c243))

## [3.3.2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.3.1...v3.3.2) (2024-05-16)


### Bug Fixes

* **deps:** update dependency com.google.guava:guava to v32.1.3-jre ([#1045](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1045)) ([650ede1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/650ede14c235fd26acad991d155f9ef06b1e374f))


### Dependencies

* bump org.apache.maven.plugins:maven-deploy-plugin ([#1024](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1024)) ([d97a6ed](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d97a6edabe8527a2c76abf787391bb810843280f))
* bump org.apache.maven.plugins:maven-jar-plugin ([#1008](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1008)) ([af75d5d](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/af75d5d8036afcaa287a8507171e01236d9c4400))
* bump org.jboss.logging:jboss-logging ([#1036](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1036)) ([7aaf2c7](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/7aaf2c75969be6c57e4e99b513069f80d920664a))
* bump Spanner JDBC to 2.18.0 ([#1043](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1043)) ([92cb7f1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/92cb7f1f0206b9baf0e5218f6f228630b7ded01f))

## [3.3.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.3.0...v3.3.1) (2024-04-20)


### Bug Fixes

* also detect sub classes of the SpannerDialect ([#993](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/993)) ([e1832b5](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/e1832b5e65277d173cff847d716039ba42239588))


### Dependencies

* bump Java version to 11 in parent project ([#992](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/992)) ([538abf7](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/538abf7506af5235fc33efca4c45f09e61b70692))
* bump org.apache.maven.plugins:maven-gpg-plugin ([#1002](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/1002)) ([865c6c9](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/865c6c9122ddfb544b04f3c763aa4fb0de77c46a))
* bump org.apache.maven.plugins:maven-gpg-plugin ([#996](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/996)) ([7f4d116](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/7f4d11666be425326d48c89f0e3d12aa35a678d5))
* bump org.apache.maven.plugins:maven-jar-plugin ([#999](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/999)) ([3bf1bb0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/3bf1bb00ef5df240d2d1ecdcf808242a2bdd23c1))
* bump org.apache.maven.plugins:maven-source-plugin ([#987](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/987)) ([6bfce99](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/6bfce998cd15163aec338b900c3dcaa14d4982d7))


### Documentation

* Add contribution guidelines ([#990](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/990)) ([952e10f](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/952e10f0ea7a00658ccf7f563fbc74fde6ec4e1f))

## [3.3.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.2.0...v3.3.0) (2024-03-28)


### Features

* support bit-reversed sequences on the emulator ([#984](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/984)) ([2e56037](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/2e56037628797aacd002b50e80cf47c1ad1162f9))
* transaction tagging ([#977](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/977)) ([da41b42](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/da41b42247cba1949637fa308a2555f7b04b1eae))


### Bug Fixes

* JSON column DDL was generated as STRING ([#982](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/982)) ([aae5838](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/aae5838945c90390dd4d1ee2d69bc28ff406a616))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#974](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/974)) ([8b06135](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/8b0613515263976c2a285f6d50479f79e7e4b0e7))
* bump org.apache.maven.plugins:maven-gpg-plugin ([#970](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/970)) ([3cd6430](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/3cd643078e229fe0a19c7987e42d8d872a919db8))
* bump org.apache.maven.plugins:maven-gpg-plugin ([#979](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/979)) ([da7fda2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/da7fda247dfc97487188b28311c44bd4eadbc647))


### Documentation

* add a direct reference to the sample application ([#985](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/985)) ([72763ef](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/72763ef5c4a55e98f7f2c84f0e75445c1e0c12f4))
* add documentation for using JSON ([#964](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/964)) ([dad0474](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/dad04748ee9ffa5302e2af7c82e53bed75dbdd2c))
* update array documentation ([#963](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/963)) ([6c487e0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/6c487e0260f9e348803d9658ada7ee274f3badfd))
* update README dependency versions ([#962](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/962)) ([986ec98](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/986ec98a98ef1bfb1dd5feaec796ac08b6a1ac92))

## [3.2.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.1.2...v3.2.0) (2024-03-11)


### Features

* query hints ([#940](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/940)) ([151cd64](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/151cd6432fc40be6356b3188a8c2950197d29df7))

## [3.1.2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.1.1...v3.1.2) (2024-03-08)


### Bug Fixes

* JSON nulls were inserted as STRINGs and rejected ([#952](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/952)) ([c7c23a1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c7c23a176dbe55a314b2977620e47cc159f76b30))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#949](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/949)) ([05211ba](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/05211ba8acbfb069006462ee5a4cd4814ab87f67))

## [3.1.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.1.0...v3.1.1) (2024-03-06)


### Bug Fixes

* Hibernate would insert JSON as STRING ([#944](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/944)) ([1d8b855](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/1d8b8550acfed940f8909d5685abe395bec0a38a))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#929](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/929)) ([c33f7e4](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c33f7e41d17ba8f657511f61bcfa841970706bbb))
* bump org.codehaus.mojo:exec-maven-plugin ([#930](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/930)) ([9d7aed7](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/9d7aed7bd7cb468664f87e2f3d852cbdd5e92315))

## [3.1.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.0.3...v3.1.0) (2024-02-05)


### Features

* add standard ARRAY types ([#910](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/910)) ([f3d8646](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/f3d86465e576d52f9d324f06faea61ccfe6bd1ff)), closes [#890](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/890)
* prepare for named schemas ([#889](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/889)) ([595a7a4](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/595a7a498cf61be6de3f57a041aa0a83dc6eae32))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#867](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/867)) ([193cd3b](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/193cd3b9d102c6c0f806bbfd890ff3f36ece062f))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#883](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/883)) ([236d9a0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/236d9a07fec40b813f24f2c0d914c6ddbf7a3d77))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#902](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/902)) ([2ce928c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/2ce928c7143811567d06b8e08f76e9cef1c39f45))
* bump org.apache.maven.plugins:maven-failsafe-plugin ([#857](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/857)) ([6e68c66](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/6e68c66eeb8c6527fc68aec07d46ea4349dc3cda))
* bump org.apache.maven.plugins:maven-failsafe-plugin ([#885](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/885)) ([943fb0a](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/943fb0a6b277bea817776c235e4240bf18dd744e))
* bump org.apache.maven.plugins:maven-javadoc-plugin ([#845](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/845)) ([c1cf2e2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c1cf2e2eff46ff4cdbfa3240dbfb797470e0147d))
* bump org.apache.maven.plugins:maven-surefire-plugin ([#858](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/858)) ([1328637](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/1328637e9c95f271773369110e742cc986849587))
* bump org.apache.maven.plugins:maven-surefire-plugin ([#884](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/884)) ([ba4b562](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/ba4b562e79d5fe14505bef4c6c9feeea6d3f8fd4))


### Documentation

* Update README.adoc to reflect updated mutation limits ([#901](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/901)) ([d545ef0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d545ef01b5eb2e70f10687e862f2c2bfdaab6984))

## [3.0.3](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.0.1...v3.0.3) (2023-11-22)


### Dependencies

* bump org.apache.commons:commons-lang3 ([#832](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/832)) ([4cab7cb](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/4cab7cbd521562b26cdbe26e4e1ae77467f1f462))
* requires Hibernate 6.3 ([9d8157b](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/9d8157b50e36f06ea3fa4fb14f2774aa5b4da4b3))


### Miscellaneous Chores

* release 3.0.3 ([#836](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/836)) ([3824cd9](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/3824cd902c32a7cf10a8c74a7eb3926b331eb9c7))

## [3.0.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v3.0.0...v3.0.1) (2023-11-21)


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#816](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/816)) ([e0871e4](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/e0871e4dfe6ff880f6dd21026da7e26ea4ce1bd8))
* bump org.apache.maven.plugins:maven-failsafe-plugin ([#811](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/811)) ([37f011d](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/37f011d0b0fab22a4bf5c33988c95e33a6e02e8b))
* bump org.apache.maven.plugins:maven-javadoc-plugin ([#812](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/812)) ([eb6dcf0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/eb6dcf099f1fdd0592fa97aa402ffeac5a3ee658))
* bump org.apache.maven.plugins:maven-surefire-plugin ([#810](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/810)) ([739660b](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/739660b51496b35698c890984d0993af638b5383))
* bump org.codehaus.mojo:exec-maven-plugin ([#822](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/822)) ([0df2cc4](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/0df2cc407c74456bdceb0f46bc00e9e2154037db))

## [3.0.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v2.0.0...v3.0.0) (2023-11-01)


### ⚠ BREAKING CHANGES

* update to Hibernate 6.x ([#687](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/687))

### Features

* update to Hibernate 6.x ([#687](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/687)) ([e2882fc](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/e2882fcf5a367355c4040a9526288254ed0c624d))

## [2.0.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.9.1...v2.0.0) (2023-10-25)


### ⚠ BREAKING CHANGES

* add support for bit-reversed sequences (server-side) ([#718](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/718))

### Features

* add support for bit-reversed sequences (server-side) ([#718](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/718)) ([efa9a2b](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/efa9a2be3f43702ebb4ebc8ff02de6d1bf315c6e))

## [1.9.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.9.0...v1.9.1) (2023-10-25)


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#772](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/772)) ([8174281](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/8174281acba5acb148102e2ae077c4eb7e7f4749))
* bump org.apache.maven.plugins:maven-checkstyle-plugin ([#790](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/790)) ([513ce65](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/513ce656ab5d011947f1d4ca43a9d97e45fb378a))
* bump org.apache.maven.plugins:maven-failsafe-plugin ([#780](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/780)) ([e25c297](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/e25c2973ad190d06fc3476181716931b897b7372))
* bump org.apache.maven.plugins:maven-surefire-plugin ([#779](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/779)) ([1c091a8](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/1c091a8e04b7cc3db1ebd2acc9aeed6889d75f44))

## [1.9.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.8.3...v1.9.0) (2023-10-09)


### Features

* support ColumnDefault annotation ([#763](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/763)) ([a7e74de](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/a7e74dec901705cd3efe3462e0a93b6c6a30fe98))


### Documentation

* add locking limitation ([#765](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/765)) ([a33308f](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/a33308ff9d891bbac881de0e686a4494a3dfb59b))
* update limitation section on mutations ([#762](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/762)) ([28c6392](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/28c63921b29f38fc75f10409a357ac38b9f59734))

## [1.8.3](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.8.2...v1.8.3) (2023-10-09)


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#750](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/750)) ([9341d25](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/9341d251737142f20e0da21199c135b11ed1539b))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#756](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/756)) ([729b67c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/729b67c3b90992478a8dfcb152967f4a3ee96950))

## [1.8.2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.8.1...v1.8.2) (2023-09-22)


### Bug Fixes

* JDBC connection was leaked during schema creation ([#738](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/738)) ([427fe02](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/427fe02162c1f6b439a7b1f1deee8abc01b45384))


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#744](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/744)) ([ce0ac0c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/ce0ac0cce9c9211b2ff8acbe32731960c109dfe5))

## [1.8.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.8.0...v1.8.1) (2023-09-18)


### Dependencies

* bump com.google.cloud:google-cloud-spanner-jdbc ([#689](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/689)) ([42f590c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/42f590c8c479111a67d39128d398aae3a951b01b))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#710](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/710)) ([590d17a](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/590d17a6f6896cb0da4806ef13482a86964c9ca7))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#713](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/713)) ([d82079e](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d82079e8423462d89033fd9cb6a3de2b6315d91a))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#717](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/717)) ([64da3bd](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/64da3bdec5092d1f10ecab376c2b735a4c2e1cfb))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#725](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/725)) ([1859fd9](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/1859fd94e81b71902ca9444832dcaacfc0684f34))
* bump com.google.cloud:google-cloud-spanner-jdbc ([#729](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/729)) ([fe52341](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/fe52341093a1470a60ce1c16eb02d6faa72e38e0))
* bump com.google.cloud:google-cloud-spanner-jdbc from 2.11.4 to 2.11.5 in /google-cloud-spanner-hibernate-dialect ([#680](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/680)) ([e388eaf](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/e388eaf6cc65f5519b9c70f79eb1d719838f66f1))
* bump org.apache.commons:commons-lang3 from 3.12.0 to 3.13.0 in /google-cloud-spanner-hibernate-dialect ([#681](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/681)) ([e7b20b0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/e7b20b06522bf3e812b168fa5c871386db10498f))
* bump org.apache.maven.plugins:maven-javadoc-plugin ([#728](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/728)) ([cf9c1eb](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/cf9c1ebd9233cc5a21997af45de8220f28fd1ebd))

## [1.8.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.7.0...v1.8.0) (2023-07-24)


### Features

* foreign key on delete cascade. ([#596](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/596)) ([bcd9416](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/bcd94161a7b2934c3a226a2160f2502efbaab934))


### Bug Fixes

* add default configuration for license header lint. ([#675](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/675)) ([131098c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/131098ca57b4b676e7079c18d0b2c43f35c93018))


### Documentation

* bump versions in README ([#591](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/591)) ([f835282](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/f835282b607e898a0847f910aa089e6dd8995afe))


### Dependencies

* bump google-cloud-spanner-jdbc from 2.10.0 to 2.11.0 in /google-cloud-spanner-hibernate-dialect ([#659](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/659)) ([2891c46](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/2891c46b50cad8a1d2fce4aae08e420de6f1bfca))
* bump google-cloud-spanner-jdbc from 2.11.0 to 2.11.2 in /google-cloud-spanner-hibernate-dialect ([#664](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/664)) ([928b3cf](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/928b3cf20d3107bb129b401edd8f609756c708a8))
* bump google-cloud-spanner-jdbc from 2.11.2 to 2.11.4 in /google-cloud-spanner-hibernate-dialect ([#670](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/670)) ([2f48c0f](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/2f48c0f2871b0cfdaf795392f7d4200d0d237b61))
* bump google-cloud-spanner-jdbc from 2.9.12 to 2.9.14 in /google-cloud-spanner-hibernate-dialect ([#623](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/623)) ([5902961](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/5902961a26a43715273baab1e6ebe1b46c8f8289))
* bump google-cloud-spanner-jdbc from 2.9.14 to 2.10.0 in /google-cloud-spanner-hibernate-dialect ([#650](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/650)) ([078a270](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/078a27077f5754f336b52cbef32d0ba742fe5c0b))
* bump google-cloud-spanner-jdbc from 2.9.9 to 2.9.12 in /google-cloud-spanner-hibernate-dialect ([#614](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/614)) ([9c8eb4a](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/9c8eb4ab79bef005429b4662a2a6d8cfc263c689))
* bump maven-checkstyle-plugin from 3.2.1 to 3.2.2 in /google-cloud-spanner-hibernate-dialect ([#611](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/611)) ([af8fa2f](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/af8fa2f49edf268e720a5a37bafd2a86c44420e8))
* bump maven-checkstyle-plugin from 3.2.2 to 3.3.0 in /google-cloud-spanner-hibernate-dialect ([#645](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/645)) ([a1e33ad](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/a1e33ad0f539ab23b6ec97848d6c2aed55f4a7b6))
* bump maven-deploy-plugin ([#599](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/599)) ([66f41c3](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/66f41c322e636acaa0725e3c513002cda0fc0055))
* bump maven-failsafe-plugin from 3.0.0 to 3.1.0 in /google-cloud-spanner-hibernate-dialect ([#630](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/630)) ([b57a7cd](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/b57a7cdac4495358d798843dfd992dcaa9a97d06))
* bump maven-gpg-plugin from 3.0.1 to 3.1.0 in /google-cloud-spanner-hibernate-dialect ([#627](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/627)) ([d6dfb9b](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/d6dfb9b88615e4aef0b40cfaa1e384847c622797))
* bump maven-source-plugin from 3.2.1 to 3.3.0 in /google-cloud-spanner-hibernate-dialect ([#640](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/640)) ([69d1171](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/69d1171b56733b078393a0ea0061577cb927062a))
* bump maven-surefire-plugin from 3.0.0 to 3.1.0 in /google-cloud-spanner-hibernate-dialect ([#631](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/631)) ([a352427](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/a35242786b69da6cedf66fc1830fae9365cc13c8))
* bump maven-surefire-plugin from 3.1.0 to 3.1.2 in /google-cloud-spanner-hibernate-dialect ([#653](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/653)) ([0b42277](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/0b42277b8319ef0f9b31a624fa1fdf0b4d399136))

## [1.7.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.6.0...v1.7.0) (2023-03-21)


### Features

* exclude ranges option for bit-reversed sequence ([#585](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/585)) ([c7925e9](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c7925e9c78ef5ef648016f75b06ca3b1fcf0cab2))


### Dependencies

* Bump google-cloud-spanner-jdbc ([#576](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/576)) ([873cc70](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/873cc70f9d389f65bcb40209eea0780aa6ce64a8))
* bump google-cloud-spanner-jdbc ([#588](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/588)) ([7f8e445](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/7f8e445f9ab84cd069b10252c178a302a56c319a))
* bump google-cloud-spanner-jdbc from 2.9.5 to 2.9.7 in /google-cloud-spanner-hibernate-dialect ([#564](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/564)) ([c60ad6f](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c60ad6ff904324e16ddb7f6aaf8d27c2919b6073))
* bump hibernate.version from 5.6.10.Final to 5.6.15.Final in /google-cloud-spanner-hibernate-dialect ([#542](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/542)) ([b2b1206](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/b2b1206dd49a517712562062a242c22ca38ac15a))
* bump maven-checkstyle-plugin from 3.1.2 to 3.2.1 in /google-cloud-spanner-hibernate-dialect ([#517](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/517)) ([f736f92](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/f736f92a5ff04f0f9b5fd16e9821277f6fc606e8))
* bump maven-deploy-plugin ([#535](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/535)) ([deaf26a](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/deaf26a50aea0c20638ac73892732170eb2fb31d))
* bump maven-failsafe-plugin ([#581](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/581)) ([20e7b77](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/20e7b771f402c6783cb4a86baf3c7212de33bf59))
* bump maven-failsafe-plugin from 3.0.0-M8 to 3.0.0-M9 in /google-cloud-spanner-hibernate-dialect ([#548](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/548)) ([09e8e22](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/09e8e22259744d63ad9c4f7b222a41afa22ab91a))
* bump maven-jar-plugin from 3.2.2 to 3.3.0 in /google-cloud-spanner-hibernate-dialect ([#523](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/523)) ([cff1d66](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/cff1d6657b6898ec835fb55b2aacb61dd326da58))
* bump maven-javadoc-plugin from 3.4.1 to 3.5.0 in /google-cloud-spanner-hibernate-dialect ([#554](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/554)) ([c56ef22](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c56ef2279a2e11e9401d93b7fa446736c3077678))
* bump maven-surefire-plugin from 3.0.0-M7 to 3.0.0-M8 in /google-cloud-spanner-hibernate-dialect ([#519](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/519)) ([90f63f7](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/90f63f7f71fbf27c54a37568f4aac652ef8d5999))
* bump maven-surefire-plugin from 3.0.0-M8 to 3.0.0-M9 in /google-cloud-spanner-hibernate-dialect ([#547](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/547)) ([5086bc2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/5086bc2147cce4291e8615fe2b2a0077d14c7f8a))

## [1.6.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.5.6...v1.6.0) (2023-01-19)


### Features

* support bit-reversed sequences ([#478](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/478)) ([ab80b04](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/ab80b04ab86197fc1fed14e49daec5d4b3d51e66))


### Bug Fixes

* retry transaction for sequence.next_val update ([#486](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/486)) ([132bb3c](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/132bb3c081a57dca96d6db47c25d5ec3fcec287e))
* use separate JDBC connection for extraction ([#481](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/481)) ([cf5f96d](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/cf5f96d2f8e8d33704816a510ec3fee51b43950d))

## [1.5.6](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.5.4...v1.5.6) (2022-10-26)


### Bug Fixes

* do not ignore exception during schema migration ([#471](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/471)) ([71e53f3](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/71e53f379287a39863527674f8ddfc91b93ffcb1))

### Dependencies

* bump google-cloud-spanner-jdbc from 2.7.3 to 2.7.4 ([#449](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/449)) ([c774d71](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/c774d71c29471ce89729046e22e93f4f4f0cbe00))
* bump hibernate.version from 5.6.9.Final to 5.6.10.Final ([#456](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/issues/456)) ([8b83632](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/8b836326300032c21b69cdc07275788b1302a422))


## [1.5.5](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/v1.5.4...v1.5.5) (2022-07-18)

The 1.5.5 release never went out, and 1.5.4 will be succeeded by 1.5.6.

## [1.5.4](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/1.5.3...v1.5.4) (2022-06-27)


### Dependencies

* Bump google-cloud-spanner-jdbc to 2.7.3 ([4ad5262](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/4ad52625bdf5425ea98f8c2fa1da4a1fd897fd4d))
* Bump hibernate.version to 5.6.9.Final ([4ad5262](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/commit/4ad52625bdf5425ea98f8c2fa1da4a1fd897fd4d))


## [1.5.3](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/1.5.2...1.5.3) (2022-03-01)
Upgrades the project to Hibernate 5.6.

## [1.5.2](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/1.5.1...1.5.2) (2021-12-10)
This release upgraded dependencies including log4j.

## [1.5.1](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/1.5.0...1.5.1) (2021-10-04)
This release introduces the com.google.cloud.spanner.hibernate.type.SpannerJsonType which allows for mapping JSON columns to Hibernate entity fields. The Custom Spanner Types section explains how to use this feature.


## [1.5.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/1.4.0...1.5.0) (2021-03-29)
This release adds support to map Spanner Array column types to List<?> fields in Hibernate entities.

Please see the Array Column documentation or example code for how to use this feature.

In addition, this release adds several dependency version upgrades and minor bug fixes.


## [1.4.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/1.3.0...1.4.0) (2020-09-29)
This release adds important bug fixes to improve the Cloud Spanner Hibernate Dialect support.

You can now use the Spanner Dialect with other dialects without having the Spanner dialect interfere with the Hibernate settings for other databases. Previously you would need a separate Maven profile to be able to connect to both Spanner and another database through Hibernate. (Fixed by #208 thanks to olavloite@)

Statements using both limits and offsets will now be generated correctly. (#207)



## [1.3.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/1.2.0...1.3.0) (2020-09-15)
This release adds support for the NUMERIC data type.

Hibernate entities can now declare java.math.BigDecimal fields and these will be correctly interpreted to use the NUMERIC type in Cloud Spanner in DDL and DML statements.



## [1.2.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/1.1.0...1.2.0) (2020-04-23)
This release extends the Cloud Spanner Hibernate dialect to generate Foreign Key statements during schema generation.

Changes since v1.1.0:

When Hibernate is started with hibernate.hbm2ddl.auto enabled, it will generate the correct Foreign Key clauses in the generated DDL statements for the entities using @OneToOne, @OneToMany, and @ManyToOne annotations.


## [1.1.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/1.0.0...1.1.0) (2020-02-25)
This release provides additional features for the Google Cloud Spanner Dialect for Hibernate ORM.

Changes since v1.0.0:

Schema generation in Hibernate is functional for all schema-generation modes: CREATE, CREATE-DROP, and UPDATE.
Introduced the @Interleaved annotation for generating Interleaved tables in Spanner through Hibernate.
Added support for using @Column(unique = true) which marks columns as unique in Hibernate entities in Spanner.


## [1.0.0](https://github.com/GoogleCloudPlatform/google-cloud-spanner-hibernate/compare/0.1.0...1.0.0) (2019-11-15)
The first GA release of the Google Cloud Spanner Dialect for Hibernate ORM.

Changes since v0.1.0:

InlineIdsOrClauseBulkIdStrategy is now automatically configured as the default bulk id strategy (#151)
Schema generation DDL statements are now batched for schema creation and dropping (#148)


## 0.1.0 (2019-10-15)
* The first beta release of the Google Cloud Spanner Dialect for Hibernate ORM

# Changelog

## [release/4.1.1](https://github.com/NASA-PDS/pds4-jparser/tree/release/4.1.1) (2026-12-22)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v4.1.0...release/4.1.1)

## [v4.1.0](https://github.com/NASA-PDS/pds4-jparser/tree/v4.1.0) (2026-12-21)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/release/4.1.0...v4.1.0)

## [release/4.1.0](https://github.com/NASA-PDS/pds4-jparser/tree/release/4.1.0) (2026-12-15)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v4.0.2...release/4.1.0)

**Improvements:**

- Fix code scanning alert - Comparison of narrow type with wide type in loop condition [\#98](https://github.com/NASA-PDS/pds4-jparser/issues/98)
- Upgrade JAXB per AccessInjector WARNING from previous errors [\#15](https://github.com/NASA-PDS/pds4-jparser/issues/15)

**Defects:**

- Memory mappings retained after ByteWiseFileAccessor.close\(\) prevent temporary directory cleanup on NFS [\#230](https://github.com/NASA-PDS/pds4-jparser/issues/230) [[s.low](https://github.com/NASA-PDS/pds4-jparser/labels/s.low)]
- Fix code scanning alert - Resolving XML external entity in user-controlled data [\#52](https://github.com/NASA-PDS/pds4-jparser/issues/52) [[s.low](https://github.com/NASA-PDS/pds4-jparser/labels/s.low)]

## [v4.0.2](https://github.com/NASA-PDS/pds4-jparser/tree/v4.0.2) (2026-11-10)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v4.0.1...v4.0.2)

## [v4.0.1](https://github.com/NASA-PDS/pds4-jparser/tree/v4.0.1) (2026-10-01)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v3.2.1...v4.0.1)

## [v3.2.1](https://github.com/NASA-PDS/pds4-jparser/tree/v3.2.1) (2026-06-15)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v3.1.0...v3.2.1)

**Requirements:**

- As a PDS data engineer, I want RawTableReader to use buffered bulk I/O so that large table products with millions of records can be validated without extreme performance degradation [\#197](https://github.com/NASA-PDS/pds4-jparser/issues/197)

**Defects:**

- RawTableReader readNextLine\(\) treats 0xFF data bytes as EOF due to byte-to-int sign-extension [\#200](https://github.com/NASA-PDS/pds4-jparser/issues/200) [[s.medium](https://github.com/NASA-PDS/pds4-jparser/labels/s.medium)]

## [v3.1.0](https://github.com/NASA-PDS/pds4-jparser/tree/v3.1.0) (2026-04-22)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v3.0.1...v3.1.0)

**Defects:**

- AxisArray.getSequenceNumber\(\) does not compile after IM upgrade from 1L00 to 1M00 [\#193](https://github.com/NASA-PDS/pds4-jparser/issues/193) [[s.high](https://github.com/NASA-PDS/pds4-jparser/labels/s.high)]
- Support new PDS4 IM product types \(e.g. Product\_Resource\) and document IM upgrade process [\#192](https://github.com/NASA-PDS/pds4-jparser/issues/192) [[s.medium](https://github.com/NASA-PDS/pds4-jparser/labels/s.medium)]
- Update URLUtils to ensure secure connection [\#44](https://github.com/NASA-PDS/pds4-jparser/issues/44) [[s.low](https://github.com/NASA-PDS/pds4-jparser/labels/s.low)]
- Update HTTPServletResponse to ensure secure connections [\#14](https://github.com/NASA-PDS/pds4-jparser/issues/14) [[s.low](https://github.com/NASA-PDS/pds4-jparser/labels/s.low)]

**Other closed issues:**

- Upgrade to Java 17+ per downstream validate dependency upgrades [\#180](https://github.com/NASA-PDS/pds4-jparser/issues/180)

## [v3.0.1](https://github.com/NASA-PDS/pds4-jparser/tree/v3.0.1) (2025-11-03)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v3.0.0...v3.0.1)

## [v3.0.0](https://github.com/NASA-PDS/pds4-jparser/tree/v3.0.0) (2025-11-03)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.11.0...v3.0.0)

## [v2.11.0](https://github.com/NASA-PDS/pds4-jparser/tree/v2.11.0) (2025-04-13)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.10.1...v2.11.0)

## [v2.10.1](https://github.com/NASA-PDS/pds4-jparser/tree/v2.10.1) (2024-11-08)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.8.4...v2.10.1)

**Requirements:**

- As a user, I want to read 4D arrays [\#142](https://github.com/NASA-PDS/pds4-jparser/issues/142)

## [v2.8.4](https://github.com/NASA-PDS/pds4-jparser/tree/v2.8.4) (2024-05-24)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.7.1...v2.8.4)

## [v2.7.1](https://github.com/NASA-PDS/pds4-jparser/tree/v2.7.1) (2023-12-13)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.6.0...v2.7.1)

## [v2.6.0](https://github.com/NASA-PDS/pds4-jparser/tree/v2.6.0) (2023-09-14)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.5.0...v2.6.0)

**Defects:**

- \[SECURITY\] Migrate to log4j-core / log4j-api [\#47](https://github.com/NASA-PDS/pds4-jparser/issues/47) [[s.low](https://github.com/NASA-PDS/pds4-jparser/labels/s.low)]

**Other closed issues:**

- remove antlr dependency in POM [\#95](https://github.com/NASA-PDS/pds4-jparser/issues/95)

## [v2.5.0](https://github.com/NASA-PDS/pds4-jparser/tree/v2.5.0) (2023-04-13)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.4.0...v2.5.0)

**Defects:**

- Parse failure for table fields of type ASCII\_Numeric\_Base16 [\#57](https://github.com/NASA-PDS/pds4-jparser/issues/57) [[s.medium](https://github.com/NASA-PDS/pds4-jparser/labels/s.medium)]

## [v2.4.0](https://github.com/NASA-PDS/pds4-jparser/tree/v2.4.0) (2023-01-03)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.3.1...v2.4.0)

**Other closed issues:**

- Investigate if PR\#63 is appropriate [\#64](https://github.com/NASA-PDS/pds4-jparser/issues/64)

## [v2.3.1](https://github.com/NASA-PDS/pds4-jparser/tree/v2.3.1) (2022-11-08)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.3.0...v2.3.1)

## [v2.3.0](https://github.com/NASA-PDS/pds4-jparser/tree/v2.3.0) (2022-11-03)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.2.1...v2.3.0)

## [v2.2.1](https://github.com/NASA-PDS/pds4-jparser/tree/v2.2.1) (2022-04-06)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.2.0...v2.2.1)

## [v2.2.0](https://github.com/NASA-PDS/pds4-jparser/tree/v2.2.0) (2022-04-05)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.1.1...v2.2.0)

**Improvements:**

- Improve ArrayObject accessor with new methods for improved access to the array label information [\#55](https://github.com/NASA-PDS/pds4-jparser/issues/55)

## [v2.1.1](https://github.com/NASA-PDS/pds4-jparser/tree/v2.1.1) (2021-12-10)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.1.0...v2.1.1)

## [v2.1.0](https://github.com/NASA-PDS/pds4-jparser/tree/v2.1.0) (2021-10-03)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.0.3...v2.1.0)

**Defects:**

- Software does not build in Java11 on Windows [\#42](https://github.com/NASA-PDS/pds4-jparser/issues/42) [[s.medium](https://github.com/NASA-PDS/pds4-jparser/labels/s.medium)]

## [v2.0.3](https://github.com/NASA-PDS/pds4-jparser/tree/v2.0.3) (2021-06-30)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.0.2...v2.0.3)

**Defects:**

- SNAPSHOT dependencies in 2.0.0 release [\#40](https://github.com/NASA-PDS/pds4-jparser/issues/40) [[s.low](https://github.com/NASA-PDS/pds4-jparser/labels/s.low)]

## [v2.0.2](https://github.com/NASA-PDS/pds4-jparser/tree/v2.0.2) (2021-05-11)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.0.1...v2.0.2)

## [v2.0.1](https://github.com/NASA-PDS/pds4-jparser/tree/v2.0.1) (2021-05-03)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v2.0.0...v2.0.1)

## [v2.0.0](https://github.com/NASA-PDS/pds4-jparser/tree/v2.0.0) (2021-04-08)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.11.0...v2.0.0)

**Defects:**

- NoSuchMethodError: java.nio.ByteBuffer with Java9 Builds [\#36](https://github.com/NASA-PDS/pds4-jparser/issues/36) [[s.medium](https://github.com/NASA-PDS/pds4-jparser/labels/s.medium)]

## [v1.11.0](https://github.com/NASA-PDS/pds4-jparser/tree/v1.11.0) (2021-04-03)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/1.9.0...v1.11.0)

**Improvements:**

- Upgrade pds4-jparser to build with Java11+ [\#33](https://github.com/NASA-PDS/pds4-jparser/issues/33)

**Defects:**

- NIO Library causes error when trying to build with openJDK 8 [\#32](https://github.com/NASA-PDS/pds4-jparser/issues/32) [[s.high](https://github.com/NASA-PDS/pds4-jparser/labels/s.high)]
- Update table reads for large files and improve memory footprints [\#21](https://github.com/NASA-PDS/pds4-jparser/issues/21) [[s.medium](https://github.com/NASA-PDS/pds4-jparser/labels/s.medium)]

**Other closed issues:**

- Retrofit pds4-jparser CI to use roundup-action [\#30](https://github.com/NASA-PDS/pds4-jparser/issues/30)

## [1.9.0](https://github.com/NASA-PDS/pds4-jparser/tree/1.9.0) (2020-09-09)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.8.1...1.9.0)

**Other closed issues:**

- \[SECURITY\] Update string comparisons to use .equals instead of == [\#29](https://github.com/NASA-PDS/pds4-jparser/issues/29)
- \[SECURITY\] Update constants to use proper types [\#28](https://github.com/NASA-PDS/pds4-jparser/issues/28)

## [v1.8.1](https://github.com/NASA-PDS/pds4-jparser/tree/v1.8.1) (2020-08-04)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.8.0...v1.8.1)

## [v1.8.0](https://github.com/NASA-PDS/pds4-jparser/tree/v1.8.0) (2020-05-16)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.7.1...v1.8.0)

## [v1.7.1](https://github.com/NASA-PDS/pds4-jparser/tree/v1.7.1) (2020-05-16)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.7.0...v1.7.1)

## [v1.7.0](https://github.com/NASA-PDS/pds4-jparser/tree/v1.7.0) (2020-05-08)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.6.0...v1.7.0)

## [v1.6.0](https://github.com/NASA-PDS/pds4-jparser/tree/v1.6.0) (2020-04-18)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.5.0...v1.6.0)

**Improvements:**

- Upgrade PDS4 Information Model for Build 10.1 [\#22](https://github.com/NASA-PDS/pds4-jparser/issues/22)

## [v1.5.0](https://github.com/NASA-PDS/pds4-jparser/tree/v1.5.0) (2020-03-26)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.4.2...v1.5.0)

## [v1.4.2](https://github.com/NASA-PDS/pds4-jparser/tree/v1.4.2) (2020-02-18)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.4.1...v1.4.2)

## [v1.4.1](https://github.com/NASA-PDS/pds4-jparser/tree/v1.4.1) (2020-02-18)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.4.0...v1.4.1)

## [v1.4.0](https://github.com/NASA-PDS/pds4-jparser/tree/v1.4.0) (2020-02-18)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.3.2...v1.4.0)

**Other closed issues:**

- Update POM to use PDS Parent POM [\#17](https://github.com/NASA-PDS/pds4-jparser/issues/17)

## [v1.3.2](https://github.com/NASA-PDS/pds4-jparser/tree/v1.3.2) (2019-10-19)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.3.1...v1.3.2)

## [v1.3.1](https://github.com/NASA-PDS/pds4-jparser/tree/v1.3.1) (2019-10-19)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.3.0...v1.3.1)

## [v1.3.0](https://github.com/NASA-PDS/pds4-jparser/tree/v1.3.0) (2019-10-11)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.2.0...v1.3.0)

**Improvements:**

- Ingest IM 1D00 operational release for Build 10a [\#12](https://github.com/NASA-PDS/pds4-jparser/issues/12)

## [v1.2.0](https://github.com/NASA-PDS/pds4-jparser/tree/v1.2.0) (2019-09-14)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.0.1...v1.2.0)

**Other closed issues:**

- Ingest IM 1D00 release candidate for Build 10a [\#11](https://github.com/NASA-PDS/pds4-jparser/issues/11)
- Update Maven docs to refer to Github release assets [\#10](https://github.com/NASA-PDS/pds4-jparser/issues/10)

## [v1.0.1](https://github.com/NASA-PDS/pds4-jparser/tree/v1.0.1) (2019-06-29)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/v1.0.0...v1.0.1)

**Other closed issues:**

- Prepare repository for Maven Central JAR deployment [\#6](https://github.com/NASA-PDS/pds4-jparser/issues/6)

## [v1.0.0](https://github.com/NASA-PDS/pds4-jparser/tree/v1.0.0) (2019-06-27)

[Full Changelog](https://github.com/NASA-PDS/pds4-jparser/compare/94f50b01a34611730c57d48e0029650627c65825...v1.0.0)

**Other closed issues:**

- Add classes from pds-utils dependency [\#2](https://github.com/NASA-PDS/pds4-jparser/issues/2)
- Update repo with licensing and complete open source [\#1](https://github.com/NASA-PDS/pds4-jparser/issues/1)



\* *This Changelog was automatically generated by [github_changelog_generator](https://github.com/github-changelog-generator/github-changelog-generator)*

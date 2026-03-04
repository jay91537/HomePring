# 1주차 범위 (IoC 기초)

## 목표
최소한의 IoC 컨테이너 기반을 만든다.
- Bean 메타데이터를 등록할 수 있어야 한다.
- Bean 이름으로 메타데이터를 조회할 수 있어야 한다.
- 싱글톤 인스턴스를 레지스트리에서 관리할 수 있어야 한다.

## 이번 주에 포함되는 범위
- `id`, `className`, `scope`를 가지는 `BeanDefinition` 모델
- `BeanDefinitionRegistry` 인터페이스와 메모리 기반 구현체
- `SingletonBeanRegistry` 인터페이스와 메모리 기반 구현체
- Maven Wrapper 및 JUnit 5 테스트 환경

## 이번 주에 하지 않는 범위 (2주차 이후)
- 생성자 주입, 세터 주입
- 애너테이션 처리 (`@Component`, `@Autowired`)
- Bean 생명주기 콜백
- AOP, MVC, 트랜잭션 관리
- XML을 읽어서 BeanDefinition으로 변환하는 기능

## 완료 기준
- `./mvnw test` 실행 시 테스트가 통과해야 한다.
- BeanDefinition 등록과 조회가 동작해야 한다.
- 싱글톤 등록과 조회가 동작해야 한다.

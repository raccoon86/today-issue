# 🔥 핫이슈 찬반 토론 커뮤니티 플랫폼

<p align="center">
  <a href="#">
    <img src="https://img.shields.io/badge/Status-Completed-green" alt="Project Status">
  </a>
  <a href="#">
    <img src="https://img.shields.io/badge/Platform-Android%20Native-orange" alt="Platform">
  </a>
  <a href="#">
    <img src="https://img.shields.io/badge/Language-Kotlin-blue" alt="Language">
  </a>
</p>

## 📌 프로젝트 개요
**핫이슈 찬반 토론 커뮤니티 플랫폼**은 실시간으로 사회, 문화, 정치 등 다양한 이슈를 다루며,  
사용자들이 **찬반 의견으로 나뉘어 자유롭게 토론**할 수 있는 모바일 애플리케이션입니다.  

- **기간**: 2022.09 ~ 2022.12  
- **팀 구성**: 서버 개발자, iOS 개발자, 기획자, 디자이너, 안드로이드 개발자(본인)  
- 이후 “**유튜브 영상 콘텐츠 기반 여론 반영 커뮤니티 플랫폼**” 프로젝트로 확장하는 데 큰 기반이 되었습니다.  

---

## 🚀 주요 기능
- 토론 주제(사회, 문화, 정치 등) 생성 및 참여  
- 찬반 투표 및 댓글 작성 기능  
- 실시간 토론 참여자 현황 조회  
- 푸시 알림(Firebase Cloud Messaging)으로 토론 시작/참여 알림  
- 직관적인 UI/UX 및 애니메이션 기반 사용자 경험 제공  

---

## 🛠 기술 스택
- **언어**: Kotlin  
- **아키텍처**: MVVM (Model-View-ViewModel)  
- **Android Jetpack**: ViewModel · LiveData · Navigation  
- **DI (의존성 주입)**: Dagger2 · Hilt  
- **비동기 처리**: Coroutines · Flow  
- **네트워크**: Retrofit2 · OkHttp  
- **UI/UX**: Material Design · Custom Animation  
- **푸시 알림**: Firebase Cloud Messaging  

---

## 🧩 아키텍처
MVVM 아키텍처 모델을 적용하여 **명확한 책임 분리**와 **테스트 용이성**을 확보했습니다.  

```mermaid
flowchart TD
    A[View - Activity/Fragment] -->|Observe| B[ViewModel]
    B -->|LiveData / Flow| A
    B --> C[Repository]
    C --> D[Remote DataSource - Retrofit2/OkHttp]
    C --> E[Local DataSource - Room/DB]

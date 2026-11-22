# Stealth Camera

## 개요
**Stealth Camera**는 libxposed 기반 모듈로, 지원 대상 카메라 앱의 셔터음 제한 설정을 우회해 무음 촬영 설정을 사용할 수 있게 합니다. 대상은 Xiaomi/Poco Camera (`com.android.camera`), Lenovo Zui Camera (`com.zui.camera`), Lenovo Tab Camera (`com.lenovotab.camera`), LineageOS Aperture (`org.lineageos.aperture`), Open Camera (`net.sourceforge.opencamera`)입니다.

## 주요 기능
- **무음 설정 활성화:** 대상 앱별 국가 코드, 설정 값 또는 셔터음 관련 메서드를 후킹합니다.

## 구현 방식
1. **대상 앱별 후킹:** 각 앱의 구현에 따라 국가 코드나 셔터음 관련 설정·메서드의 반환값을 조정합니다.

## 소스 코드
소스 코드는 GitHub에서 확인할 수 있습니다: [Stealth Camera 소스 코드](https://github.com/forumi0721/StealthCamera)

## License
이 프로젝트는 Apache License v2.0을 따릅니다. 자세한 내용은 [LICENSE](https://github.com/forumi0721/StealthCamera/blob/main/LICENSE)를 참고하세요.

## 설치 방법
1. **LSPosed 설치**
   - 모듈을 사용하려면 LSPosed가 필요합니다. 일반적으로 루팅된 기기에 설치합니다.
2. **Stealth Camera 다운로드 및 설치**
   - [Release 페이지](https://github.com/forumi0721/StealthCamera/releases)에서 최신 버전을 다운로드하여 설치합니다.
3. **LSPosed에서 활성화**
   - LSPosed에서 Stealth Camera 모듈을 활성화하고 적용할 대상 앱을 모듈 범위(scope)로 선택합니다.

## 빌드
- 이 모듈은 libxposed API를 사용합니다. JDK 27 환경에서 `./build.sh debug`로 디버그 APK를, `./build.sh release`로 서명된 릴리즈 APK를 빌드합니다. GitHub Actions는 `main` push 시 디버그 빌드를 실행하고 `vMAJOR.MINOR.PATCH` 태그 push 시 릴리즈를 생성합니다.

## 중요 사항
- 무음 기능 활성화는 법적 규제를 따르는 범위 내에서 사용해야 합니다.

## 문의
앱 사용 중 문제가 발생하거나 문의사항이 있으면 [Issues 페이지](https://github.com/forumi0721/StealthCamera/issues)를 통해 알려주세요.


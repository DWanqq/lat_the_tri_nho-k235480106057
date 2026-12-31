# Môn học: Phát triển ứng dụng trên thiết bị di động (Android)

- **Mã học phần:** TEE0419
- **Bài tập:** Bài tập số 2 — Vibe coding ứng dụng Android với Google AI Studio
- **Đề tài:** Xây dựng ứng dụng trò chơi **Lật Thẻ Trí Nhớ (Memory Match)** trên Android

## Thông tin tác giả

- **Họ và tên:** Trần Đình Quang
- **Mã số sinh viên:** K235480106057
- **Lớp:** 59KMT
- **Môn học:** Phát triển ứng dụng trên thiết bị di động (Android)
- **Mã học phần:** TEE0419

# Nhật ký thực hiện đề tài

Tôi ghi lại nhật ký này để trình bày toàn bộ quá trình thực hiện đề tài, từ khi hình thành ý tưởng, xây dựng prompt, sinh mã nguồn bằng Google AI Studio, đưa mã nguồn lên GitHub, biên dịch bằng Android Studio, chạy thử trên điện thoại thật cho đến khi hoàn thiện repository. Mỗi giai đoạn đều được tôi ghi rõ nội dung đã làm, kết quả đạt được và ảnh minh chứng tương ứng. Tôi chia nhật ký thành sáu phần để giảng viên dễ theo dõi quá trình thực hiện và đối chiếu với mã nguồn, tài liệu cùng thư mục ảnh minh chứng trong repository.

## Phần 1. Hình thành ý tưởng và xây dựng prompt

Tôi lựa chọn đề tài **Lật Thẻ Trí Nhớ** vì đây là một trò chơi quen thuộc, có luật chơi dễ hiểu nhưng vẫn đủ logic để thể hiện khả năng phân tích và phát triển ứng dụng Android. Trong trò chơi, người chơi lần lượt lật hai thẻ để tìm hai thẻ có hình giống nhau. Người chơi cần ghi nhớ vị trí của những thẻ đã lật trước đó, hoàn thành ván chơi trong số lượt và thời gian càng ít càng tốt.

Khi xây dựng ý tưởng, tôi không chỉ hướng tới việc hoàn thành bài tập mà còn định hướng phát triển ứng dụng thành một sản phẩm có khả năng sử dụng trong thực tế. Trong tương lai, ứng dụng có thể được mở rộng thành trò chơi rèn luyện trí nhớ cho học sinh, công cụ hỗ trợ đào tạo hoặc sản phẩm tương tác phục vụ doanh nghiệp. Doanh nghiệp có thể thay đổi hình ảnh trên thẻ bằng logo, sản phẩm hoặc nội dung thương hiệu để giới thiệu sản phẩm và tăng mức độ tương tác với khách hàng.

Sau khi xác định ý tưởng, tôi xây dựng prompt chi tiết để mô tả cho Google AI Studio. Trong prompt, tôi nêu rõ tên ứng dụng, luật chơi, hai mức độ khó, chức năng đếm lượt, đếm thời gian, hiển thị số cặp thẻ đã tìm được, hộp thoại thắng game và yêu cầu chạy hoàn toàn offline. Tôi cũng yêu cầu ứng dụng sử dụng Kotlin, Jetpack Compose, Material 3, emoji có sẵn và đặt phiên bản Android tối thiểu là minSdk 24 để có thể chạy trên điện thoại Redmi Note 8.

Phần này tôi trình bày bằng nội dung văn bản và không sử dụng ảnh minh chứng. Ảnh minh chứng bắt đầu từ giai đoạn tôi dán prompt vào Google AI Studio ở phần tiếp theo.

## Phần 2. Sinh mã nguồn bằng Google AI Studio

Sau khi hoàn thiện prompt, tôi truy cập Google AI Studio và dán toàn bộ nội dung prompt vào công cụ. Tôi kiểm tra lại prompt trước khi gửi để bảo đảm các yêu cầu quan trọng như luật chơi, mức độ khó, công nghệ sử dụng và thông tin tác giả trong README đều được mô tả đầy đủ.

**Ảnh 01 — Prompt đã được dán vào Google AI Studio.** Ảnh này minh chứng nội dung prompt tôi sử dụng để yêu cầu AI sinh mã nguồn ứng dụng. Khi chụp, tôi giữ toàn bộ màn hình, bảo đảm nhìn thấy nội dung prompt, thanh tab trình duyệt, thanh taskbar và thời gian thực tế trên máy tính.

<a href="images/01-aistudio-prompt.png"><img src="images/01-aistudio-prompt.png" alt="01-aistudio-prompt.png" width="700"></a>

Sau khi gửi prompt, Google AI Studio tiến hành sinh mã nguồn ứng dụng Android bằng Kotlin và Jetpack Compose. Tôi kiểm tra bản xem trước để đánh giá giao diện, lưới thẻ, cách hiển thị số lượt, thời gian và trạng thái lật thẻ. Việc kiểm tra bản xem trước giúp tôi xác định ứng dụng đã đúng ý tưởng ban đầu trước khi tải mã nguồn về máy.

**Ảnh 02 — Google AI Studio sinh mã nguồn và hiển thị bản xem trước của trò chơi.** Ảnh này minh chứng quá trình AI tạo mã nguồn và kết quả giao diện ban đầu của ứng dụng Lật Thẻ Trí Nhớ.

<a href="images/02-aistudio-sinh-code.png"><img src="images/02-aistudio-sinh-code.png" alt="02-aistudio-sinh-code.png" width="700"></a>

Kết quả của giai đoạn này là tôi có được mã nguồn Android ban đầu do Google AI Studio sinh ra. Tôi tải project về máy tính, giải nén và kiểm tra cấu trúc thư mục trước khi đưa mã nguồn lên GitHub.

## Phần 3. Đưa mã nguồn lên GitHub và hoàn thiện README

Tôi tạo repository trên GitHub với tên `lat_the_tri_nho-k235480106057` và đặt ở chế độ **Public** để giảng viên có thể truy cập kiểm tra. Sau đó, tôi tải mã nguồn của project lên repository, bao gồm thư mục `app`, file `build.gradle.kts`, file `gradle.properties` và file `settings.gradle.kts`.

**Ảnh 03 — Repository GitHub đã có mã nguồn của ứng dụng.** Ảnh này minh chứng mã nguồn đã được đưa lên GitHub thành công, repository ở chế độ Public và hiển thị các file, thư mục chính của project.

<a href="images/03-github-repo-code.png"><img src="images/03-github-repo-code.png" alt="03-github-repo-code.png" width="700"></a>

Sau khi đưa mã nguồn lên GitHub, tôi hoàn thiện file `README.md`. Tôi trình bày README theo thứ tự môn học, đề tài, thông tin tác giả, giới thiệu đề tài, ý tưởng, mục tiêu, đối tượng sử dụng, luật chơi, chức năng, công nghệ, quy trình thực hiện, cấu trúc repository, hướng dẫn chạy ứng dụng, kiểm thử, định hướng phát triển và kết quả đạt được. Tôi sử dụng ngôi xưng “tôi” để thể hiện rõ trách nhiệm của người thực hiện, đồng thời viết các phần có nhiều nội dung theo dạng đoạn văn để tài liệu mạch lạc và chuyên nghiệp hơn.

**Ảnh 04 — File README hiển thị thông tin môn học, đề tài và tác giả.** Ảnh này minh chứng README đã được hoàn thiện, trong đó có họ tên, mã số sinh viên, lớp, môn học và mã học phần của tôi.

<a href="images/04-github-readme.png"><img src="images/04-github-readme.png" alt="04-github-readme.png" width="700"></a>

Kết quả của giai đoạn này là mã nguồn đã được quản lý trên GitHub và tài liệu giới thiệu dự án đã được trình bày đầy đủ. Repository ở chế độ Public giúp giảng viên và người dùng khác có thể xem mã nguồn, đọc tài liệu và tải project về để chạy thử.

## Phần 4. Mở project, kiểm tra mã nguồn và biên dịch APK bằng Android Studio

Sau khi hoàn thiện repository, tôi tải mã nguồn về máy tính và mở project bằng Android Studio. Tôi mở đúng thư mục gốc của project, là thư mục chứa file `settings.gradle.kts`, thư mục `app` và các file cấu hình Gradle.

**Ảnh 05 — Project được mở trong Android Studio.** Ảnh này minh chứng tôi đã mở đúng project Lật Thẻ Trí Nhớ trong môi trường phát triển Android Studio.

<a href="images/05-android-studio-mo-project.png"><img src="images/05-android-studio-mo-project.png" alt="05-android-studio-mo-project.png" width="700"></a>

Sau khi mở project, tôi chờ Android Studio thực hiện Gradle Sync. Quá trình này giúp Android Studio đọc cấu hình project, tải các thư viện cần thiết và chuẩn bị môi trường biên dịch. Tôi kiểm tra kết quả đồng bộ để bảo đảm project không còn lỗi cấu hình trước khi tiếp tục kiểm tra mã nguồn.

**Ảnh 06 — Gradle Sync hoàn tất trong Android Studio.** Ảnh này minh chứng project đã được đồng bộ thành công và sẵn sàng cho quá trình kiểm tra, biên dịch.

<a href="images/06-android-studio-gradle-sync.png"><img src="images/06-android-studio-gradle-sync.png" alt="06-android-studio-gradle-sync.png" width="700"></a>

Tiếp theo, tôi mở file `MainActivity.kt` để kiểm tra mã nguồn chính của ứng dụng. Đây là file chứa giao diện và logic xử lý quan trọng của trò chơi, bao gồm trạng thái thẻ, thao tác lật thẻ, kiểm tra cặp thẻ giống nhau, đếm lượt, đếm thời gian và xử lý khi người chơi thắng. Việc đọc lại mã nguồn giúp tôi hiểu cấu trúc chương trình do AI sinh ra thay vì chỉ sử dụng mã nguồn một cách thụ động.

**Ảnh 07 — Mã nguồn chính trong file MainActivity.kt.** Ảnh này minh chứng tôi đã kiểm tra file mã nguồn chính của ứng dụng trong Android Studio.

<a href="images/07-android-studio-mainactivity.png"><img src="images/07-android-studio-mainactivity.png" alt="07-android-studio-mainactivity.png" width="700"></a>

Sau khi kiểm tra mã nguồn, tôi tiến hành biên dịch ứng dụng và xuất file APK bằng chức năng **Build APK(s)** trong Android Studio. Quá trình biên dịch thành công cho thấy mã nguồn, cấu hình Gradle và các thư viện của project đã đáp ứng yêu cầu để tạo thành ứng dụng Android có thể cài đặt.

**Ảnh 08 — Android Studio báo biên dịch APK thành công.** Ảnh này minh chứng ứng dụng đã được biên dịch thành công và file APK đã được tạo ra.

<a href="images/08-android-studio-build-apk.png"><img src="images/08-android-studio-build-apk.png" alt="08-android-studio-build-apk.png" width="700"></a>

Sau khi biên dịch, tôi mở thư mục chứa kết quả đầu ra để kiểm tra file APK. File APK là sản phẩm có thể cài đặt trực tiếp trên điện thoại Android, đồng thời là minh chứng cho thấy project không chỉ dừng lại ở mã nguồn mà đã tạo được ứng dụng hoàn chỉnh.

**Ảnh 09 — File APK sau khi biên dịch thành công.** Ảnh này minh chứng file APK của ứng dụng đã tồn tại trong thư mục đầu ra của project.

<a href="images/09-file-apk.png"><img src="images/09-file-apk.png" alt="09-file-apk.png" width="700"></a>

Kết quả của giai đoạn này là project đã được mở, đồng bộ, kiểm tra mã nguồn và biên dịch thành công bằng Android Studio. Tôi đã tạo được file APK và sẵn sàng cài đặt, chạy thử ứng dụng trên điện thoại thật.

## Phần 5. Cài đặt và chạy thử ứng dụng trên điện thoại thật Redmi Note 8

Để kiểm tra ứng dụng trong điều kiện sử dụng thực tế, tôi chạy thử sản phẩm trên điện thoại thật Redmi Note 8 thay vì chỉ sử dụng máy ảo. Trước khi kết nối điện thoại với Android Studio, tôi bật chế độ nhà phát triển và chức năng **Gỡ lỗi USB** trên điện thoại. Tôi đồng thời bật chức năng **Cài đặt qua USB** để Android Studio có thể cài đặt ứng dụng trực tiếp lên thiết bị.

**Ảnh 10 — Điện thoại Redmi Note 8 đã bật Gỡ lỗi USB.** Ảnh này được chụp trực tiếp trên điện thoại, minh chứng tôi đã chuẩn bị thiết bị thật để kết nối với Android Studio.

<a href="images/10-redmi-usb-debugging.png"><img src="images/10-redmi-usb-debugging.png" alt="10-redmi-usb-debugging.png" width="400"></a>

Sau khi chuẩn bị điện thoại, tôi kết nối thiết bị với máy tính bằng cáp USB có khả năng truyền dữ liệu. Tôi kiểm tra thanh thiết bị trong Android Studio để bảo đảm phần mềm đã nhận diện đúng điện thoại Redmi Note 8 trước khi bấm nút Run.

**Ảnh 11 — Android Studio nhận diện điện thoại Redmi Note 8.** Ảnh này minh chứng điện thoại thật đã được kết nối thành công với Android Studio và sẵn sàng để cài đặt, chạy ứng dụng.

<a href="images/11-android-studio-nhan-redmi.png"><img src="images/11-android-studio-nhan-redmi.png" alt="11-android-studio-nhan-redmi.png" width="700"></a>

Khi ứng dụng được cài đặt và mở trên điện thoại, tôi kiểm tra mức độ **Dễ** với lưới thẻ 3x4. Tôi thực hiện thao tác lật thẻ, kiểm tra hai thẻ giống nhau, hai thẻ khác nhau, bộ đếm lượt, bộ đếm thời gian và số cặp thẻ đã tìm được.

**Ảnh 12 — Ứng dụng đang chạy ở mức Dễ trên điện thoại thật.** Ảnh này được chụp trực tiếp trên Redmi Note 8, minh chứng giao diện lưới thẻ 3x4 và quá trình chơi ở mức độ dễ.

<a href="images/12-app-dang-choi-de.png"><img src="images/12-app-dang-choi-de.png" alt="12-app-dang-choi-de.png" width="400"></a>

Sau khi kiểm tra mức Dễ, tôi chuyển sang mức **Khó** với lưới thẻ 4x4. Mức này có số lượng thẻ nhiều hơn, yêu cầu người chơi ghi nhớ nhiều vị trí hơn và tập trung cao hơn. Tôi kiểm tra khả năng hiển thị của lưới thẻ, tốc độ phản hồi khi chạm và tính chính xác của logic trò chơi.

**Ảnh 13 — Ứng dụng đang chạy ở mức Khó trên điện thoại thật.** Ảnh này được chụp trực tiếp trên Redmi Note 8, minh chứng giao diện lưới thẻ 4x4 và quá trình chơi ở mức độ khó.

<a href="images/13-app-do-kho-kho.png"><img src="images/13-app-do-kho-kho.png" alt="13-app-do-kho-kho.png" width="400"></a>

Cuối cùng, tôi chơi hoàn thành một ván để kiểm tra điều kiện thắng. Khi tìm đủ tất cả các cặp thẻ, ứng dụng hiển thị hộp thoại thông báo thắng game cùng với số lượt và thời gian hoàn thành. Tôi đồng thời kiểm tra chức năng chơi lại và tạo ván mới để bảo đảm người chơi có thể tiếp tục sử dụng ứng dụng một cách thuận tiện.

**Ảnh 14 — Hộp thoại thông báo thắng game trên điện thoại thật.** Ảnh này được chụp trực tiếp trên Redmi Note 8, minh chứng ứng dụng xử lý đúng điều kiện thắng và hiển thị thành tích của người chơi.

<a href="images/14-app-thang-game.png"><img src="images/14-app-thang-game.png" alt="14-app-thang-game.png" width="400"></a>

Kết quả của giai đoạn này là ứng dụng đã được cài đặt và chạy thành công trên điện thoại thật. Hai mức độ khó, logic lật thẻ, bộ đếm lượt, bộ đếm thời gian, tiến trình chơi và thông báo thắng đều được tôi kiểm tra trong điều kiện sử dụng thực tế.

## Phần 6. Hoàn thiện repository và chuẩn bị nộp bài

Sau khi hoàn thành quá trình biên dịch và chạy thử, tôi quay lại GitHub để hoàn thiện repository. Tôi kiểm tra mã nguồn, file `README.md`, file `nhatky.md` và thư mục `images/` chứa 15 ảnh minh chứng. Tôi đặt tên các ảnh theo đúng thứ tự từ 01 đến 15 để giảng viên dễ dàng đối chiếu với từng giai đoạn trong nhật ký.

Tôi kiểm tra lại các liên kết ảnh trong file `nhatky.md` để bảo đảm toàn bộ ảnh hiển thị đúng trên GitHub. Tôi cũng kiểm tra repository ở chế độ Public để giảng viên có thể truy cập bằng link nộp bài mà không cần đăng nhập vào tài khoản của tôi.

**Ảnh 15 — Repository hoàn thiện với mã nguồn, README, nhật ký và thư mục ảnh minh chứng.** Ảnh này minh chứng sản phẩm cuối cùng đã được tổ chức đầy đủ trên GitHub và sẵn sàng để nộp link qua Google Form.

<a href="images/15-repo-hoan-thien.png"><img src="images/15-repo-hoan-thien.png" alt="15-repo-hoan-thien.png" width="700"></a>

Kết quả cuối cùng, tôi đã hoàn thành ứng dụng **Lật Thẻ Trí Nhớ** với hai mức độ khó, chức năng xáo trộn thẻ, đếm lượt, đếm thời gian, hiển thị tiến trình chơi và thông báo thắng game. Ứng dụng được biên dịch thành công bằng Android Studio, chạy được trên điện thoại thật Redmi Note 8 và hoạt động hoàn toàn offline.

Thông qua quá trình thực hiện, tôi hiểu rõ hơn về cách xây dựng prompt cho công cụ AI, kiểm tra mã nguồn do AI sinh ra, sử dụng Android Studio, quản lý dự án trên GitHub và viết tài liệu kỹ thuật. Tôi xem phiên bản hiện tại là nền tảng ban đầu để tiếp tục phát triển thành sản phẩm phục vụ người dùng cá nhân, hỗ trợ giáo dục hoặc tùy biến theo nhu cầu của doanh nghiệp trong tương lai.

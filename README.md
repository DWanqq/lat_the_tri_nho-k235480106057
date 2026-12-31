# Môn học: Phát triển ứng dụng trên thiết bị di động 

- **Mã học phần:** TEE0419
- **Bài tập:** Bài tập số 2 — Vibe coding ứng dụng Android với Google AI Studio
- **Đề tài:** Xây dựng ứng dụng trò chơi **Lật Thẻ Trí Nhớ (Memory Match)** trên Android

## Thông tin tác giả

- **Họ và tên:** Trần Đình Quang
- **Mã số sinh viên:** K235480106057
- **Lớp:** 59KMT
- **Môn học:** Phát triển ứng dụng trên thiết bị di động 
- **Mã học phần:** TEE0419

## 1. Giới thiệu đề tài

  Tôi thực hiện đề tài **Lật Thẻ Trí Nhớ** với mục tiêu xây dựng một ứng dụng trò chơi trên nền tảng Android có giao diện trực quan, luật chơi dễ hiểu và logic xử lý rõ ràng. Trong trò chơi, người chơi lần lượt lật hai thẻ để tìm ra hai thẻ có hình giống nhau. Người chơi cần ghi nhớ vị trí của những thẻ đã được lật trước đó, từ đó đưa ra lựa chọn chính xác và hoàn thành ván chơi trong số lượt cùng thời gian càng ít càng tốt.

  Ứng dụng được tôi thiết kế theo hướng gọn nhẹ và thân thiện với người dùng. Toàn bộ trò chơi được hiển thị trên một màn hình chính, giúp người chơi dễ dàng theo dõi lưới thẻ, số lượt đã chơi, thời gian và số cặp thẻ đã tìm được. Ứng dụng hoạt động hoàn toàn offline, không yêu cầu đăng nhập, không sử dụng cơ sở dữ liệu và không tải dữ liệu từ Internet. Nhờ đó, ứng dụng có dung lượng nhỏ, khởi động nhanh và phù hợp với nhiều dòng điện thoại Android.

  Mặc dù xuất phát từ một bài tập của môn học, tôi không xem sản phẩm này chỉ là một chương trình phục vụ việc nộp bài. Tôi định hướng xây dựng ứng dụng như một sản phẩm có khả năng tiếp tục hoàn thiện và mở rộng trong tương lai. Nếu được phát triển thêm, ứng dụng có thể trở thành trò chơi rèn luyện trí nhớ cho học sinh, công cụ hỗ trợ đào tạo hoặc sản phẩm tương tác phục vụ hoạt động quảng bá của doanh nghiệp.

## 2. Ý tưởng và bối cảnh thực hiện

  Tôi lựa chọn trò chơi lật thẻ vì đây là một trò chơi quen thuộc, có luật chơi đơn giản và phù hợp với nhiều đối tượng người dùng. Tuy nhiên, để sản phẩm có tính hoàn chỉnh và tạo được sự thử thách, tôi đã bổ sung hai mức độ khó, bộ đếm số lượt, bộ đếm thời gian, thông tin số cặp thẻ đã tìm được và hộp thoại thông báo kết quả khi người chơi thắng. Những chức năng này giúp người chơi không chỉ hoàn thành ván chơi mà còn có thể tự đánh giá khả năng ghi nhớ của mình và cố gắng cải thiện thành tích trong những lần chơi tiếp theo.

  Thông qua đề tài, tôi muốn rèn luyện khả năng phân tích yêu cầu, xây dựng prompt cho công cụ trí tuệ nhân tạo, đọc hiểu và kiểm tra mã nguồn được sinh ra, đồng thời thực hành quy trình biên dịch, cài đặt và kiểm thử ứng dụng Android trên thiết bị thật. Đây là những kỹ năng cần thiết trong quá trình học tập cũng như trong công việc phát triển phần mềm sau này.

  Bên cạnh mục tiêu học tập, tôi cũng quan tâm đến khả năng ứng dụng sản phẩm vào thực tế. Một trò chơi ghi nhớ có thể được doanh nghiệp sử dụng để giới thiệu sản phẩm, xây dựng hình ảnh thương hiệu, tổ chức chương trình tương tác với khách hàng hoặc đào tạo nhân viên theo hình thức vừa học vừa chơi. Vì vậy, ngay từ phiên bản đầu tiên, tôi đã chú ý đến cấu trúc chương trình, cách tổ chức mã nguồn và tài liệu dự án để thuận tiện cho việc bảo trì, nâng cấp và mở rộng về sau.

## 3. Mục tiêu của đề tài

  Mục tiêu đầu tiên của tôi là xây dựng được một ứng dụng Android hoàn chỉnh, có giao diện rõ ràng và thao tác đơn giản. Người chơi chỉ cần chạm vào thẻ để lật, theo dõi thông tin ván chơi trên màn hình và nhận được thông báo khi hoàn thành. Giao diện cần hiển thị tốt trên điện thoại, các thẻ phải có kích thước phù hợp và trạng thái của từng thẻ phải dễ nhận biết.

  Mục tiêu tiếp theo là áp dụng phương pháp vibe coding bằng Google AI Studio vào quá trình phát triển. Tôi xây dựng prompt mô tả chi tiết ý tưởng, luật chơi, chức năng, giao diện và yêu cầu kỹ thuật, sau đó sử dụng công cụ AI để hỗ trợ sinh mã nguồn. Tuy nhiên, tôi không sử dụng mã nguồn một cách thụ động mà cần kiểm tra lại cấu trúc chương trình, logic xử lý và khả năng biên dịch của sản phẩm.

  Ngoài ra, tôi đặt mục tiêu biên dịch thành công ứng dụng bằng Android Studio, xuất được file APK và chạy thử trên điện thoại thật Redmi Note 8. Mã nguồn, tài liệu giới thiệu, nhật ký thực hiện và ảnh minh chứng được tôi quản lý trên GitHub ở chế độ Public để giảng viên có thể truy cập, kiểm tra và đánh giá quá trình thực hiện.

  Về lâu dài, tôi mong muốn phát triển ứng dụng thành một sản phẩm có giá trị sử dụng thực tế. Sản phẩm có thể phục vụ người dùng cá nhân, hỗ trợ hoạt động giáo dục hoặc được tùy biến theo nhu cầu của doanh nghiệp. Đây cũng là định hướng giúp tôi tiếp cận việc lập trình không chỉ ở góc độ kỹ thuật mà còn ở góc độ sản phẩm, người dùng và thị trường.

## 4. Đối tượng sử dụng

  Ứng dụng hướng tới nhiều nhóm người dùng khác nhau. Đối với học sinh và sinh viên, trò chơi giúp rèn luyện khả năng ghi nhớ, sự tập trung và tốc độ quan sát trong thời gian ngắn. Đối với người dùng phổ thông, đây là một trò chơi giải trí nhẹ, dễ chơi và không yêu cầu kết nối Internet.

  Trong môi trường giáo dục, giáo viên có thể sử dụng trò chơi như một hoạt động khởi động hoặc bài tập rèn luyện trí nhớ cho học sinh. Nếu được mở rộng thêm các chủ đề như từ vựng, hình ảnh, quốc kỳ hoặc kiến thức chuyên ngành, ứng dụng còn có thể hỗ trợ quá trình học tập theo hình thức tương tác.

  Đối với doanh nghiệp, ứng dụng có thể được tùy biến thành trò chơi quảng bá thương hiệu, giới thiệu sản phẩm hoặc đào tạo nhân viên. Doanh nghiệp có thể thay đổi hình ảnh trên thẻ bằng logo, sản phẩm, biểu tượng hoặc nội dung cần truyền tải. Cách tiếp cận này giúp người dùng tiếp cận thông tin một cách tự nhiên, đồng thời tăng mức độ tương tác với thương hiệu.

## 5. Luật chơi

  Khi bắt đầu, người chơi lựa chọn mức độ **Dễ** hoặc **Khó**. Sau khi ván chơi được tạo, toàn bộ thẻ sẽ được xáo trộn ngẫu nhiên và úp xuống màn hình. Người chơi chạm vào một thẻ để lật thẻ và xem hình bên dưới, sau đó tiếp tục lựa chọn thẻ thứ hai.

  Nếu hai thẻ có hình giống nhau, hai thẻ sẽ được giữ nguyên ở trạng thái đã mở và được tính là một cặp thẻ đã tìm đúng. Nếu hai thẻ có hình khác nhau, hệ thống sẽ giữ hai thẻ trong khoảng 0,7 giây để người chơi quan sát và ghi nhớ vị trí, sau đó tự động úp hai thẻ lại. Mỗi lần người chơi lật hai thẻ được tính là một lượt chơi.

  Thời gian của ván chơi được tính từ khi bắt đầu cho đến khi người chơi tìm đủ tất cả các cặp thẻ. Khi hoàn thành, ứng dụng hiển thị hộp thoại thông báo thắng game cùng với số lượt và thời gian hoàn thành. Người chơi có thể chọn chơi lại hoặc bắt đầu một ván mới với vị trí thẻ được xáo trộn lại.

## 6. Chức năng chính

### 6.1. Hai mức độ khó

  Ứng dụng cung cấp hai mức độ khó để phù hợp với khả năng của từng người chơi. Mức **Dễ** sử dụng lưới thẻ 3x4, gồm 12 thẻ tương ứng với 6 cặp thẻ. Mức **Khó** sử dụng lưới thẻ 4x4, gồm 16 thẻ tương ứng với 8 cặp thẻ. Khi chuyển sang mức khó hơn, số lượng thẻ tăng lên, yêu cầu người chơi phải ghi nhớ nhiều vị trí hơn và tập trung cao hơn.

### 6.2. Xáo trộn thẻ ngẫu nhiên

  Ở mỗi ván chơi, vị trí của các thẻ được xáo trộn ngẫu nhiên. Nhờ đó, người chơi không thể ghi nhớ cố định vị trí của ván trước và mỗi ván chơi đều mang lại trải nghiệm mới. Chức năng này cũng giúp tăng tính công bằng và khả năng chơi lại của ứng dụng.

### 6.3. Đếm số lượt và thời gian

  Ứng dụng tự động đếm số lượt lật thẻ và thời gian chơi. Hai thông tin này giúp người chơi đánh giá thành tích của mình sau mỗi ván. Người chơi hoàn thành trò chơi với số lượt và thời gian càng ít thì khả năng ghi nhớ và quan sát càng tốt.

### 6.4. Hiển thị tiến trình chơi

  Trong quá trình chơi, ứng dụng hiển thị số cặp thẻ đã tìm được. Thông tin này giúp người chơi biết mình đã hoàn thành bao nhiêu phần của ván chơi và còn bao nhiêu cặp thẻ cần tìm.

### 6.5. Thông báo thắng và chơi lại

  Khi người chơi tìm đủ tất cả các cặp thẻ, ứng dụng hiển thị hộp thoại thông báo thắng game kèm theo thành tích đạt được. Người chơi có thể bắt đầu ván mới ngay mà không cần khởi động lại ứng dụng.

### 6.6. Hoạt động offline

  Ứng dụng sử dụng emoji có sẵn trong hệ thống để hiển thị hình trên thẻ. Ứng dụng không gọi API, không tải hình ảnh từ Internet và không yêu cầu quyền truy cập đặc biệt. Vì vậy, người chơi có thể sử dụng ứng dụng ngay cả khi không có kết nối mạng.

## 7. Công nghệ sử dụng

  Tôi sử dụng ngôn ngữ **Kotlin** để phát triển ứng dụng Android. Phần giao diện được xây dựng bằng **Jetpack Compose** kết hợp với **Material 3**, giúp giao diện có tính hiện đại, dễ tùy biến và phù hợp với phong cách thiết kế của Android.

  Trong quá trình thực hiện, tôi sử dụng **Google AI Studio** để hỗ trợ sinh mã nguồn từ prompt, **Android Studio** để mở project, biên dịch và xuất file APK, đồng thời sử dụng **GitHub** để quản lý mã nguồn và tài liệu dự án. Ứng dụng được chạy thử trên điện thoại thật **Redmi Note 8**. Phiên bản Android tối thiểu dự kiến của ứng dụng là **minSdk 24**.

## 8. Quy trình thực hiện

  Trước hết, tôi phân tích yêu cầu của bài tập và lựa chọn đề tài phù hợp với khả năng thực hiện cũng như định hướng phát triển lâu dài. Sau khi xác định ý tưởng, tôi mô tả rõ luật chơi, chức năng, giao diện và yêu cầu kỹ thuật trong prompt gửi cho Google AI Studio.

  Tiếp theo, tôi sử dụng Google AI Studio để sinh mã nguồn ứng dụng bằng Kotlin và Jetpack Compose. Sau khi mã nguồn được tạo, tôi kiểm tra bản xem trước để đánh giá giao diện, cách bố trí lưới thẻ và logic cơ bản của trò chơi. Mã nguồn sau đó được đưa lên GitHub ở chế độ Public để phục vụ việc quản lý phiên bản và nộp bài.

  Sau khi hoàn thành phần mã nguồn ban đầu, tôi mở project bằng Android Studio, chờ quá trình Gradle Sync hoàn tất và kiểm tra các file quan trọng, đặc biệt là `MainActivity.kt`. Tôi tiến hành biên dịch ứng dụng, xuất file APK và cài đặt trên điện thoại thật Redmi Note 8 để kiểm tra trải nghiệm thực tế.

  Cuối cùng, tôi hoàn thiện file `README.md`, file `nhatky.md` và thư mục `images/` chứa ảnh minh chứng. Trước khi nộp bài, tôi kiểm tra lại repository để bảo đảm mã nguồn, tài liệu và hình ảnh hiển thị đầy đủ, đồng thời repository được để ở chế độ Public để giảng viên có thể truy cập.

## 9. Cấu trúc repository

Repository được tôi tổ chức theo cấu trúc sau:

```text
lat_the_tri_nho-k235480106057/
├── app/
│   └── src/
│       └── main/
│           └── java/
│               └── .../
│                   └── MainActivity.kt
├── images/
│   ├── 01-aistudio-prompt.png
│   ├── 02-aistudio-sinh-code.png
│   ├── 03-github-repo-code.png
│   ├── 04-github-readme.png
│   └── ...
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
├── README.md
└── nhatky.md
```

Thư mục `app/` chứa mã nguồn chính của ứng dụng Android. File `MainActivity.kt` chứa giao diện và logic xử lý chính của trò chơi. Thư mục `images/` lưu trữ các ảnh minh chứng quá trình thực hiện. File `README.md` giới thiệu môn học, đề tài, tác giả, chức năng, công nghệ và hướng dẫn sử dụng. File `nhatky.md` ghi lại quá trình thực hiện chi tiết kèm theo ảnh minh chứng.

## 10. Hướng dẫn cài đặt và chạy ứng dụng

  Để chạy ứng dụng, người dùng cần chuẩn bị máy tính đã cài Android Studio và một điện thoại Android thật hoặc máy ảo Android. Nếu sử dụng điện thoại thật, điện thoại cần được bật chế độ nhà phát triển và chức năng **Gỡ lỗi USB**. Cáp kết nối cần có khả năng truyền dữ liệu để Android Studio nhận diện được thiết bị.

  Người dùng tải mã nguồn từ repository về máy tính và giải nén nếu mã nguồn ở dạng file ZIP. Sau đó, mở Android Studio, chọn **Open** và chọn thư mục gốc của project, là thư mục chứa file `settings.gradle.kts`. Khi project được mở, người dùng cần chờ quá trình Gradle Sync hoàn tất để Android Studio tải và cấu hình các thư viện cần thiết.

  Sau khi Gradle Sync thành công, người dùng kết nối điện thoại với máy tính, chọn đúng thiết bị trong Android Studio và bấm nút **Run**. Android Studio sẽ biên dịch chương trình, cài đặt ứng dụng lên điện thoại và tự động mở ứng dụng sau khi cài đặt thành công.

  Để xuất file APK, người dùng chọn **Build**, sau đó chọn **Build App Bundle(s) / APK(s)** và **Build APK(s)**. Khi quá trình biên dịch hoàn tất, Android Studio sẽ hiển thị thông báo thành công. Người dùng có thể bấm **locate** để mở thư mục chứa file APK.

## 11. Kiểm thử ứng dụng

  Tôi kiểm thử ứng dụng dựa trên các chức năng chính của trò chơi. Nội dung kiểm thử bao gồm việc mở ứng dụng trên điện thoại thật, hiển thị lưới thẻ ở mức Dễ và mức Khó, thao tác lật thẻ, xử lý trường hợp hai thẻ giống nhau và trường hợp hai thẻ khác nhau.

  Bên cạnh đó, tôi kiểm tra bộ đếm số lượt, bộ đếm thời gian và số cặp thẻ đã tìm được để bảo đảm các thông tin này cập nhật đúng trong quá trình chơi. Hộp thoại thắng game, chức năng chơi lại và khả năng tạo ván mới cũng được kiểm tra nhằm bảo đảm người chơi có thể tiếp tục sử dụng ứng dụng một cách thuận tiện.

  Tôi cũng kiểm tra khả năng hoạt động offline của ứng dụng bằng cách chơi khi không sử dụng kết nối Internet. Ảnh minh chứng quá trình thực hiện và kiểm thử được lưu trong thư mục `images/` và được trình bày trong file `nhatky.md`.

## 12. Định hướng phát triển trong tương lai

  Trong tương lai, tôi định hướng tiếp tục hoàn thiện ứng dụng để sản phẩm không chỉ phục vụ bài tập môn học mà còn có thể ứng dụng vào thực tế. Một trong những hướng phát triển đầu tiên là bổ sung nhiều chủ đề thẻ khác nhau như động vật, trái cây, quốc kỳ, từ vựng tiếng Anh, kiến thức chuyên ngành và hình ảnh thương hiệu. Việc thay đổi chủ đề sẽ giúp trò chơi đa dạng hơn và phù hợp với nhiều nhóm người dùng.

  Tôi cũng dự kiến bổ sung thêm các cấp độ chơi, chức năng lưu thành tích tốt nhất, bảng xếp hạng, âm thanh, hiệu ứng lật thẻ và hiệu ứng khi thắng game. Nếu phát triển thành sản phẩm trực tuyến, ứng dụng có thể có thêm tài khoản người dùng, đồng bộ dữ liệu và bảng xếp hạng giữa nhiều người chơi.

  Đối với lĩnh vực giáo dục, ứng dụng có thể được phát triển thành công cụ hỗ trợ học sinh rèn luyện trí nhớ và học kiến thức thông qua trò chơi. Đối với doanh nghiệp, ứng dụng có thể được tùy biến theo bộ nhận diện thương hiệu, sử dụng hình ảnh sản phẩm hoặc nội dung đào tạo để tăng khả năng tương tác với khách hàng và nhân viên.

  Về mặt thương mại, tôi có thể nghiên cứu việc phát hành ứng dụng trên Google Play, xây dựng phiên bản miễn phí và phiên bản cao cấp, hoặc cung cấp dịch vụ tùy biến trò chơi theo yêu cầu của doanh nghiệp. Tuy nhiên, các nội dung này thuộc định hướng phát triển trong tương lai và chưa nằm trong phạm vi của phiên bản hiện tại.

## 13. Kết quả đạt được

  Thông qua đề tài này, tôi đã xây dựng được một ứng dụng trò chơi Android có giao diện trực quan, luật chơi rõ ràng và logic xử lý tương đối hoàn chỉnh. Ứng dụng có hai mức độ khó, khả năng xáo trộn thẻ ngẫu nhiên, đếm số lượt, đếm thời gian, hiển thị tiến trình chơi và thông báo kết quả khi người chơi thắng.

  Quá trình thực hiện giúp tôi hiểu rõ hơn về cách ứng dụng trí tuệ nhân tạo vào phát triển phần mềm, cách xây dựng prompt hiệu quả, cách kiểm tra mã nguồn do AI sinh ra và cách sử dụng Android Studio để biên dịch, cài đặt, kiểm thử ứng dụng. Đồng thời, tôi cũng rèn luyện được kỹ năng quản lý mã nguồn, viết tài liệu dự án và trình bày sản phẩm trên GitHub.

  Tôi xem phiên bản hiện tại là nền tảng ban đầu cho quá trình phát triển lâu dài. Nếu tiếp tục được hoàn thiện về chức năng, giao diện và nội dung, ứng dụng có thể trở thành một sản phẩm hữu ích cho người dùng cá nhân, hỗ trợ hoạt động giáo dục và đáp ứng nhu cầu tương tác, quảng bá hoặc đào tạo của doanh nghiệp.

## 14. Nhật ký thực hiện

  Nhật ký chi tiết quá trình thực hiện đề tài được tôi trình bày trong file [nhatky.md](nhatky.md). Nội dung nhật ký bao gồm quá trình xây dựng ý tưởng, viết prompt, sinh mã nguồn bằng Google AI Studio, đưa mã nguồn lên GitHub, biên dịch bằng Android Studio, chạy thử trên điện thoại thật và hoàn thiện repository trước khi nộp bài.

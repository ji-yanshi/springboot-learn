# 从中学到（目前而言）：

其实就是一层调用一层： controller -> service -> repository

src/main/java/com/example/demo/student/pojo/ResponseMessage.java <br>
1  作为一个通用的类型 就使用泛型 <br>

2  ResponseMessage中的get set方法不要忘记生成 <br> controller中RestController转换json的时候会自动调用get set
没有就会失败

3  spring-boot-starter-validation中的参数验证依赖注解 @NotBlank @Validated等
/* Options:
Date: 2026-12-22 12:47:57
Version: 10.20
Tip: To override a DTO option, remove "//" prefix before updating
BaseUrl: http://localhost:5001

//Package: 
//AddServiceStackTypes: True
//AddResponseStatus: False
//AddImplicitVersion: 
//AddDescriptionAsComments: True
//IncludeTypes: 
//ExcludeTypes: 
//InitializeCollections: False
//TreatTypesAsStrings: 
//DefaultImports: java.math.*,java.util.*,java.io.InputStream,net.servicestack.client.*,com.google.gson.annotations.*,com.google.gson.reflect.*
*/

import java.math.*
import java.util.*
import java.io.InputStream
import net.servicestack.client.*
import com.google.gson.annotations.*
import com.google.gson.reflect.*


@Route(Path="/internal/_typegen", Verbs="GET")
open class InternalsTypeGen
{
    open var typegen_0_SmtpEmailIntegrationRequest:SmtpEmailIntegrationRequest? = null
    open var typegen_1_AwsSesEmailIntegrationRequest:AwsSesEmailIntegrationRequest? = null
    open var typegen_2_SendGridEmailIntegrationRequest:SendGridEmailIntegrationRequest? = null
    open var typegen_3_MailGunEmailIntegrationRequest:MailGunEmailIntegrationRequest? = null
    open var typegen_3a_AzureCommunicationEmailIntegrationRequest:AzureCommunicationEmailIntegrationRequest? = null
    open var typegen_297_FakeEmailIntegrationRequest:FakeEmailIntegrationRequest? = null
    open var typegen_4_EmailToAllUsersDeliverySettingsRequest:EmailToAllUsersDeliverySettingsRequest? = null
    open var typegen_5_EmailToAccountUsersDeliverySettingsRequest:EmailToAccountUsersDeliverySettingsRequest? = null
    open var typegen_6_EmailToCollectionRecordsDeliverySettingsRequest:EmailToCollectionRecordsDeliverySettingsRequest? = null
    open var typegen_7_EmailToEmailsDeliverySettingsRequest:EmailToEmailsDeliverySettingsRequest? = null
    open var typegen_8_EmailToUsersDeliverySettingsRequest:EmailToUsersDeliverySettingsRequest? = null
    open var typegen_9_MembershipTriggerRequest:MembershipTriggerRequest? = null
    open var typegen_10_SchemaTriggerRequest:SchemaTriggerRequest? = null
    open var typegen_11_FilesTriggerRequest:FilesTriggerRequest? = null
    open var typegen_12_PaymentTriggerRequest:PaymentTriggerRequest? = null
    open var typegen_15_MongoDbConnectionStringDatabaseIntegrationRequest:MongoDbConnectionStringDatabaseIntegrationRequest? = null
    open var typegen_16_MongoDbAtlasFlexManagedDatabaseIntegrationRequest:MongoDbAtlasFlexManagedDatabaseIntegrationRequest? = null
    open var typegen_16_GoogleDriveFilesIntegrationRequest:GoogleDriveFilesIntegrationRequest? = null
    open var typegen_17_FtpFilesIntegrationRequest:FtpFilesIntegrationRequest? = null
    open var typegen_18_DropBoxFilesIntegrationRequest:DropBoxFilesIntegrationRequest? = null
    open var typegen_19_AppleICloudFilesIntegrationRequest:AppleICloudFilesIntegrationRequest? = null
    open var typegen_20_AwsS3FilesIntegrationRequest:AwsS3FilesIntegrationRequest? = null
    open var typegen_21_GoogleCloudFilesIntegrationRequest:GoogleCloudFilesIntegrationRequest? = null
    open var typegen_22_AzureBlobFilesIntegrationRequest:AzureBlobFilesIntegrationRequest? = null
    open var typegen_23_LocalFilesIntegrationRequest:LocalFilesIntegrationRequest? = null
    open var typegen_24_AmqpLoggingIntegrationRequest:AmqpLoggingIntegrationRequest? = null
    open var typegen_25_AwsKinesisLoggingIntegrationRequest:AwsKinesisLoggingIntegrationRequest? = null
    open var typegen_26_AwsS3LoggingIntegrationRequest:AwsS3LoggingIntegrationRequest? = null
    open var typegen_28_NewRelicLoggingIntegrationRequest:NewRelicLoggingIntegrationRequest? = null
    open var typegen_30_MongoDbLoggingIntegrationRequest:MongoDbLoggingIntegrationRequest? = null
    open var typegen_31_KafkaLoggingIntegrationRequest:KafkaLoggingIntegrationRequest? = null
    open var typegen_32_PrometheusLoggingIntegrationRequest:PrometheusLoggingIntegrationRequest? = null
    open var typegen_33_DataDogLoggingIntegrationRequest:DataDogLoggingIntegrationRequest? = null
    open var typegen_34_InternalKafkaLoggingIntegrationRequest:InternalKafkaLoggingIntegrationRequest? = null
    open var typegen_35_ElasticSearchLoggingIntegrationRequest:ElasticSearchLoggingIntegrationRequest? = null
    open var typegen_37_SplunkLoggingIntegrationRequest:SplunkLoggingIntegrationRequest? = null
    open var typegen_38_AzureOtelLoggingIntegrationRequest:AzureOtelLoggingIntegrationRequest? = null
    open var typegen_39_KibanaLoggingIntegrationRequest:KibanaLoggingIntegrationRequest? = null
    open var typegen_40_LocalFileLoggingIntegrationRequest:LocalFileLoggingIntegrationRequest? = null
    open var typegen_41_OktaMembershipIntegrationRequest:OktaMembershipIntegrationRequest? = null
    open var typegen_42_XMembershipIntegrationRequest:XMembershipIntegrationRequest? = null
    open var typegen_43_GoogleMembershipIntegrationRequest:GoogleMembershipIntegrationRequest? = null
    open var typegen_44_MicrosoftMembershipIntegrationRequest:MicrosoftMembershipIntegrationRequest? = null
    open var typegen_45_GitHubMembershipIntegrationRequest:GitHubMembershipIntegrationRequest? = null
    open var typegen_46_MetaMembershipIntegrationRequest:MetaMembershipIntegrationRequest? = null
    open var typegen_47_AppleMembershipIntegrationRequest:AppleMembershipIntegrationRequest? = null
    open var typegen_48_LemonSqueezyPaymentIntegrationRequest:LemonSqueezyPaymentIntegrationRequest? = null
    open var typegen_49_AdyenPaymentIntegrationRequest:AdyenPaymentIntegrationRequest? = null
    open var typegen_50_MolliePaymentIntegrationRequest:MolliePaymentIntegrationRequest? = null
    open var typegen_51_PaddlePaymentIntegrationRequest:PaddlePaymentIntegrationRequest? = null
    open var typegen_52_PayPalPaymentIntegrationRequest:PayPalPaymentIntegrationRequest? = null
    open var typegen_53_StripePaymentIntegrationRequest:StripePaymentIntegrationRequest? = null
    open var typegen_54_AppleInAppPaymentIntegrationRequest:AppleInAppPaymentIntegrationRequest? = null
    open var typegen_55_GoogleInAppPaymentIntegrationRequest:GoogleInAppPaymentIntegrationRequest? = null
    open var typegen_285_MontonioPaymentIntegrationRequest:MontonioPaymentIntegrationRequest? = null
    open var typegen_295_NeopayPaymentIntegrationRequest:NeopayPaymentIntegrationRequest? = null
    open var typegen_287_ShopifyPaymentIntegrationRequest:ShopifyPaymentIntegrationRequest? = null
    open var typegen_288_WooCommercePaymentIntegrationRequest:WooCommercePaymentIntegrationRequest? = null
    open var typegen_289_MagentoPaymentIntegrationRequest:MagentoPaymentIntegrationRequest? = null
    open var typegen_290_BraintreePaymentIntegrationRequest:BraintreePaymentIntegrationRequest? = null
    open var typegen_291_AuthorizeNetPaymentIntegrationRequest:AuthorizeNetPaymentIntegrationRequest? = null
    open var typegen_292_CheckOutComPaymentIntegrationRequest:CheckOutComPaymentIntegrationRequest? = null
    open var typegen_293_WorldpayPaymentIntegrationRequest:WorldpayPaymentIntegrationRequest? = null
    open var typegen_56_EdgeWebPushIntegrationRequest:EdgeWebPushIntegrationRequest? = null
    open var typegen_57_ChromePluginPushIntegrationRequest:ChromePluginPushIntegrationRequest? = null
    open var typegen_58_SafariPushIntegrationRequest:SafariPushIntegrationRequest? = null
    open var typegen_59_ChromeWebPushIntegrationRequest:ChromeWebPushIntegrationRequest? = null
    open var typegen_60_FirefoxWebPushIntegrationRequest:FirefoxWebPushIntegrationRequest? = null
    open var typegen_61_AndroidFirebasePushIntegrationRequest:AndroidFirebasePushIntegrationRequest? = null
    open var typegen_62_AppleApnsPushIntegrationRequest:AppleApnsPushIntegrationRequest? = null
    open var typegen_298_FakePushIntegrationRequest:FakePushIntegrationRequest? = null
    open var typegen_299_BirdSmsIntegrationRequest:BirdSmsIntegrationRequest? = null
    open var typegen_300_PlivoSmsIntegrationRequest:PlivoSmsIntegrationRequest? = null
    open var typegen_301_SinchSmsIntegrationRequest:SinchSmsIntegrationRequest? = null
    open var typegen_302_TelesignSmsIntegrationRequest:TelesignSmsIntegrationRequest? = null
    open var typegen_303_TelnyxSmsIntegrationRequest:TelnyxSmsIntegrationRequest? = null
    open var typegen_304_TwilioSmsIntegrationRequest:TwilioSmsIntegrationRequest? = null
    open var typegen_305_VonageSmsIntegrationRequest:VonageSmsIntegrationRequest? = null
    open var typegen_306_FakeSmsIntegrationRequest:FakeSmsIntegrationRequest? = null
    open var typegen_65_AwsLambdaCodeIntegrationRequest:AwsLambdaCodeIntegrationRequest? = null
    open var typegen_66_AzureFunctionsCodeIntegrationRequest:AzureFunctionsCodeIntegrationRequest? = null
    open var typegen_67_GoogleCloudFunctionsCodeIntegrationRequest:GoogleCloudFunctionsCodeIntegrationRequest? = null
    open var typegen_68_OllamaLlmIntegrationRequest:OllamaLlmIntegrationRequest? = null
    open var typegen_69_OpenRouterLlmIntegrationRequest:OpenRouterLlmIntegrationRequest? = null
    open var typegen_70_MistralLlmIntegrationRequest:MistralLlmIntegrationRequest? = null
    open var typegen_71_GrokLlmIntegrationRequest:GrokLlmIntegrationRequest? = null
    open var typegen_72_GroqLlmIntegrationRequest:GroqLlmIntegrationRequest? = null
    open var typegen_73_GoogleLlmIntegrationRequest:GoogleLlmIntegrationRequest? = null
    open var typegen_74_AnthropicLlmIntegrationRequest:AnthropicLlmIntegrationRequest? = null
    open var typegen_75_OpenAiLlmIntegrationRequest:OpenAiLlmIntegrationRequest? = null
    open var typegen_76_PlaywrightMcpIntegrationRequest:PlaywrightMcpIntegrationRequest? = null
    open var typegen_77_MongoDbMcpIntegrationRequest:MongoDbMcpIntegrationRequest? = null
    open var typegen_78_GitHubMcpIntegrationRequest:GitHubMcpIntegrationRequest? = null
    open var typegen_79_StripeMcpIntegrationRequest:StripeMcpIntegrationRequest? = null
    open var typegen_80_BraveSearchMcpIntegrationRequest:BraveSearchMcpIntegrationRequest? = null
    open var typegen_81_ObsidianMcpIntegrationRequest:ObsidianMcpIntegrationRequest? = null
    open var typegen_82_EmailTemplateDto:EmailTemplateDto? = null
    open var typegen_83_PushTemplateDto:PushTemplateDto? = null
    open var typegen_84_SmsTemplateDto:SmsTemplateDto? = null
    open var typegen_85_SystemEmailTemplateDto:SystemEmailTemplateDto? = null
    open var typegen_86_TriggerActionEmailDto:TriggerActionEmailDto? = null
    open var typegen_87_TriggerActionPushDto:TriggerActionPushDto? = null
    open var typegen_88_TriggerActionCodeDto:TriggerActionCodeDto? = null
    open var typegen_89_TriggerActionWebhookDto:TriggerActionWebhookDto? = null
    open var typegen_236_TriggerActionSmsDto:TriggerActionSmsDto? = null
    open var typegen_237_TriggerActionSseDto:TriggerActionSseDto? = null
    open var typegen_238_TriggerActionMarketplaceDto:TriggerActionMarketplaceDto? = null
    open var typegen_308_TriggerActionWorkflowDto:TriggerActionWorkflowDto? = null
    open var typegen_239_SseDeliverySettingsDto:SseDeliverySettingsDto? = null
    open var typegen_240_GetTriggers:GetTriggers? = null
    open var typegen_241_GetTriggersResponse:GetTriggersResponse? = null
    open var typegen_90_EmailToAllUsersDeliverySettingsDto:EmailToAllUsersDeliverySettingsDto? = null
    open var typegen_91_EmailToAccountUsersDeliverySettingsDto:EmailToAccountUsersDeliverySettingsDto? = null
    open var typegen_92_EmailToUsersDeliverySettingsDto:EmailToUsersDeliverySettingsDto? = null
    open var typegen_93_EmailToEmailAddressesDeliverySettingsDto:EmailToEmailAddressesDeliverySettingsDto? = null
    open var typegen_94_EmailToCollectionRecordsDeliverySettingsDto:EmailToCollectionRecordsDeliverySettingsDto? = null
    open var typegen_95_PushToAllUsersDeliverySettingsDto:PushToAllUsersDeliverySettingsDto? = null
    open var typegen_96_PushToUsersDeliverySettingsDto:PushToUsersDeliverySettingsDto? = null
    open var typegen_229_PushToAccountUsersDeliverySettingsDto:PushToAccountUsersDeliverySettingsDto? = null
    open var typegen_97_PushToCollectionRecordsDeliverySettingsDto:PushToCollectionRecordsDeliverySettingsDto? = null
    open var typegen_98_PushToDevicesDeliverySettingsDto:PushToDevicesDeliverySettingsDto? = null
    open var typegen_99_SmsToAllUsersDeliverySettingsDto:SmsToAllUsersDeliverySettingsDto? = null
    open var typegen_100_SmsToUsersDeliverySettingsDto:SmsToUsersDeliverySettingsDto? = null
    open var typegen_249_SmsToAccountUsersDeliverySettingsDto:SmsToAccountUsersDeliverySettingsDto? = null
    open var typegen_101_SmsToCollectionRecordsDeliverySettingsDto:SmsToCollectionRecordsDeliverySettingsDto? = null
    open var typegen_102_SmsToPhoneNumbersDeliverySettingsDto:SmsToPhoneNumbersDeliverySettingsDto? = null
    open var typegen_318_EmailToTriggerSubjectDeliverySettingsDto:EmailToTriggerSubjectDeliverySettingsDto? = null
    open var typegen_319_PushToTriggerSubjectDeliverySettingsDto:PushToTriggerSubjectDeliverySettingsDto? = null
    open var typegen_320_SmsToTriggerSubjectDeliverySettingsDto:SmsToTriggerSubjectDeliverySettingsDto? = null
    open var typegen_103_OpenAiLlmIntegrationDto:OpenAiLlmIntegrationDto? = null
    open var typegen_104_AnthropicLlmIntegrationDto:AnthropicLlmIntegrationDto? = null
    open var typegen_105_OllamaLlmIntegrationDto:OllamaLlmIntegrationDto? = null
    open var typegen_106_GroqLlmIntegrationDto:GroqLlmIntegrationDto? = null
    open var typegen_107_GoogleLlmIntegrationDto:GoogleLlmIntegrationDto? = null
    open var typegen_108_MistralLlmIntegrationDto:MistralLlmIntegrationDto? = null
    open var typegen_109_OpenRouterLlmIntegrationDto:OpenRouterLlmIntegrationDto? = null
    open var typegen_110_GrokLlmIntegrationDto:GrokLlmIntegrationDto? = null
    open var typegen_111_DockerMcpIntegrationDto:DockerMcpIntegrationDto? = null
    open var typegen_112_GoogleCalendarMcpIntegrationDto:GoogleCalendarMcpIntegrationDto? = null
    open var typegen_113_ObsidianMcpIntegrationDto:ObsidianMcpIntegrationDto? = null
    open var typegen_114_AwsLambdaKeylessCodeIntegrationDto:AwsLambdaKeylessCodeIntegrationDto? = null
    open var typegen_321_AwsLambdaCrossAccountRoleCodeIntegrationDto:AwsLambdaCrossAccountRoleCodeIntegrationDto? = null
    open var typegen_115_AwsLambdaIamCodeIntegrationDto:AwsLambdaIamCodeIntegrationDto? = null
    open var typegen_116_AzureFunctionsCodeIntegrationDto:AzureFunctionsCodeIntegrationDto? = null
    open var typegen_118_GoogleCloudFunctionsCodeIntegrationDto:GoogleCloudFunctionsCodeIntegrationDto? = null
    open var typegen_327_ComposioCodeIntegrationDto:ComposioCodeIntegrationDto? = null
    open var typegen_120_AdyenPaymentIntegrationDto:AdyenPaymentIntegrationDto? = null
    open var typegen_121_AppleInAppPaymentIntegrationDto:AppleInAppPaymentIntegrationDto? = null
    open var typegen_122_GoogleInAppPaymentIntegrationDto:GoogleInAppPaymentIntegrationDto? = null
    open var typegen_123_LemonSqueezyPaymentIntegrationDto:LemonSqueezyPaymentIntegrationDto? = null
    open var typegen_124_MolliePaymentIntegrationDto:MolliePaymentIntegrationDto? = null
    open var typegen_125_PaddlePaymentIntegrationDto:PaddlePaymentIntegrationDto? = null
    open var typegen_126_PayPalPaymentIntegrationDto:PayPalPaymentIntegrationDto? = null
    open var typegen_127_StripePaymentIntegrationDto:StripePaymentIntegrationDto? = null
    open var typegen_184_ShopifyPaymentIntegrationDto:ShopifyPaymentIntegrationDto? = null
    open var typegen_185_WooCommercePaymentIntegrationDto:WooCommercePaymentIntegrationDto? = null
    open var typegen_186_MagentoPaymentIntegrationDto:MagentoPaymentIntegrationDto? = null
    open var typegen_187_BraintreePaymentIntegrationDto:BraintreePaymentIntegrationDto? = null
    open var typegen_188_AuthorizeNetPaymentIntegrationDto:AuthorizeNetPaymentIntegrationDto? = null
    open var typegen_189_CheckOutComPaymentIntegrationDto:CheckOutComPaymentIntegrationDto? = null
    open var typegen_190_WorldpayPaymentIntegrationDto:WorldpayPaymentIntegrationDto? = null
    open var typegen_286_MontonioPaymentIntegrationDto:MontonioPaymentIntegrationDto? = null
    open var typegen_296_NeopayPaymentIntegrationDto:NeopayPaymentIntegrationDto? = null
    open var typegen_294_PaymentOrderEventDto:PaymentOrderEventDto? = null
    open var typegen_128_AppleSignInMembershipIntegrationDto:AppleSignInMembershipIntegrationDto? = null
    open var typegen_129_GitHubMembershipIntegrationDto:GitHubMembershipIntegrationDto? = null
    open var typegen_130_GoogleMembershipIntegrationDto:GoogleMembershipIntegrationDto? = null
    open var typegen_131_MetaMembershipIntegrationDto:MetaMembershipIntegrationDto? = null
    open var typegen_132_MicrosoftMembershipIntegrationDto:MicrosoftMembershipIntegrationDto? = null
    open var typegen_133_OktaMembershipIntegrationDto:OktaMembershipIntegrationDto? = null
    open var typegen_134_XMembershipIntegrationDto:XMembershipIntegrationDto? = null
    open var typegen_135_AmqpLoggingIntegrationDto:AmqpLoggingIntegrationDto? = null
    open var typegen_136_AwsKinesisLoggingIntegrationDto:AwsKinesisLoggingIntegrationDto? = null
    open var typegen_137_AwsS3CrossAccountRoleLoggingIntegrationDto:AwsS3CrossAccountRoleLoggingIntegrationDto? = null
    open var typegen_138_AwsS3IamLoggingIntegrationDto:AwsS3IamLoggingIntegrationDto? = null
    open var typegen_139_AzureOtelLoggingIntegrationDto:AzureOtelLoggingIntegrationDto? = null
    open var typegen_140_DataDogLoggingIntegrationDto:DataDogLoggingIntegrationDto? = null
    open var typegen_141_ElasticSearchLoggingIntegrationDto:ElasticSearchLoggingIntegrationDto? = null
    open var typegen_142_InternalKafkaLoggingIntegrationDto:InternalKafkaLoggingIntegrationDto? = null
    open var typegen_143_KafkaLoggingIntegrationDto:KafkaLoggingIntegrationDto? = null
    open var typegen_144_KibanaLoggingIntegrationDto:KibanaLoggingIntegrationDto? = null
    open var typegen_145_LocalFileLoggingIntegrationDto:LocalFileLoggingIntegrationDto? = null
    open var typegen_147_MongoDbLoggingIntegrationDto:MongoDbLoggingIntegrationDto? = null
    open var typegen_148_NewRelicLoggingIntegrationDto:NewRelicLoggingIntegrationDto? = null
    open var typegen_149_PrometheusLoggingIntegrationDto:PrometheusLoggingIntegrationDto? = null
    open var typegen_150_SplunkLoggingIntegrationDto:SplunkLoggingIntegrationDto? = null
    open var typegen_153_AppleICloudFilesIntegrationDto:AppleICloudFilesIntegrationDto? = null
    open var typegen_154_AwsS3KeylessFilesIntegrationDto:AwsS3KeylessFilesIntegrationDto? = null
    open var typegen_322_AwsS3CrossAccountRoleFilesIntegrationDto:AwsS3CrossAccountRoleFilesIntegrationDto? = null
    open var typegen_155_AwsS3IamFilesIntegrationDto:AwsS3IamFilesIntegrationDto? = null
    open var typegen_156_AzureBlobFilesIntegrationDto:AzureBlobFilesIntegrationDto? = null
    open var typegen_157_DropBoxFilesIntegrationDto:DropBoxFilesIntegrationDto? = null
    open var typegen_158_FtpFilesIntegrationDto:FtpFilesIntegrationDto? = null
    open var typegen_159_GoogleCloudFilesIntegrationDto:GoogleCloudFilesIntegrationDto? = null
    open var typegen_160_GoogleDriveFilesIntegrationDto:GoogleDriveFilesIntegrationDto? = null
    open var typegen_161_LocalFilesIntegrationDto:LocalFilesIntegrationDto? = null
    open var typegen_164_MongoDbConnectionStringIntegrationDto:MongoDbConnectionStringIntegrationDto? = null
    open var typegen_165_MongoDbAtlasFlexManagedIntegrationDto:MongoDbAtlasFlexManagedIntegrationDto? = null
    open var typegen_165_BirdSmsIntegrationDto:BirdSmsIntegrationDto? = null
    open var typegen_166_PlivoSmsIntegrationDto:PlivoSmsIntegrationDto? = null
    open var typegen_167_SinchSmsIntegrationDto:SinchSmsIntegrationDto? = null
    open var typegen_168_TelesignSmsIntegrationDto:TelesignSmsIntegrationDto? = null
    open var typegen_169_TelnyxSmsIntegrationDto:TelnyxSmsIntegrationDto? = null
    open var typegen_170_TwilioSmsIntegrationDto:TwilioSmsIntegrationDto? = null
    open var typegen_171_VonageSmsIntegrationDto:VonageSmsIntegrationDto? = null
    open var typegen_246_FakeSmsIntegrationDto:FakeSmsIntegrationDto? = null
    open var typegen_172_AndroidFirebasePushIntegrationDto:AndroidFirebasePushIntegrationDto? = null
    open var typegen_173_AppleApnsPushIntegrationDto:AppleApnsPushIntegrationDto? = null
    open var typegen_174_ChromePluginPushIntegrationDto:ChromePluginPushIntegrationDto? = null
    open var typegen_175_ChromeWebPushIntegrationDto:ChromeWebPushIntegrationDto? = null
    open var typegen_176_EdgeWebPushIntegrationDto:EdgeWebPushIntegrationDto? = null
    open var typegen_177_FirefoxWebPushIntegrationDto:FirefoxWebPushIntegrationDto? = null
    open var typegen_178_SafariPushIntegrationDto:SafariPushIntegrationDto? = null
    open var typegen_247_FakePushIntegrationDto:FakePushIntegrationDto? = null
    open var typegen_179_AwsKeylessEmailIntegrationDto:AwsKeylessEmailIntegrationDto? = null
    open var typegen_323_AwsCrossAccountRoleEmailIntegrationDto:AwsCrossAccountRoleEmailIntegrationDto? = null
    open var typegen_180_AwsIamEmailIntegrationDto:AwsIamEmailIntegrationDto? = null
    open var typegen_181_MailGunEmailIntegrationDto:MailGunEmailIntegrationDto? = null
    open var typegen_182_SendGridEmailIntegrationDto:SendGridEmailIntegrationDto? = null
    open var typegen_183_SmtpEmailIntegrationDto:SmtpEmailIntegrationDto? = null
    open var typegen_307_AzureCommunicationEmailIntegrationDto:AzureCommunicationEmailIntegrationDto? = null
    open var typegen_248_FakeEmailIntegrationDto:FakeEmailIntegrationDto? = null
    open var typegen_192_WebhookIntegrationDto:WebhookIntegrationDto? = null
    open var typegen_193_WebhookDestinationDto:WebhookDestinationDto? = null
    open var typegen_194_SchedulerTaskDto:SchedulerTaskDto? = null
    open var typegen_249_EmailCampaignSchedulerTaskRequest:EmailCampaignSchedulerTaskRequest? = null
    open var typegen_250_SmsCampaignSchedulerTaskRequest:SmsCampaignSchedulerTaskRequest? = null
    open var typegen_251_PushCampaignSchedulerTaskRequest:PushCampaignSchedulerTaskRequest? = null
    open var typegen_195_MongoDbAggregateDto:MongoDbAggregateDto? = null
    open var typegen_196_MarketplaceIntegrationDto:MarketplaceIntegrationDto? = null
    open var typegen_197_MarketplaceFunctionDto:MarketplaceFunctionDto? = null
    open var typegen_198_MarketplaceListingDto:MarketplaceListingDto? = null
    open var typegen_199_MarketplaceFunctionDefinitionDto:MarketplaceFunctionDefinitionDto? = null
    open var typegen_200_MarketplaceFunctionParameterDto:MarketplaceFunctionParameterDto? = null
    open var typegen_201_EnableCode:EnableCode? = null
    open var typegen_202_DisableCode:DisableCode? = null
    open var typegen_203_GetCodeIntegrations:GetCodeIntegrations? = null
    open var typegen_204_GetCodeIntegration:GetCodeIntegration? = null
    open var typegen_205_SaveCodeIntegration:SaveCodeIntegration? = null
    open var typegen_206_TestCodeIntegration:TestCodeIntegration? = null
    open var typegen_207_ConfirmCodeIntegrationHumanDeliveryRequest:ConfirmCodeIntegrationHumanDeliveryRequest? = null
    open var typegen_209_DeleteCodeIntegrationRequest:DeleteCodeIntegrationRequest? = null
    open var typegen_210_EnableCodeIntegrationRequest:EnableCodeIntegrationRequest? = null
    open var typegen_211_DisableCodeIntegrationRequest:DisableCodeIntegrationRequest? = null
    open var typegen_212_GetMarketplaceListings:GetMarketplaceListings? = null
    open var typegen_213_GetMarketplaceListingFunctionTokens:GetMarketplaceListingFunctionTokens? = null
    open var typegen_214_GetMarketplaceIntegrations:GetMarketplaceIntegrations? = null
    open var typegen_215_GetMarketplaceIntegration:GetMarketplaceIntegration? = null
    open var typegen_216_SaveMarketplaceIntegration:SaveMarketplaceIntegration? = null
    open var typegen_217_DeleteMarketplaceIntegration:DeleteMarketplaceIntegration? = null
    open var typegen_218_EnableMarketplaceIntegration:EnableMarketplaceIntegration? = null
    open var typegen_219_DisableMarketplaceIntegration:DisableMarketplaceIntegration? = null
    open var typegen_221_GetMarketplaceFunctions:GetMarketplaceFunctions? = null
    open var typegen_222_GetMarketplaceFunction:GetMarketplaceFunction? = null
    open var typegen_223_SaveMarketplaceFunction:SaveMarketplaceFunction? = null
    open var typegen_224_DeleteMarketplaceFunction:DeleteMarketplaceFunction? = null
    open var typegen_225_EnableMarketplaceFunction:EnableMarketplaceFunction? = null
    open var typegen_226_DisableMarketplaceFunction:DisableMarketplaceFunction? = null
    open var typegen_227_GetMarketplaceFunctionTokens:GetMarketplaceFunctionTokens? = null
    open var typegen_228_InvokeMarketplaceFunction:InvokeMarketplaceFunction? = null
    open var typegen_232_GetMarketplaceListing:GetMarketplaceListing? = null
    open var typegen_233_TestMarketplaceIntegration:TestMarketplaceIntegration? = null
    open var typegen_234_TestMarketplaceIntegrationResponse:TestMarketplaceIntegrationResponse? = null
    open var typegen_235_GetMarketplaceListingResponse:GetMarketplaceListingResponse? = null
    open var typegen_230_AdminPortalStructureDto:AdminPortalStructureDto? = null
    open var typegen_231_AdminPortalModuleDto:AdminPortalModuleDto? = null
    open var typegen_236_UserMessageEntryWireDto:UserMessageEntryWireDto? = null
    open var typegen_237_AssistantTextEntryWireDto:AssistantTextEntryWireDto? = null
    open var typegen_238_AssistantQuestionEntryWireDto:AssistantQuestionEntryWireDto? = null
    open var typegen_239_UserAnswerEntryWireDto:UserAnswerEntryWireDto? = null
    open var typegen_240_PlanEntryWireDto:PlanEntryWireDto? = null
    open var typegen_241_UserDecisionEntryWireDto:UserDecisionEntryWireDto? = null
    open var typegen_242_RunStepEntryWireDto:RunStepEntryWireDto? = null
    open var typegen_243_ActionPendingEntryWireDto:ActionPendingEntryWireDto? = null
    open var typegen_244_NoticeEntryWireDto:NoticeEntryWireDto? = null
    open var typegen_245_ConversationSnapshotEntryWireDto:ConversationSnapshotEntryWireDto? = null
    open var typegen_269_FunctionRefDto:FunctionRefDto? = null
    open var typegen_270_CodeFunctionEventDto:CodeFunctionEventDto? = null
    open var typegen_271_CodeFunctionContextDto:CodeFunctionContextDto? = null
    open var typegen_272_CodeFunctionCallerDto:CodeFunctionCallerDto? = null
    open var typegen_273_CodeFunctionRunAsDto:CodeFunctionRunAsDto? = null
    open var typegen_274_CodeFunctionDataDto:CodeFunctionDataDto? = null
    open var typegen_275_DatabaseRecordChangeDto:DatabaseRecordChangeDto? = null
    open var typegen_276_UserChangeDto:UserChangeDto? = null
    open var typegen_277_FileChangeDto:FileChangeDto? = null
    open var typegen_278_PaymentFactDto:PaymentFactDto? = null
    open var typegen_279_AiUsageEventDto:AiUsageEventDto? = null
    open var typegen_280_ScheduledTaskInfoDto:ScheduledTaskInfoDto? = null
    open var typegen_281_FakeCodeIntegrationDto:FakeCodeIntegrationDto? = null
    open var typegen_282_FakeCodeIntegrationRequest:FakeCodeIntegrationRequest? = null
    open var typegen_328_ComposioCodeIntegrationRequest:ComposioCodeIntegrationRequest? = null
    open var typegen_283_CodeFunctionSchedulerTaskRequest:CodeFunctionSchedulerTaskRequest? = null
    open var typegen_284_MarketplaceFunctionSchedulerTaskRequest:MarketplaceFunctionSchedulerTaskRequest? = null
    open var typegen_309_WorkflowSchedulerTaskRequest:WorkflowSchedulerTaskRequest? = null
    open var typegen_326_WebhookSchedulerTaskRequest:WebhookSchedulerTaskRequest? = null
    open var typegen_285_AwsCloudWatchLoggingIntegrationRequest:AwsCloudWatchLoggingIntegrationRequest? = null
    open var typegen_286_AwsCloudWatchLoggingIntegrationDto:AwsCloudWatchLoggingIntegrationDto? = null
    open var typegen_324_AzureMonitorLogsLoggingIntegrationRequest:AzureMonitorLogsLoggingIntegrationRequest? = null
    open var typegen_325_AzureMonitorLogsLoggingIntegrationDto:AzureMonitorLogsLoggingIntegrationDto? = null
    open var typegen_310_GetQuickConnectProviders:GetQuickConnectProviders? = null
    open var typegen_311_StartPaymentsIntegrationConnect:StartPaymentsIntegrationConnect? = null
    open var typegen_312_GetIntegrationConnectTargets:GetIntegrationConnectTargets? = null
    open var typegen_313_CompletePaymentsIntegrationConnect:CompletePaymentsIntegrationConnect? = null
    open var typegen_314_QuickConnectProviderDto:QuickConnectProviderDto? = null
    open var typegen_315_QuickConnectTargetDto:QuickConnectTargetDto? = null
    open var typegen_316_DisconnectPaymentsIntegrationConnect:DisconnectPaymentsIntegrationConnect? = null
    open var typegen_317_PaymentsIntegrationConnectionDto:PaymentsIntegrationConnectionDto? = null
}

open class SharedTypeGen
{
    open var typegen_StringFieldDto:StringFieldDto? = null
    open var typegen_DecimalFieldDto:DecimalFieldDto? = null
    open var typegen_CurrencyFieldDto:CurrencyFieldDto? = null
    open var typegen_BooleanFieldDto:BooleanFieldDto? = null
    open var typegen_DateFieldDto:DateFieldDto? = null
    open var typegen_IntegerFieldDto:IntegerFieldDto? = null
    open var typegen_GeolocationFieldDto:GeolocationFieldDto? = null
    open var typegen_TagsFieldDto:TagsFieldDto? = null
    open var typegen_FileFieldDto:FileFieldDto? = null
    open var typegen_TaxonomySelectionFieldDto:TaxonomySelectionFieldDto? = null
    open var typegen_CollectionSelectionFieldDto:CollectionSelectionFieldDto? = null
    open var typegen_UserSelectionFieldDto:UserSelectionFieldDto? = null
    open var typegen_RoleSelectionFieldDto:RoleSelectionFieldDto? = null
    open var typegen_EnumSelectionFieldDto:EnumSelectionFieldDto? = null
    open var typegen_ObjectFieldDto:ObjectFieldDto? = null
    open var typegen_ArrayFieldDto:ArrayFieldDto? = null
    open var typegen_JsonFieldDto:JsonFieldDto? = null
}

@Route(Path="/{version}/echo", Verbs="GET")
open class Echo : RequestBase(), IReturn<EchoResponse>
{
    companion object { private val responseType = EchoResponse::class.java }
    override fun getResponseType(): Any? = Echo.responseType
}

@Route(Path="/{version}/public/projects/{ProjectId}/brand/{Kind}", Verbs="GET")
open class GetPublicProjectBrandAsset : RequestBase(), IReturn<ByteArray>
{
    open var projectId:String? = null
    open var kind:String? = null
    open var v:String? = null
    companion object { private val responseType = ByteArray::class.java }
    override fun getResponseType(): Any? = GetPublicProjectBrandAsset.responseType
}

@Route(Path="/{version}/public/projects/{ProjectId}/config", Verbs="GET")
open class GetPublicProjectConfig : RequestBase(), IReturn<PublicProjectConfigDto>, IHasEnv
{
    open var projectId:String? = null
    override var env:String? = null
    companion object { private val responseType = PublicProjectConfigDto::class.java }
    override fun getResponseType(): Any? = GetPublicProjectConfig.responseType
}

@Route(Path="/{version}/public/projects/{ProjectId}/legal/{Kind}", Verbs="GET")
open class GetPublicProjectLegal : RequestBase(), IReturn<PublicLegalDocumentDto>
{
    open var projectId:String? = null
    open var kind:String? = null
    companion object { private val responseType = PublicLegalDocumentDto::class.java }
    override fun getResponseType(): Any? = GetPublicProjectLegal.responseType
}

/**
* Check a trigger action's execution identity
*/
@Route(Path="/{version}/triggers/execution-identity/check", Verbs="POST")
@Api(Description="Check a trigger action's execution identity")
@DataContract
open class CheckTriggerExecutionIdentityRequest : CodeMashRequestBase(), IReturn<CheckTriggerExecutionIdentityResponse>
{
    /**
    * Which kind of trigger: Schema, Membership, Files, Payments or Ai.
    */
    @DataMember
    @ApiMember(Description="Which kind of trigger: Schema, Membership, Files, Payments or Ai.", IsRequired=true)
    open var triggerType:TriggerType? = null

    /**
    * The service user id (usr_…) to run as. Empty or 'default' = the env's default identity.
    */
    @DataMember
    @ApiMember(Description="The service user id (usr_…) to run as. Empty or 'default' = the env's default identity.")
    open var executionIdentityId:String? = null

    /**
    * The trigger action, as on the trigger save.
    */
    @DataMember
    @ApiMember(Description="The trigger action, as on the trigger save.", IsRequired=true)
    open var action:TriggerActionDto? = null
    companion object { private val responseType = CheckTriggerExecutionIdentityResponse::class.java }
    override fun getResponseType(): Any? = CheckTriggerExecutionIdentityRequest.responseType
}

/**
* Get one trigger in the shape its save takes (read → change → save)
*/
@Route(Path="/{version}/triggers/{id}/definition", Verbs="GET")
@Api(Description="Get one trigger in the shape its save takes (read → change → save)")
@DataContract
open class GetTriggerDefinition : CodeMashRequestBase(), IReturn<GetTriggerDefinitionResponse>
{
    /**
    * The trigger id (trg_…).
    */
    @DataMember
    @ApiMember(Description="The trigger id (trg_…).", IsRequired=true)
    open var id:String? = null

    /**
    * Which module the trigger belongs to: Schema, Membership, Files, Payments or Ai.
    */
    @DataMember
    @ApiMember(Description="Which module the trigger belongs to: Schema, Membership, Files, Payments or Ai.", IsRequired=true)
    open var triggerType:TriggerType? = null

    /**
    * The collection (schema) id the trigger watches. Required for Schema triggers.
    */
    @DataMember
    @ApiMember(Description="The collection (schema) id the trigger watches. Required for Schema triggers.")
    open var schemaId:String? = null
    companion object { private val responseType = GetTriggerDefinitionResponse::class.java }
    override fun getResponseType(): Any? = GetTriggerDefinition.responseType
}

/**
* Get triggers that need attention
*/
@Route(Path="/{version}/triggers/attention", Verbs="GET")
@Api(Description="Get triggers that need attention")
@DataContract
open class GetTriggersNeedingAttention : CodeMashRequestBase(), IReturn<GetTriggersNeedingAttentionResponse>
{
    /**
    * Which triggers: Membership, Schema, Files, Payments or Ai.
    */
    @DataMember
    @ApiMember(Description="Which triggers: Membership, Schema, Files, Payments or Ai.", IsRequired=true)
    open var triggerType:TriggerType? = null
    companion object { private val responseType = GetTriggersNeedingAttentionResponse::class.java }
    override fun getResponseType(): Any? = GetTriggersNeedingAttention.responseType
}

/**
* Lists one trigger's runs, newest first
*/
@Route(Path="/{version}/triggers/runs", Verbs="GET")
@Api(Description="Lists one trigger's runs, newest first")
open class GetTriggerRuns : CodeMashListPaginationRequestBase(), IReturn<GetTriggerRunsResponse>
{
    /**
    * Which kind of trigger: Membership, Schema, Files, Payments or Ai.
    */
    @ApiMember(Description="Which kind of trigger: Membership, Schema, Files, Payments or Ai.", IsRequired=true)
    open var triggerType:TriggerType? = null

    /**
    * The trigger (trg_…).
    */
    @ApiMember(Description="The trigger (trg_…).", IsRequired=true)
    open var triggerId:String? = null

    /**
    * Only runs in this state: queued, running, succeeded, failed or skipped.
    */
    @ApiMember(Description="Only runs in this state: queued, running, succeeded, failed or skipped.")
    open var status:String? = null
    companion object { private val responseType = GetTriggerRunsResponse::class.java }
    override fun getResponseType(): Any? = GetTriggerRuns.responseType
}

/**
* Reads one trigger run
*/
@Route(Path="/{version}/triggers/runs/{Id}", Verbs="GET")
@Api(Description="Reads one trigger run")
open class GetTriggerRun : CodeMashRequestBase(), IReturn<GetTriggerRunResponse>
{
    /**
    * The run id (trr_…).
    */
    @ApiMember(Description="The run id (trr_…).", IsRequired=true)
    open var id:String? = null

    /**
    * Which kind of trigger: Membership, Schema, Files, Payments or Ai.
    */
    @ApiMember(Description="Which kind of trigger: Membership, Schema, Files, Payments or Ai.", IsRequired=true)
    open var triggerType:TriggerType? = null
    companion object { private val responseType = GetTriggerRunResponse::class.java }
    override fun getResponseType(): Any? = GetTriggerRun.responseType
}

/**
* Test a trigger's pre-action code against a sample record
*/
@Route(Path="/{version}/triggers/pre-execute-code/test", Verbs="POST")
@Api(Description="Test a trigger's pre-action code against a sample record")
@DataContract
open class TestTriggerPreExecuteCode : CodeMashRequestBase(), IReturn<TestTriggerPreExecuteCodeResponse>
{
    /**
    * The code to test, as saved in preExecuteCode: C# statements ending in 'return true;' or 'return false;', e.g. 'return New.status == "published";'.
    */
    @DataMember
    @ApiMember(Description="The code to test, as saved in preExecuteCode: C# statements ending in 'return true;' or 'return false;', e.g. 'return New.status == \"published\";'.", IsRequired=true)
    open var code:String? = null

    /**
    * Which kind of trigger the code is for: Schema, Membership, Files, Payments or Ai.
    */
    @DataMember
    @ApiMember(Description="Which kind of trigger the code is for: Schema, Membership, Files, Payments or Ai.", IsRequired=true)
    open var triggerType:TriggerType? = null

    /**
    * The sample record AFTER the change (the code's New), as a JSON object. Omit = empty (a delete).
    */
    @DataMember
    @ApiMember(Description="The sample record AFTER the change (the code's New), as a JSON object. Omit = empty (a delete).")
    open var newRecord:String? = null

    /**
    * The sample record BEFORE the change (the code's Old), as a JSON object. Omit = empty (an insert).
    */
    @DataMember
    @ApiMember(Description="The sample record BEFORE the change (the code's Old), as a JSON object. Omit = empty (an insert).")
    open var oldRecord:String? = null

    /**
    * What the code sees as Event.Kind: Inserted, Updated, Deleted or Other. Omit = Updated when both records are given, Inserted when only newRecord, Deleted when only oldRecord.
    */
    @DataMember
    @ApiMember(Description="What the code sees as Event.Kind: Inserted, Updated, Deleted or Other. Omit = Updated when both records are given, Inserted when only newRecord, Deleted when only oldRecord.")
    open var eventKind:String? = null

    /**
    * What the code sees as Event.Name, e.g. database.record.updated. Optional.
    */
    @DataMember
    @ApiMember(Description="What the code sees as Event.Name, e.g. database.record.updated. Optional.")
    open var eventName:String? = null
    companion object { private val responseType = TestTriggerPreExecuteCodeResponse::class.java }
    override fun getResponseType(): Any? = TestTriggerPreExecuteCode.responseType
}

@Route(Path="/{version}/account/flex-clusters", Verbs="GET")
@DataContract
open class GetFlexClusters : RequestBase(), IReturn<GetFlexClustersResponse>
{
    companion object { private val responseType = GetFlexClustersResponse::class.java }
    override fun getResponseType(): Any? = GetFlexClusters.responseType
}

@Route(Path="/{version}/account/flex-clusters/{flexClusterId}/upgrade", Verbs="POST")
@DataContract
open class UpgradeFlexCluster : RequestBase(), IReturn<EmptyResponse>
{
    @DataMember
    open var flexClusterId:String? = null

    @DataMember
    open var tierCode:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpgradeFlexCluster.responseType
}

@Route(Path="/{version}/account/profile", Verbs="GET")
open class GetAccountProfile : RequestBase(), IReturn<GetAccountProfileResponse>
{
    companion object { private val responseType = GetAccountProfileResponse::class.java }
    override fun getResponseType(): Any? = GetAccountProfile.responseType
}

@Route(Path="/{version}/account/profile", Verbs="PUT")
@DataContract
open class UpdateAccountProfile : RequestBase(), IReturn<EmptyResponse>
{
    /**
    * Account owner's display name.
    */
    @DataMember
    @ApiMember(Description="Account owner's display name.", IsRequired=true)
    open var displayName:String? = null

    /**
    * Email address used for billing communications.
    */
    @DataMember
    @ApiMember(Description="Email address used for billing communications.")
    open var billingEmail:String? = null

    /**
    * Email address used for operations communications.
    */
    @DataMember
    @ApiMember(Description="Email address used for operations communications.")
    open var operationsEmail:String? = null

    /**
    * Email address used for security-related communications.
    */
    @DataMember
    @ApiMember(Description="Email address used for security-related communications.")
    open var securityEmail:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateAccountProfile.responseType
}

@Route(Path="/{version}/account/verify/resend", Verbs="POST")
open class ResendAccountVerificationToken : RequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ResendAccountVerificationToken.responseType
}

/**
* Get Account Status.
*/
@Route(Path="/{version}/account/status", Verbs="GET")
@Api(Description="Get Account Status.")
open class GetAccountStatus : RequestBase(), IReturn<GetAccountStatusResponse>
{
    companion object { private val responseType = GetAccountStatusResponse::class.java }
    override fun getResponseType(): Any? = GetAccountStatus.responseType
}

@Route(Path="/{version}/account/stripe/discount/check", Verbs="POST")
@DataContract
open class CheckBundleDiscount : RequestBase(), IReturn<CheckBundleDiscountResponse>
{
    @DataMember
    open var code:String? = null

    @DataMember
    open var bundle:ManagedServiceBundle? = null

    @DataMember
    open var billingPeriod:SubscriptionBillingPeriod? = null
    companion object { private val responseType = CheckBundleDiscountResponse::class.java }
    override fun getResponseType(): Any? = CheckBundleDiscount.responseType
}

@Route(Path="/{version}/account/stripe/discount", Verbs="POST")
@DataContract
open class ApplyBundleDiscount : RequestBase(), IReturn<EmptyResponse>
{
    @DataMember
    open var code:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ApplyBundleDiscount.responseType
}

@Route(Path="/{version}/account/stripe/change-bundle", Verbs="POST")
@DataContract
open class ChangeManagedServiceBundle : RequestBase(), IReturn<EmptyResponse>
{
    @DataMember
    open var bundle:ManagedServiceBundle? = null

    @DataMember
    open var billingPeriod:SubscriptionBillingPeriod? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ChangeManagedServiceBundle.responseType
}

@Route(Path="/{version}/account/stripe/create-checkout-session", Verbs="POST")
@DataContract
open class CreateStripeCheckoutSession : RequestBase(), IReturn<CreateStripeCheckoutSessionResponse>
{
    @DataMember
    open var subscriptionType:SubscriptionType? = null

    @DataMember
    open var bundle:ManagedServiceBundle? = null

    @DataMember
    open var billingPeriod:SubscriptionBillingPeriod? = null

    @DataMember
    open var domain:String? = null

    @DataMember
    open var newProjectSessionId:UUID? = null

    @DataMember
    open var returnUrl:String? = null

    @DataMember
    open var discountCode:String? = null

    @DataMember
    open var region:String? = null

    @DataMember
    open var withoutTrial:Boolean? = null

    @DataMember
    open var trialInvite:String? = null

    @DataMember
    open var embedded:Boolean? = null
    companion object { private val responseType = CreateStripeCheckoutSessionResponse::class.java }
    override fun getResponseType(): Any? = CreateStripeCheckoutSession.responseType
}

@Route(Path="/{version}/account/stripe/end-trial", Verbs="POST")
@DataContract
open class EndManagedServiceTrial : RequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EndManagedServiceTrial.responseType
}

@Route(Path="/{version}/account/stripe/get-portal-url", Verbs="POST")
@DataContract
open class GetStripeBillingPortalUrl : RequestBase(), IReturn<GetStripeBillingPortalUrlResponse>
{
    /**
    * Which subscription (e.g. main account plan) to open the billing portal for.
    */
    @DataMember
    @ApiMember(Description="Which subscription (e.g. main account plan) to open the billing portal for.")
    open var subscriptionType:SubscriptionType? = null

    /**
    * URL to return to after the customer leaves the billing portal.
    */
    @DataMember
    @ApiMember(Description="URL to return to after the customer leaves the billing portal.")
    open var returnUrl:String? = null
    companion object { private val responseType = GetStripeBillingPortalUrlResponse::class.java }
    override fun getResponseType(): Any? = GetStripeBillingPortalUrl.responseType
}

@Route(Path="/{version}/account/stripe/bundles", Verbs="GET")
@DataContract
open class GetManagedServiceBundles : RequestBase(), IReturn<GetManagedServiceBundlesResponse>
{
    companion object { private val responseType = GetManagedServiceBundlesResponse::class.java }
    override fun getResponseType(): Any? = GetManagedServiceBundles.responseType
}

@Route(Path="/{version}/account/stripe/extra-regions", Verbs="POST")
@DataContract
open class SetExtraRegions : RequestBase(), IReturn<EmptyResponse>
{
    @DataMember
    open var extraRegions:Int? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SetExtraRegions.responseType
}

@Route(Path="/{version}/account/team/member", Verbs="POST")
open class CreateTeamMemberFromInvitation : RequestBase(), IReturn<CreateTeamMemberFromInvitationResponse>
{
    /**
    * Display name of the account holder
    */
    @ApiMember(DataType="string", Description="Display name of the account holder", IsRequired=true, Name="DisplayName", ParameterType="form")
    open var displayName:String? = null

    /**
    * Token from invitation email
    */
    @ApiMember(DataType="string", Description="Token from invitation email", IsRequired=true, Name="Token", ParameterType="form")
    open var token:String? = null

    /**
    * Set password for a new account
    */
    @ApiMember(DataType="string", Description="Set password for a new account", Format="password", IsRequired=true, Name="Password", ParameterType="form")
    open var password:String? = null
    companion object { private val responseType = CreateTeamMemberFromInvitationResponse::class.java }
    override fun getResponseType(): Any? = CreateTeamMemberFromInvitation.responseType
}

@Route(Path="/{version}/account/trial-waitlist", Verbs="POST")
@DataContract
open class JoinTrialWaitlistRequest : RequestBase(), IReturn<TrialWaitlistResponse>
{
    @DataMember
    open var region:String? = null

    @DataMember
    open var consent:Boolean? = null

    @DataMember
    open var consentVersion:String? = null
    companion object { private val responseType = TrialWaitlistResponse::class.java }
    override fun getResponseType(): Any? = JoinTrialWaitlistRequest.responseType
}

@Route(Path="/{version}/account/trial-waitlist/intake", Verbs="POST")
@DataContract
open class TrialWaitlistIntakeRequest : RequestBase(), IReturn<TrialWaitlistResponse>
{
    @DataMember
    open var email:String? = null

    @DataMember
    open var region:String? = null

    @DataMember
    open var consent:Boolean? = null

    @DataMember
    open var consentVersion:String? = null
    companion object { private val responseType = TrialWaitlistResponse::class.java }
    override fun getResponseType(): Any? = TrialWaitlistIntakeRequest.responseType
}

@Route(Path="/{version}/account/trial-availability", Verbs="GET")
@DataContract
open class GetTrialAvailabilityRequest : RequestBase(), IReturn<TrialAvailabilityResponse>
{
    @DataMember
    open var region:String? = null
    companion object { private val responseType = TrialAvailabilityResponse::class.java }
    override fun getResponseType(): Any? = GetTrialAvailabilityRequest.responseType
}

/**
* Get Account Usage Billing.
*/
@Route(Path="/{version}/account/usage-billing", Verbs="GET")
@Api(Description="Get Account Usage Billing.")
open class GetAccountUsageBilling : RequestBase(), IReturn<GetAccountUsageBillingResponse>
{
    companion object { private val responseType = GetAccountUsageBillingResponse::class.java }
    override fun getResponseType(): Any? = GetAccountUsageBilling.responseType
}

/**
* Get the account's current month costs: plan, extra usage, database clusters with their databases, add-ons, other regions.
*/
@Route(Path="/{version}/account/costs/current-month", Verbs="GET")
@Api(Description="Get the account's current month costs: plan, extra usage, database clusters with their databases, add-ons, other regions.")
open class GetAccountCurrentMonthCosts : RequestBase(), IReturn<GetAccountCurrentMonthCostsResponse>
{
    companion object { private val responseType = GetAccountCurrentMonthCostsResponse::class.java }
    override fun getResponseType(): Any? = GetAccountCurrentMonthCosts.responseType
}

@Route(Path="/{version}/account/verify", Verbs="POST")
open class VerifyAccount : RequestBase(), IReturn<EmptyResponse>, IHasAccountId
{
    open var token:String? = null
    override var accountId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = VerifyAccount.responseType
}

@Route(Path="/{version}/account/projects/{projectId}/notifications/settings/group", Verbs="DELETE")
open class DeleteNotificationsGroup : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Tag identifying the notification group to remove.
    */
    @ApiMember(Description="Tag identifying the notification group to remove.", IsRequired=true)
    open var groupTag:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteNotificationsGroup.responseType
}

@Route(Path="/{version}/account/projects/{projectId}/notifications/settings/tag", Verbs="DELETE")
open class DeleteNotificationsTag : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Tag identifying the notification tag to delete.
    */
    @ApiMember(Description="Tag identifying the notification tag to delete.", IsRequired=true)
    open var tag:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteNotificationsTag.responseType
}

@Route(Path="/{version}/account/projects/{projectId}/notifications/settings/group/tag", Verbs="DELETE")
open class RemoveTagFromNotificationsGroup : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Tag identifying the notification group.
    */
    @ApiMember(Description="Tag identifying the notification group.", IsRequired=true)
    open var groupTag:String? = null

    /**
    * Tag identifying the notification tag to remove from the group.
    */
    @ApiMember(Description="Tag identifying the notification tag to remove from the group.", IsRequired=true)
    open var tag:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = RemoveTagFromNotificationsGroup.responseType
}

@Route(Path="/{version}/account/projects/{projectId}/notifications/settings/group", Verbs="POST")
open class SaveNotificationsGroup : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The group's tag and translations to save. The tag identifies the group; translations provide its display name per locale.
    */
    @ApiMember(Description="The group's tag and translations to save. The tag identifies the group; translations provide its display name per locale.", IsRequired=true)
    open var groupDefinition:GroupDefinitionDto? = null

    /**
    * Communication channel (e.g. Email, Push) this group belongs to.
    */
    @ApiMember(Description="Communication channel (e.g. Email, Push) this group belongs to.")
    open var channel:CommunicationChannel? = null

    /**
    * If moving the group to a different channel, the channel it currently belongs to.
    */
    @ApiMember(Description="If moving the group to a different channel, the channel it currently belongs to.")
    open var originChannel:CommunicationChannel? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SaveNotificationsGroup.responseType
}

@Route(Path="/{version}/account/projects/{projectId}/notifications/settings/tag", Verbs="POST")
open class SaveNotificationsTag : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The tag's identifier, translations, and default per-delivery-channel enabled/disabled settings.
    */
    @ApiMember(Description="The tag's identifier, translations, and default per-delivery-channel enabled/disabled settings.", IsRequired=true)
    open var tagDefinition:TagDefinitionDto? = null

    /**
    * Communication channel (e.g. Email, Push) this tag belongs to.
    */
    @ApiMember(Description="Communication channel (e.g. Email, Push) this tag belongs to.")
    open var channel:CommunicationChannel? = null

    /**
    * Tag of the group this notification tag should be placed under, if any.
    */
    @ApiMember(Description="Tag of the group this notification tag should be placed under, if any.")
    open var groupTag:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SaveNotificationsTag.responseType
}

/**
* Create a new backend project.
*/
@Route(Path="/{version}/account/projects", Verbs="POST")
@Api(Description="Create a new backend project.")
@DataContract
open class CreateProjectRequest : RequestBase(), IReturn<IdResponse>
{
    @DataMember
    open var integration:DatabaseIntegrationRequest? = null

    /**
    * Project name, unique per account.
    */
    @DataMember
    @ApiMember(Description="Project name, unique per account.")
    open var projectName:String? = null

    /**
    * Region code for the primary region, e.g. 'nb-eu-germany'. Use a code from get_account_regions.
    */
    @DataMember
    @ApiMember(Description="Region code for the primary region, e.g. 'nb-eu-germany'. Use a code from get_account_regions.")
    open var primaryRegion:String? = null

    @DataMember
    open var additionalRegions:ArrayList<String>? = null

    @DataMember
    open var description:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateProjectRequest.responseType
}

/**
* Deletes project
*/
@Route(Path="/{version}/account/projects/{projectId}", Verbs="DELETE")
@Api(Description="Deletes project")
open class DeleteProject : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteProject.responseType
}

@Route(Path="/{version}/account/projects/environments", Verbs="POST")
@DataContract
open class CreateProjectEnvironmentRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Name for the new environment (e.g. 'TEST', 'STAGING'). A-Z/0-9/space, up to 15 chars, cannot be PROD.
    */
    @DataMember
    @ApiMember(Description="Name for the new environment (e.g. 'TEST', 'STAGING'). A-Z/0-9/space, up to 15 chars, cannot be PROD.", IsRequired=true)
    open var environmentName:String? = null

    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:DatabaseIntegrationRequest? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = CreateProjectEnvironmentRequest.responseType
}

@Route(Path="/{version}/account/projects/environments/{environmentName}", Verbs="DELETE")
@DataContract
open class DeleteProjectEnvironmentRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Name of the environment to delete (from get_project_environments), e.g. 'TEST'. PROD is rejected.
    */
    @DataMember
    @ApiMember(Description="Name of the environment to delete (from get_project_environments), e.g. 'TEST'. PROD is rejected.", IsRequired=true)
    open var environmentName:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteProjectEnvironmentRequest.responseType
}

@Route(Path="/{version}/account/projects/environments/{environmentName}/rank", Verbs="PATCH")
@DataContract
open class SetEnvironmentRankRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Name of the environment to re-rank (from get_project_environments).
    */
    @DataMember
    @ApiMember(Description="Name of the environment to re-rank (from get_project_environments).", IsRequired=true)
    open var environmentName:String? = null

    /**
    * New promotion-ladder rank. Out-of-range values are clamped and ranks re-normalized.
    */
    @DataMember
    @ApiMember(Description="New promotion-ladder rank. Out-of-range values are clamped and ranks re-normalized.")
    open var rank:Int? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SetEnvironmentRankRequest.responseType
}

@Route(Path="/{version}/account/projects/environments/promote", Verbs="POST")
@DataContract
open class PromoteEnvironmentRequest : CodeMashRequestBase(), IReturn<PromoteEnvironmentResponse>
{
    /**
    * Environment to promote FROM (source of truth for this promotion).
    */
    @DataMember
    @ApiMember(Description="Environment to promote FROM (source of truth for this promotion).", IsRequired=true)
    open var sourceEnv:String? = null

    /**
    * Environment to promote INTO. Must be higher on the promotion ladder than SourceEnv.
    */
    @DataMember
    @ApiMember(Description="Environment to promote INTO. Must be higher on the promotion ladder than SourceEnv.", IsRequired=true)
    open var targetEnv:String? = null

    /**
    * When true, only returns the promotion plan (including deletions) without applying it or copying secrets. Use this to preview before a real run.
    */
    @DataMember
    @ApiMember(Description="When true, only returns the promotion plan (including deletions) without applying it or copying secrets. Use this to preview before a real run.")
    open var dryRun:Boolean? = null

    /**
    * Must be true for a real run that deletes a collection holding records in the target (the preview lists each with recordCount). Without it the run refuses and changes nothing.
    */
    @DataMember
    @ApiMember(Description="Must be true for a real run that deletes a collection holding records in the target (the preview lists each with recordCount). Without it the run refuses and changes nothing.")
    open var confirmRecordLoss:Boolean? = null

    /**
    * Per source integration id: action 'seed' (copy it with its secret into the target), 'skip' (leave it out) or 'map' (mapToId: a target integration of the same module the promoted content should use). Missing ids use the default: Fake providers 'seed' (unless the target already has its own Fake of that module), everything else 'skip'.
    */
    @DataMember
    @ApiMember(Description="Per source integration id: action 'seed' (copy it with its secret into the target), 'skip' (leave it out) or 'map' (mapToId: a target integration of the same module the promoted content should use). Missing ids use the default: Fake providers 'seed' (unless the target already has its own Fake of that module), everything else 'skip'.")
    open var integrationChoices:ArrayList<PromotionIntegrationChoiceDto>? = null
    companion object { private val responseType = PromoteEnvironmentResponse::class.java }
    override fun getResponseType(): Any? = PromoteEnvironmentRequest.responseType
}

@Route(Path="/{version}/account/projects/environments/promote/rollback", Verbs="POST")
@DataContract
open class RollbackPromotionRequest : CodeMashRequestBase(), IReturn<PromoteEnvironmentResponse>
{
    /**
    * Environment whose content should be rolled back.
    */
    @DataMember
    @ApiMember(Description="Environment whose content should be rolled back.", IsRequired=true)
    open var targetEnv:String? = null

    /**
    * The fromVersion anchor returned by the promote_environment call being rolled back.
    */
    @DataMember
    @ApiMember(Description="The fromVersion anchor returned by the promote_environment call being rolled back.", IsRequired=true)
    open var fromVersion:Long? = null

    /**
    * When true, only returns the rollback plan without applying it.
    */
    @DataMember
    @ApiMember(Description="When true, only returns the rollback plan without applying it.")
    open var dryRun:Boolean? = null

    /**
    * Must be true when the rollback deletes a collection holding records in the target.
    */
    @DataMember
    @ApiMember(Description="Must be true when the rollback deletes a collection holding records in the target.")
    open var confirmRecordLoss:Boolean? = null
    companion object { private val responseType = PromoteEnvironmentResponse::class.java }
    override fun getResponseType(): Any? = RollbackPromotionRequest.responseType
}

@Route(Path="/{version}/account/projects/environments/built-ins/repair", Verbs="POST")
@DataContract
open class RepairEnvironmentBuiltInsRequest : CodeMashRequestBase(), IReturn<RepairEnvironmentBuiltInsResponse>
{
    /**
    * The environment to repair. Empty = every environment except PROD.
    */
    @DataMember
    @ApiMember(Description="The environment to repair. Empty = every environment except PROD.")
    open var environmentName:String? = null

    /**
    * When true, only returns what would be done.
    */
    @DataMember
    @ApiMember(Description="When true, only returns what would be done.")
    open var dryRun:Boolean? = null
    companion object { private val responseType = RepairEnvironmentBuiltInsResponse::class.java }
    override fun getResponseType(): Any? = RepairEnvironmentBuiltInsRequest.responseType
}

@Route(Path="/{version}/account/projects/environments", Verbs="GET")
@DataContract
open class GetProjectEnvironments : CodeMashRequestBase(), IReturn<GetProjectEnvironmentsResponse>
{
    companion object { private val responseType = GetProjectEnvironmentsResponse::class.java }
    override fun getResponseType(): Any? = GetProjectEnvironments.responseType
}

@Route(Path="/{version}/account/projects/environments/{environmentName}/admin-url", Verbs="PATCH")
@DataContract
open class UpdateEnvironmentAdminUrl : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Name of the environment (from get_project_environments), e.g. 'TEST' or 'PROD'.
    */
    @DataMember
    @ApiMember(Description="Name of the environment (from get_project_environments), e.g. 'TEST' or 'PROD'.", IsRequired=true)
    open var environmentName:String? = null

    /**
    * The environment's admin portal address, e.g. https://test-admin.example.com. https, host and optional path, no query. Empty clears it (the project admin URL is used).
    */
    @DataMember
    @ApiMember(Description="The environment's admin portal address, e.g. https://test-admin.example.com. https, host and optional path, no query. Empty clears it (the project admin URL is used).")
    open var url:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateEnvironmentAdminUrl.responseType
}

@Route(Path="/{version}/account/projects/environments/{environmentName}/admin-url", Verbs="GET")
@DataContract
open class GetEnvironmentAdminUrl : CodeMashRequestBase(), IReturn<GetEnvironmentAdminUrlResponse>
{
    /**
    * Name of the environment (from get_project_environments), e.g. 'TEST'.
    */
    @DataMember
    @ApiMember(Description="Name of the environment (from get_project_environments), e.g. 'TEST'.", IsRequired=true)
    open var environmentName:String? = null
    companion object { private val responseType = GetEnvironmentAdminUrlResponse::class.java }
    override fun getResponseType(): Any? = GetEnvironmentAdminUrl.responseType
}

/**
* Gets project info.
*/
@Route(Path="/{version}/account/projects/{projectId}", Verbs="GET")
@Api(Description="Gets project info.")
open class GetProject : CodeMashRequestBase(), IReturn<GetProjectResponse>
{
    companion object { private val responseType = GetProjectResponse::class.java }
    override fun getResponseType(): Any? = GetProject.responseType
}

/**
* Retrieve projects list.
*/
@Route(Path="/{version}/account/projects", Verbs="GET")
@Api(Description="Retrieve projects list.")
open class GetProjects : RequestBase(), IReturn<GetProjectsResponse>
{
    companion object { private val responseType = GetProjectsResponse::class.java }
    override fun getResponseType(): Any? = GetProjects.responseType
}

/**
* Get available project regions.
*/
@Route(Path="/{version}/account/regions", Verbs="GET")
@Api(Description="Get available project regions.")
open class GetAccountRegions : RequestBase(), IReturn<GetAccountRegionsResponse>
{
    companion object { private val responseType = GetAccountRegionsResponse::class.java }
    override fun getResponseType(): Any? = GetAccountRegions.responseType
}

/**
* Gets the project health: problems with fix links, and home screen stats.
*/
@Route(Path="/{version}/account/projects/{projectId}/health", Verbs="GET")
@Api(Description="Gets the project health: problems with fix links, and home screen stats.")
@DataContract
open class GetProjectHealth : CodeMashRequestBase(), IReturn<GetProjectHealthResponse>
{
    /**
    * Compute the health now instead of reading the last result (at most every 6 hours old).
    */
    @DataMember
    @ApiMember(Description="Compute the health now instead of reading the last result (at most every 6 hours old).")
    open var refresh:Boolean? = null

    /**
    * Days the user and e-mail numbers cover: 7, 30 (default) or 90. The problem list is the same for every period.
    */
    @DataMember
    @ApiMember(Description="Days the user and e-mail numbers cover: 7, 30 (default) or 90. The problem list is the same for every period.")
    open var periodDays:Int? = null

    /**
    * Only problems of this severity: Warning or Error. Empty = both.
    */
    @DataMember
    @ApiMember(Description="Only problems of this severity: Warning or Error. Empty = both.")
    open var severity:ProjectHealthSeverity? = null

    /**
    * Only problems of this module (Email, Files, Payments, …). Empty = every module.
    */
    @DataMember
    @ApiMember(Description="Only problems of this module (Email, Files, Payments, …). Empty = every module.")
    open var module:ApplicationModule? = null

    /**
    * The page of problems to return, 0-based. Used with pageSize.
    */
    @DataMember
    @ApiMember(Description="The page of problems to return, 0-based. Used with pageSize.")
    open var pageNumber:Int? = null

    /**
    * Problems per page, 1 to 100. Empty = every matching problem. warningsTotal says how many match.
    */
    @DataMember
    @ApiMember(Description="Problems per page, 1 to 100. Empty = every matching problem. warningsTotal says how many match.")
    open var pageSize:Int? = null
    companion object { private val responseType = GetProjectHealthResponse::class.java }
    override fun getResponseType(): Any? = GetProjectHealth.responseType
}

/**
* Waits (bounded, server-side) for a project to finish provisioning and become active.
*/
@Route(Path="/{version}/account/projects/{projectId}/wait-active", Verbs="GET")
@Api(Description="Waits (bounded, server-side) for a project to finish provisioning and become active.")
open class WaitForProjectActiveRequest : CodeMashRequestBase(), IReturn<WaitForProjectActiveResponse>
{
    /**
    * Max seconds to wait before returning 'not active yet' (default 30, capped at 90).
    */
    @ApiMember(Description="Max seconds to wait before returning 'not active yet' (default 30, capped at 90).")
    open var timeoutSeconds:Int? = null
    companion object { private val responseType = WaitForProjectActiveResponse::class.java }
    override fun getResponseType(): Any? = WaitForProjectActiveRequest.responseType
}

/**
* Gets project tokens.
*/
@Route(Path="/{version}/account/projects/{projectId}/tokens", Verbs="GET")
@Api(Description="Gets project tokens.")
open class GetProjectTokens : CodeMashRequestBase(), IReturn<GetProjectTokensResponse>
{
    open var initiatorId:String? = null
    open var recipientId:String? = null
    open var targetUserId:String? = null
    open var membershipTriggerOldUserId:String? = null
    open var membershipTriggerNewUserId:String? = null
    /**
    * The simulated trigger's type: Schema (a database collection), Membership, Files or Payments.
    */
    @ApiMember(Description="The simulated trigger's type: Schema (a database collection), Membership, Files or Payments.")
    open var triggerType:TriggerType? = null

    /**
    * The simulated trigger's action, e.g. OnInserted, OnUpdated, OnDeleted, OnFileUploaded, OnOrderPaid.
    */
    @ApiMember(Description="The simulated trigger's action, e.g. OnInserted, OnUpdated, OnDeleted, OnFileUploaded, OnOrderPaid.")
    open var triggerWhen:String? = null

    /**
    * Schema trigger test data: the collection (schema name).
    */
    @ApiMember(Description="Schema trigger test data: the collection (schema name).")
    open var triggerCollection:String? = null

    /**
    * Schema trigger test data: the record the event is about.
    */
    @ApiMember(Description="Schema trigger test data: the record the event is about.")
    open var triggerRecordId:String? = null

    /**
    * Schema trigger test data, update only: a record to use as the one before the change.
    */
    @ApiMember(Description="Schema trigger test data, update only: a record to use as the one before the change.")
    open var triggerRecordBeforeId:String? = null

    /**
    * Schema trigger test data, bulk actions: the records' ids.
    */
    @ApiMember(Description="Schema trigger test data, bulk actions: the records' ids.")
    open var triggerRecordIds:ArrayList<String>? = null

    /**
    * Files trigger test data: the files integration (empty = the default one).
    */
    @ApiMember(Description="Files trigger test data: the files integration (empty = the default one).")
    open var triggerFilesIntegrationId:String? = null

    /**
    * Files trigger test data: the file's path.
    */
    @ApiMember(Description="Files trigger test data: the file's path.")
    open var triggerFilePath:String? = null

    /**
    * Payments trigger test data: the id of a received payment webhook.
    */
    @ApiMember(Description="Payments trigger test data: the id of a received payment webhook.")
    open var triggerPaymentsWebhookRunId:String? = null
    companion object { private val responseType = GetProjectTokensResponse::class.java }
    override fun getResponseType(): Any? = GetProjectTokens.responseType
}

/**
* Assigns the project's Admin Portal service user
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/admin-portal/service-user", Verbs="PUT")
@Api(Description="Assigns the project's Admin Portal service user")
open class AssignAdminPortalServiceUserRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the existing AuthType.Service user to assign as the project's Admin Portal service user.
    */
    @ApiMember(Description="Id of the existing AuthType.Service user to assign as the project's Admin Portal service user.", IsRequired=true)
    open var serviceUserId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = AssignAdminPortalServiceUserRequest.responseType
}

/**
* Reads the Admin Portal layout/structure (service user only)
*/
@Route(Path="/{version}/account/projects/{projectId}/admin-portal/structure", Verbs="GET")
@Api(Description="Reads the Admin Portal layout/structure (service user only)")
open class GetAdminPortalStructure : CodeMashRequestBase(), IReturn<AdminPortalStructureDto>
{
    companion object { private val responseType = AdminPortalStructureDto::class.java }
    override fun getResponseType(): Any? = GetAdminPortalStructure.responseType
}

/**
* Updates the project's admin-portal URL override
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/admin-url", Verbs="PATCH")
@Api(Description="Updates the project's admin-portal URL override")
open class UpdateProjectAdminUrl : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The address where you host the project's Admin Portal (for example https://admin.example.com). Its origin is added to the Allowed Origins. Null/empty: the project has no Admin Portal.
    */
    @ApiMember(Description="The address where you host the project's Admin Portal (for example https://admin.example.com). Its origin is added to the Allowed Origins. Null/empty: the project has no Admin Portal.")
    open var url:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectAdminUrl.responseType
}

/**
* Creates a Stripe Checkout session for one AI credit pack of the project and returns its URL
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/credits/checkout", Verbs="POST")
@Api(Description="Creates a Stripe Checkout session for one AI credit pack of the project and returns its URL")
open class CreateAiCreditPackCheckoutRequest : CodeMashRequestBase(), IReturn<CreateAiCreditPackCheckoutResponse>
{
    /**
    * The pack to buy: pack-10 (€10 = 1 000 credits), pack-50 (€50 = 5 000), pack-200 (€200 = 20 000). Net prices; 1 credit = €0.01.
    */
    @ApiMember(Description="The pack to buy: pack-10 (€10 = 1 000 credits), pack-50 (€50 = 5 000), pack-200 (€200 = 20 000). Net prices; 1 credit = €0.01.", IsRequired=true)
    open var pack:String? = null

    /**
    * Dashboard path the browser returns to after Stripe (aiCredits=paid or aiCredits=cancelled is added). Default: the dashboard root.
    */
    @ApiMember(Description="Dashboard path the browser returns to after Stripe (aiCredits=paid or aiCredits=cancelled is added). Default: the dashboard root.")
    open var returnUrl:String? = null
    companion object { private val responseType = CreateAiCreditPackCheckoutResponse::class.java }
    override fun getResponseType(): Any? = CreateAiCreditPackCheckoutRequest.responseType
}

/**
* Reads the project's end-user AI plans, the role → plan map and the default plan
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/plans", Verbs="GET")
@Api(Description="Reads the project's end-user AI plans, the role → plan map and the default plan")
open class GetProjectAiPlans : CodeMashRequestBase(), IReturn<GetProjectAiPlansResponse>
{
    companion object { private val responseType = GetProjectAiPlansResponse::class.java }
    override fun getResponseType(): Any? = GetProjectAiPlans.responseType
}

/**
* Saves the project's end-user AI plans (the whole list)
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/plans", Verbs="PUT")
@Api(Description="Saves the project's end-user AI plans (the whole list)")
open class UpdateProjectAiPlans : CodeMashRequestBase(), IReturn<UpdateProjectAiPlansResponse>
{
    /**
    * The complete list of plans (full replace).
    */
    @ApiMember(Description="The complete list of plans (full replace).")
    open var plans:ArrayList<AiPlanDto>? = null
    companion object { private val responseType = UpdateProjectAiPlansResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectAiPlans.responseType
}

/**
* Saves which end-user AI plan each project role gets, and the default plan
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/plans/assignments", Verbs="PUT")
@Api(Description="Saves which end-user AI plan each project role gets, and the default plan")
open class UpdateProjectAiPlanAssignments : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Role → plan rows, in order; the first row whose role the user has wins.
    */
    @ApiMember(Description="Role → plan rows, in order; the first row whose role the user has wins.")
    open var roles:ArrayList<AiPlanRoleAssignmentDto>? = null

    /**
    * Plan id (aip_…) of users with no mapped role. Empty = no default.
    */
    @ApiMember(Description="Plan id (aip_…) of users with no mapped role. Empty = no default.")
    open var defaultPlanId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectAiPlanAssignments.responseType
}

/**
* Reads the project's AI chat settings for end users: on/off, default LLM and assistants
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/settings", Verbs="GET")
@Api(Description="Reads the project's AI chat settings for end users: on/off, default LLM and assistants")
open class GetProjectAiSettings : CodeMashRequestBase(), IReturn<GetProjectAiSettingsResponse>
{
    companion object { private val responseType = GetProjectAiSettingsResponse::class.java }
    override fun getResponseType(): Any? = GetProjectAiSettings.responseType
}

/**
* Saves the project's AI chat settings: on/off and the default LLM
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/settings", Verbs="PUT")
@Api(Description="Saves the project's AI chat settings: on/off and the default LLM")
open class UpdateProjectAiSettings : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * True to show end-user AI chat in the Admin Portal, false to hide it.
    */
    @ApiMember(Description="True to show end-user AI chat in the Admin Portal, false to hide it.")
    open var enabled:Boolean? = null

    /**
    * Default LLM integration id (int_…) for assistants without their own. Empty clears it.
    */
    @ApiMember(Description="Default LLM integration id (int_…) for assistants without their own. Empty clears it.")
    open var defaultLlmIntegrationId:String? = null

    /**
    * Model of the default LLM. Empty = the integration's default model.
    */
    @ApiMember(Description="Model of the default LLM. Empty = the integration's default model.")
    open var defaultModel:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectAiSettings.responseType
}

/**
* Saves the project's AI knowledge switches: embed uploaded files
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/knowledge", Verbs="PUT")
@Api(Description="Saves the project's AI knowledge switches: embed uploaded files")
open class UpdateProjectAiKnowledge : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * True to put uploaded text files into the project's AI knowledge, false to stop.
    */
    @ApiMember(Description="True to put uploaded text files into the project's AI knowledge, false to stop.")
    open var embedFiles:Boolean? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectAiKnowledge.responseType
}

/**
* Adds an end-user AI assistant to the project
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/assistants", Verbs="POST")
@Api(Description="Adds an end-user AI assistant to the project")
open class CreateProjectAiAssistant : ProjectAiAssistantRequestBase(), IReturn<IdResponse>
{
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateProjectAiAssistant.responseType
}

/**
* Updates an end-user AI assistant of the project (full replace)
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/assistants/{assistantId}", Verbs="PUT")
@Api(Description="Updates an end-user AI assistant of the project (full replace)")
open class UpdateProjectAiAssistant : ProjectAiAssistantRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the assistant (ast_…).
    */
    @ApiMember(Description="Id of the assistant (ast_…).", IsRequired=true)
    open var assistantId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectAiAssistant.responseType
}

/**
* Removes an end-user AI assistant from the project
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/assistants/{assistantId}", Verbs="DELETE")
@Api(Description="Removes an end-user AI assistant from the project")
open class DeleteProjectAiAssistant : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the assistant (ast_…).
    */
    @ApiMember(Description="Id of the assistant (ast_…).", IsRequired=true)
    open var assistantId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteProjectAiAssistant.responseType
}

/**
* Reads the project's AI usage this month: totals, per assistant, top users, per model, and the credit wallet
*/
@Route(Path="/{version}/account/projects/{projectId}/ai/usage", Verbs="GET")
@Api(Description="Reads the project's AI usage this month: totals, per assistant, top users, per model, and the credit wallet")
open class GetProjectAiUsage : CodeMashRequestBase(), IReturn<GetProjectAiUsageResponse>
{
    /**
    * How many users to list, biggest first. 1–100, default 10.
    */
    @ApiMember(Description="How many users to list, biggest first. 1–100, default 10.")
    open var top:Int? = null
    companion object { private val responseType = GetProjectAiUsageResponse::class.java }
    override fun getResponseType(): Any? = GetProjectAiUsage.responseType
}

/**
* Updates project accent color
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/accent-color", Verbs="PATCH")
@Api(Description="Updates project accent color")
open class UpdateProjectAccentColor : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Hex color code, e.g. '#FF6D00'.
    */
    @ApiMember(Description="Hex color code, e.g. '#FF6D00'.", IsRequired=true)
    open var color:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectAccentColor.responseType
}

/**
* Updates project icon
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/icon", Verbs="PATCH")
@Api(Description="Updates project icon")
open class UpdateProjectIcon : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var fileResource:FileResourceRefDto? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectIcon.responseType
}

/**
* Updates project logo
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/logo", Verbs="PATCH")
@Api(Description="Updates project logo")
open class UpdateProjectLogo : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var fileResource:FileResourceRefDto? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectLogo.responseType
}

/**
* Updates project main color
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/main-color", Verbs="PATCH")
@Api(Description="Updates project main color")
open class UpdateProjectMainColor : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Hex color code, e.g. '#1A73E8'.
    */
    @ApiMember(Description="Hex color code, e.g. '#1A73E8'.", IsRequired=true)
    open var color:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectMainColor.responseType
}

/**
* Updates project CORS settings
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/origins", Verbs="PATCH")
@Api(Description="Updates project CORS settings")
open class UpdateProjectAllowedOrigins : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The complete new list of allowed origin URLs, e.g. ["https://app.example.com", "https://example.com"]. An entry with no scheme (e.g. "example.com") defaults to https. Whatever is not in this list stops being allowed.
    */
    @ApiMember(Description="The complete new list of allowed origin URLs, e.g. [\"https://app.example.com\", \"https://example.com\"]. An entry with no scheme (e.g. \"example.com\") defaults to https. Whatever is not in this list stops being allowed.")
    open var origins:ArrayList<String>? = null

    /**
    * Optional. true removes the origin of the project's admin URL (where you host the Admin Portal) on purpose. Without it, a list that drops that origin is rejected with CM-ERRORS-PROJECTS-037, because your portal could no longer call the project's API.
    */
    @ApiMember(Description="Optional. true removes the origin of the project's admin URL (where you host the Admin Portal) on purpose. Without it, a list that drops that origin is rejected with CM-ERRORS-PROJECTS-037, because your portal could no longer call the project's API.")
    open var removeAdminPortalOrigin:Boolean? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectAllowedOrigins.responseType
}

/**
* Update project default language
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/default-language", Verbs="PATCH")
@Api(Description="Update project default language")
open class UpdateProjectDefaultLanguage : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Language code, e.g. 'en' or 'de'.
    */
    @ApiMember(Description="Language code, e.g. 'en' or 'de'.", IsRequired=true)
    open var defaultLanguage:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectDefaultLanguage.responseType
}

/**
* Updates project description
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/description", Verbs="PATCH")
@Api(Description="Updates project description")
open class UpdateProjectDescription : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The new description text. Omit (null) to clear the description.
    */
    @ApiMember(Description="The new description text. Omit (null) to clear the description.")
    open var description:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectDescription.responseType
}

/**
* Disables project
*/
@Route(Path="/{version}/account/projects/{projectId}/disable", Verbs="PATCH")
@Api(Description="Disables project")
open class DisableProject : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableProject.responseType
}

/**
* Enables project
*/
@Route(Path="/{version}/account/projects/{projectId}/enable", Verbs="PATCH")
@Api(Description="Enables project")
open class EnableProject : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableProject.responseType
}

/**
* Updates project languages
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/languages", Verbs="PATCH")
@Api(Description="Updates project languages")
open class UpdateProjectLanguages : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The complete new list of language codes, e.g. ["en", "de", "lt"].
    */
    @ApiMember(Description="The complete new list of language codes, e.g. [\"en\", \"de\", \"lt\"].", IsRequired=true)
    open var languages:ArrayList<String> = ArrayList<String>()
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectLanguages.responseType
}

/**
* Checks which templates miss a (proposed) project language
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/languages/check", Verbs="POST")
@Api(Description="Checks which templates miss a (proposed) project language")
@DataContract
open class CheckProjectLanguages : CodeMashRequestBase(), IReturn<CheckProjectLanguagesResponse>
{
    /**
    * Proposed default language code. Omit to use the current one.
    */
    @DataMember
    @ApiMember(Description="Proposed default language code. Omit to use the current one.")
    open var defaultLanguage:String? = null

    /**
    * Proposed complete language list. Omit to use the current one.
    */
    @DataMember
    @ApiMember(Description="Proposed complete language list. Omit to use the current one.")
    open var languages:ArrayList<String>? = null
    companion object { private val responseType = CheckProjectLanguagesResponse::class.java }
    override fun getResponseType(): Any? = CheckProjectLanguages.responseType
}

/**
* Updates the project's public legal documents (Terms & Conditions, Privacy Policy)
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/legal", Verbs="PATCH")
@Api(Description="Updates the project's public legal documents (Terms & Conditions, Privacy Policy)")
open class UpdateProjectLegalDocuments : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Terms & Conditions document, Markdown. Null/empty clears it.
    */
    @ApiMember(Description="Terms & Conditions document, Markdown. Null/empty clears it.")
    open var termsMarkdown:String? = null

    /**
    * Privacy Policy document, Markdown. Null/empty clears it.
    */
    @ApiMember(Description="Privacy Policy document, Markdown. Null/empty clears it.")
    open var privacyMarkdown:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectLegalDocuments.responseType
}

/**
* Updates project marketing url
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/url", Verbs="PATCH")
@Api(Description="Updates project marketing url")
open class UpdateProjectUrl : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The marketing site URL, e.g. 'https://example.com'. Omit (null) to clear.
    */
    @ApiMember(Description="The marketing site URL, e.g. 'https://example.com'. Omit (null) to clear.")
    open var url:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectUrl.responseType
}

/**
* Updates project name
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/name", Verbs="PATCH")
@Api(Description="Updates project name")
open class UpdateProjectName : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The new project name, unique per account. The short name (slug) in Cloud addresses is made from it; the project id does not change.
    */
    @ApiMember(Description="The new project name, unique per account. The short name (slug) in Cloud addresses is made from it; the project id does not change.", IsRequired=true)
    open var name:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectName.responseType
}

/**
* Updates project regions
*/
@Route(Path="/{version}/account/projects/{projectId}/settings/regions", Verbs="PATCH")
@Api(Description="Updates project regions")
open class UpdateProjectRegions : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Primary region code, e.g. 'nb-eu-germany'. Immutable once set — omit to keep the current one; only set it on a project that has none.
    */
    @ApiMember(Description="Primary region code, e.g. 'nb-eu-germany'. Immutable once set — omit to keep the current one; only set it on a project that has none.")
    open var primaryRegion:String? = null

    /**
    * The complete new list of additional region codes (full replacement). A region that still hosts a provisioned database cluster cannot be removed.
    */
    @ApiMember(Description="The complete new list of additional region codes (full replacement). A region that still hosts a provisioned database cluster cannot be removed.")
    open var additionalRegions:ArrayList<String>? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateProjectRegions.responseType
}

/**
* This API endpoint allows users to create a new CodeMash account.
*/
@Route(Path="/{version}/account", Verbs="POST")
@Api(Description="This API endpoint allows users to create a new CodeMash account.")
open class CreateAccount : RequestBase(), IReturn<CreateAccountResponse>
{
    /**
    * Display name of the account holder
    */
    @ApiMember(DataType="string", Description="Display name of the account holder", IsRequired=true, Name="DisplayName", ParameterType="form")
    open var displayName:String? = null

    /**
    * Real email of account holder
    */
    @ApiMember(DataType="string", Description="Real email of account holder", IsRequired=true, Name="Email", ParameterType="form")
    open var email:String? = null

    /**
    * Set password for a new account
    */
    @ApiMember(DataType="string", Description="Set password for a new account", Format="password", IsRequired=true, Name="Password", ParameterType="form")
    open var password:String? = null
    companion object { private val responseType = CreateAccountResponse::class.java }
    override fun getResponseType(): Any? = CreateAccount.responseType
}

@Route(Path="/{version}/account/2fa/devices", Verbs="GET")
open class GetAccountTrustedDevicesRequest : RequestBase(), IReturn<AccountTrustedDevicesResponse>
{
    companion object { private val responseType = AccountTrustedDevicesResponse::class.java }
    override fun getResponseType(): Any? = GetAccountTrustedDevicesRequest.responseType
}

@Route(Path="/{version}/account/2fa/devices/remove", Verbs="POST")
open class RemoveAccountTrustedDevicesRequest : RequestBase(), IReturn<AccountTrustedDevicesResponse>
{
    open var id:String? = null
    open var all:Boolean? = null
    companion object { private val responseType = AccountTrustedDevicesResponse::class.java }
    override fun getResponseType(): Any? = RemoveAccountTrustedDevicesRequest.responseType
}

@Route(Path="/{version}/account/2fa", Verbs="GET")
open class GetAccountTwoFactorRequest : RequestBase(), IReturn<AccountTwoFactorResponse>
{
    companion object { private val responseType = AccountTwoFactorResponse::class.java }
    override fun getResponseType(): Any? = GetAccountTwoFactorRequest.responseType
}

@Route(Path="/{version}/account/2fa/authenticator/start", Verbs="POST")
open class StartAccountAuthenticatorRequest : RequestBase(), IReturn<AccountAuthenticatorSetupResponse>
{
    open var currentPassword:String? = null
    companion object { private val responseType = AccountAuthenticatorSetupResponse::class.java }
    override fun getResponseType(): Any? = StartAccountAuthenticatorRequest.responseType
}

@Route(Path="/{version}/account/2fa/authenticator/confirm", Verbs="POST")
open class ConfirmAccountAuthenticatorRequest : RequestBase(), IReturn<AccountTwoFactorResponse>
{
    open var code:String? = null
    companion object { private val responseType = AccountTwoFactorResponse::class.java }
    override fun getResponseType(): Any? = ConfirmAccountAuthenticatorRequest.responseType
}

@Route(Path="/{version}/account/2fa/authenticator/remove", Verbs="POST")
open class RemoveAccountAuthenticatorRequest : RequestBase(), IReturn<AccountTwoFactorResponse>
{
    open var currentPassword:String? = null
    companion object { private val responseType = AccountTwoFactorResponse::class.java }
    override fun getResponseType(): Any? = RemoveAccountAuthenticatorRequest.responseType
}

@Route(Path="/{version}/account/2fa/team", Verbs="GET")
open class GetAccountTeamTwoFactorRequest : RequestBase(), IReturn<AccountTeamTwoFactorResponse>
{
    companion object { private val responseType = AccountTeamTwoFactorResponse::class.java }
    override fun getResponseType(): Any? = GetAccountTeamTwoFactorRequest.responseType
}

@Route(Path="/{version}/account/2fa/team/policy", Verbs="PUT")
open class SetAccountTwoFactorPolicyRequest : RequestBase(), IReturn<AccountTeamTwoFactorResponse>
{
    open var requireAuthenticatorApp:Boolean? = null
    open var currentPassword:String? = null
    companion object { private val responseType = AccountTeamTwoFactorResponse::class.java }
    override fun getResponseType(): Any? = SetAccountTwoFactorPolicyRequest.responseType
}

@Route(Path="/{version}/account/2fa/team/reset", Verbs="POST")
open class ResetTeamMemberAuthenticatorRequest : RequestBase(), IReturn<AccountTeamTwoFactorResponse>
{
    open var memberId:String? = null
    open var currentPassword:String? = null
    companion object { private val responseType = AccountTeamTwoFactorResponse::class.java }
    override fun getResponseType(): Any? = ResetTeamMemberAuthenticatorRequest.responseType
}

@Route(Path="/{version}/account/team/member/password", Verbs="POST")
open class ChangeTeamMemberPassword : RequestBase(), IReturn<IdResponse>
{
    open var email:String? = null
    open var currentPassword:String? = null
    open var newPassword:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = ChangeTeamMemberPassword.responseType
}

@Route(Path="/{version}/account/team/member/create", Verbs="POST")
open class CreateTeamMember : RequestBase(), IReturn<IdResponse>
{
    open var email:String? = null
    open var displayName:String? = null
    open var password:String? = null
    open var roles:ArrayList<String>? = null
    open var roleProjects:HashMap<String,ArrayList<String>>? = null
    open var sendInvitation:Boolean? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateTeamMember.responseType
}

@Route(Path="/{version}/account/team/policies", Verbs="POST")
open class CreateAccountPolicy : RequestBase(), IReturn<IdResponse>
{
    /**
    * Name for the new custom account policy.
    */
    @ApiMember(Description="Name for the new custom account policy.", IsRequired=true)
    open var policyName:String? = null

    /**
    * Optional human-readable description of the policy's purpose.
    */
    @ApiMember(Description="Optional human-readable description of the policy's purpose.")
    open var description:String? = null

    /**
    * Raw JSON policy document, AWS-IAM style (Statement array of Effect/Action/Resource entries), matching PolicyDocument.schema.json. This defines which permissions the policy grants.
    */
    @ApiMember(Description="Raw JSON policy document, AWS-IAM style (Statement array of Effect/Action/Resource entries), matching PolicyDocument.schema.json. This defines which permissions the policy grants.")
    open var policyDocumentJson:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateAccountPolicy.responseType
}

@Route(Path="/{version}/account/team/roles", Verbs="POST")
open class CreateAccountRole : RequestBase(), IReturn<IdResponse>
{
    /**
    * Name for the new custom account team role.
    */
    @ApiMember(Description="Name for the new custom account team role.", IsRequired=true)
    open var roleName:String? = null

    /**
    * Optional human-readable description of the role's purpose.
    */
    @ApiMember(Description="Optional human-readable description of the role's purpose.")
    open var description:String? = null

    /**
    * Public policy ids (from get_account_team_policies) to attach to this role.
    */
    @ApiMember(Description="Public policy ids (from get_account_team_policies) to attach to this role.")
    open var policies:ArrayList<String>? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateAccountRole.responseType
}

@Route(Path="/{version}/account/team/policies/{Id}", Verbs="DELETE")
open class DeleteAccountPolicy : RequestBase(), IReturn<IdResponse>
{
    /**
    * Public policy id (from get_account_team_policies) to delete.
    */
    @ApiMember(Description="Public policy id (from get_account_team_policies) to delete.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = DeleteAccountPolicy.responseType
}

@Route(Path="/{version}/account/team/roles/{Id}", Verbs="DELETE")
open class DeleteAccountRole : RequestBase(), IReturn<IdResponse>
{
    /**
    * Role template id (from get_account_team_roles) to delete.
    */
    @ApiMember(Description="Role template id (from get_account_team_roles) to delete.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = DeleteAccountRole.responseType
}

/**
* Gets account team members (collaborators)
*/
@Route(Path="/{version}/account/collaborators", Verbs="GET")
@Api(Description="Gets account team members (collaborators)")
open class GetAccountCollaborators : RequestBase(), IReturn<GetAccountCollaboratorsResponse>
{
    /**
    * Set true to also include the account owner in the list.
    */
    @ApiMember(Description="Set true to also include the account owner in the list.")
    open var includeAccountOwner:Boolean? = null

    /**
    * Set true to only return members that have a registered push device.
    */
    @ApiMember(Description="Set true to only return members that have a registered push device.")
    open var userShouldHavePushDevice:Boolean? = null

    /**
    * Optional project id — only members with access to that project.
    */
    @ApiMember(Description="Optional project id — only members with access to that project.")
    open var projectId:String? = null

    /**
    * Optional filter: only these user ids.
    */
    @ApiMember(Description="Optional filter: only these user ids.")
    open var userIds:ArrayList<String>? = null

    /**
    * Optional filter: only members having one of these role names.
    */
    @ApiMember(Description="Optional filter: only members having one of these role names.")
    open var roleNames:ArrayList<String>? = null

    /**
    * Cursor token — fetch the page AFTER this member (the list's startingAfter).
    */
    @ApiMember(DataType="string", Description="Cursor token — fetch the page AFTER this member (the list's startingAfter).", Name="startingAfter", ParameterType="query")
    open var startingAfter:String? = null

    /**
    * Cursor token — fetch the page BEFORE this member.
    */
    @ApiMember(DataType="string", Description="Cursor token — fetch the page BEFORE this member.", Name="endingBefore", ParameterType="query")
    open var endingBefore:String? = null

    /**
    * Members per page (default 20).
    */
    @ApiMember(DataType="integer", Description="Members per page (default 20).", Format="int32", Name="pageSize", ParameterType="query")
    open var pageSize:Int? = null
    companion object { private val responseType = GetAccountCollaboratorsResponse::class.java }
    override fun getResponseType(): Any? = GetAccountCollaborators.responseType
}

/**
* Gets one team member: names, e-mail, phone, account roles and push devices
*/
@Route(Path="/{version}/account/team/member/{MemberId}", Verbs="GET")
@Api(Description="Gets one team member: names, e-mail, phone, account roles and push devices")
open class GetTeamMember : RequestBase(), IReturn<GetTeamMemberResponse>
{
    /**
    * The team member's id (usr_…).
    */
    @ApiMember(Description="The team member's id (usr_…).", IsRequired=true, ParameterType="path")
    open var memberId:String? = null
    companion object { private val responseType = GetTeamMemberResponse::class.java }
    override fun getResponseType(): Any? = GetTeamMember.responseType
}

@Route(Path="/{version}/account/team/password-policy", Verbs="GET")
open class GetAccountPasswordPolicy : RequestBase(), IReturn<GetAccountPasswordPolicyResponse>
{
    companion object { private val responseType = GetAccountPasswordPolicyResponse::class.java }
    override fun getResponseType(): Any? = GetAccountPasswordPolicy.responseType
}

@Route(Path="/{version}/account/team/policies", Verbs="GET")
open class GetAccountTeamPolicies : RequestBase(), IReturn<GetAccountTeamPoliciesResponse>
{
    companion object { private val responseType = GetAccountTeamPoliciesResponse::class.java }
    override fun getResponseType(): Any? = GetAccountTeamPolicies.responseType
}

/**
* Removes a team member from the account
*/
@Route(Path="/{version}/account/team/member/{MemberId}", Verbs="DELETE")
@Api(Description="Removes a team member from the account")
open class RemoveTeamMember : RequestBase(), IReturn<IdResponse>
{
    /**
    * The team member's id (usr_…), as get_account_collaborators lists it.
    */
    @ApiMember(Description="The team member's id (usr_…), as get_account_collaborators lists it.", IsRequired=true, ParameterType="path")
    open var memberId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = RemoveTeamMember.responseType
}

@Route(Path="/{version}/account/team/member/role-environments", Verbs="PUT")
open class SetTeamMemberRoleEnvironmentsRequest : RequestBase(), IReturn<IdResponse>
{
    /**
    * The team member's id (usr_…), as GET /account/collaborators lists it.
    */
    @ApiMember(Description="The team member's id (usr_…), as GET /account/collaborators lists it.", IsRequired=true)
    open var memberId:String? = null

    /**
    * The account role the member holds: its id (acc_…_nr_…) or its template id (GUID, as GetAccountTeamRoles lists it).
    */
    @ApiMember(Description="The account role the member holds: its id (acc_…_nr_…) or its template id (GUID, as GetAccountTeamRoles lists it).", IsRequired=true)
    open var roleId:String? = null

    /**
    * Environment names, e.g. ["TEST"]. Empty = every environment.
    */
    @ApiMember(Description="Environment names, e.g. [\"TEST\"]. Empty = every environment.")
    open var environments:ArrayList<String>? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SetTeamMemberRoleEnvironmentsRequest.responseType
}

@Route(Path="/{version}/account/team/member/role-projects", Verbs="PUT")
open class SetTeamMemberRoleProjectsRequest : RequestBase(), IReturn<IdResponse>
{
    /**
    * The team member's id (usr_…), as GET /account/collaborators lists it.
    */
    @ApiMember(Description="The team member's id (usr_…), as GET /account/collaborators lists it.", IsRequired=true)
    open var memberId:String? = null

    /**
    * The account role the member holds: its id (acc_…_nr_…) or its template id (GUID, as GetAccountTeamRoles lists it).
    */
    @ApiMember(Description="The account role the member holds: its id (acc_…_nr_…) or its template id (GUID, as GetAccountTeamRoles lists it).", IsRequired=true)
    open var roleId:String? = null

    /**
    * Project ids (pr_…) of this account. Empty = every project.
    */
    @ApiMember(Description="Project ids (pr_…) of this account. Empty = every project.")
    open var projects:ArrayList<String>? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SetTeamMemberRoleProjectsRequest.responseType
}

@Route(Path="/{version}/account/team/roles", Verbs="GET")
open class GetAccountTeamRoles : RequestBase(), IReturn<GetAccountTeamRolesResponse>
{
    companion object { private val responseType = GetAccountTeamRolesResponse::class.java }
    override fun getResponseType(): Any? = GetAccountTeamRoles.responseType
}

/**
* Send invite to team member
*/
@Route(Path="/{version}/account/team/member/invite", Verbs="POST")
@Api(Description="Send invite to team member")
open class SendInviteToTeamMember : RequestBase(), IReturn<EmptyResponse>
{
    /**
    * Email address the invitation is sent to.
    */
    @ApiMember(Description="Email address the invitation is sent to.", IsRequired=true)
    open var email:String? = null

    /**
    * Account role ids (GUIDs from get_account_team_roles) the member gets on accepting. Omit for the default member role.
    */
    @ApiMember(Description="Account role ids (GUIDs from get_account_team_roles) the member gets on accepting. Omit for the default member role.")
    open var roles:ArrayList<String>? = null

    /**
    * Optional, per role: the projects (pr_… ids) the role applies to, keyed by the role id (GUID from get_account_team_roles, or acc_…_nr_…). Each key must also be in `roles`. A role with no entry (or an empty list) applies to every project. The Account Administrator role can not be limited.
    */
    @ApiMember(Description="Optional, per role: the projects (pr_… ids) the role applies to, keyed by the role id (GUID from get_account_team_roles, or acc_…_nr_…). Each key must also be in `roles`. A role with no entry (or an empty list) applies to every project. The Account Administrator role can not be limited.")
    open var roleProjects:HashMap<String,ArrayList<String>>? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SendInviteToTeamMember.responseType
}

/**
* Lists the account's pending team invitations
*/
@Route(Path="/{version}/account/team/invitations", Verbs="GET")
@Api(Description="Lists the account's pending team invitations")
open class GetAccountTeamInvitations : RequestBase(), IReturn<GetAccountTeamInvitationsResponse>
{
    companion object { private val responseType = GetAccountTeamInvitationsResponse::class.java }
    override fun getResponseType(): Any? = GetAccountTeamInvitations.responseType
}

/**
* Cancels a pending team invitation
*/
@Route(Path="/{version}/account/team/invitations/{InvitationId}", Verbs="DELETE")
@Api(Description="Cancels a pending team invitation")
open class CancelTeamInvitation : RequestBase(), IReturn<IdResponse>
{
    /**
    * The invitation id, as get_account_team_invitations lists it.
    */
    @ApiMember(Description="The invitation id, as get_account_team_invitations lists it.", IsRequired=true, ParameterType="path")
    open var invitationId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CancelTeamInvitation.responseType
}

/**
* Updates a team member's display name, phone and/or account roles
*/
@Route(Path="/{version}/account/team/member", Verbs="PUT")
@Api(Description="Updates a team member's display name, phone and/or account roles")
open class UpdateTeamMember : RequestBase(), IReturn<IdResponse>
{
    /**
    * The team member's id (usr_…), as get_account_collaborators lists it.
    */
    @ApiMember(Description="The team member's id (usr_…), as get_account_collaborators lists it.", IsRequired=true)
    open var memberId:String? = null

    /**
    * New display name. Omit to keep the current one.
    */
    @ApiMember(Description="New display name. Omit to keep the current one.")
    open var displayName:String? = null

    /**
    * The member's account roles after the change — REPLACES the current ones. Omit to keep the roles; an empty list removes every account role (the member stays on the team).
    */
    @ApiMember(Description="The member's account roles after the change — REPLACES the current ones. Omit to keep the roles; an empty list removes every account role (the member stays on the team).")
    open var roles:ArrayList<TeamMemberRoleInput>? = null

    /**
    * The member's phone in E.164 format (+ and the country code, then digits, e.g. +37060000000). Omit to keep it; an empty string removes it.
    */
    @ApiMember(Description="The member's phone in E.164 format (+ and the country code, then digits, e.g. +37060000000). Omit to keep it; an empty string removes it.")
    open var phone:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = UpdateTeamMember.responseType
}

@Route(Path="/{version}/account/team/policies", Verbs="PUT")
open class UpdateAccountPolicy : RequestBase(), IReturn<IdResponse>
{
    /**
    * Public policy id (from get_account_team_policies) to update.
    */
    @ApiMember(Description="Public policy id (from get_account_team_policies) to update.", IsRequired=true)
    open var id:String? = null

    /**
    * New name for the policy.
    */
    @ApiMember(Description="New name for the policy.", IsRequired=true)
    open var policyName:String? = null

    /**
    * Optional human-readable description of the policy's purpose.
    */
    @ApiMember(Description="Optional human-readable description of the policy's purpose.")
    open var description:String? = null

    /**
    * Raw JSON policy document, AWS-IAM style (Statement array of Effect/Action/Resource entries) — replaces the policy's current statement set.
    */
    @ApiMember(Description="Raw JSON policy document, AWS-IAM style (Statement array of Effect/Action/Resource entries) — replaces the policy's current statement set.")
    open var policyDocumentJson:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = UpdateAccountPolicy.responseType
}

@Route(Path="/{version}/account/team/roles", Verbs="PUT")
open class UpdateAccountRole : RequestBase(), IReturn<IdResponse>
{
    /**
    * Role template id (from get_account_team_roles) to update.
    */
    @ApiMember(Description="Role template id (from get_account_team_roles) to update.", IsRequired=true)
    open var id:String? = null

    /**
    * New name for the role.
    */
    @ApiMember(Description="New name for the role.", IsRequired=true)
    open var roleName:String? = null

    /**
    * Optional human-readable description of the role's purpose.
    */
    @ApiMember(Description="Optional human-readable description of the role's purpose.")
    open var description:String? = null

    /**
    * Public policy ids (from get_account_team_policies) to attach — replaces the current set.
    */
    @ApiMember(Description="Public policy ids (from get_account_team_policies) to attach — replaces the current set.")
    open var policies:ArrayList<String>? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = UpdateAccountRole.responseType
}

@Route(Path="/{version}/account/session/api-token", Verbs="POST")
open class CreateDashboardApiToken : RequestBase(), IReturn<CreateDashboardApiTokenResponse>
{
    companion object { private val responseType = CreateDashboardApiTokenResponse::class.java }
    override fun getResponseType(): Any? = CreateDashboardApiToken.responseType
}

@Route(Path="/{version}/account/password/reset/request", Verbs="POST")
open class RequestAccountPasswordResetRequest : RequestBase(), IReturn<EmptyResponse>
{
    open var email:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = RequestAccountPasswordResetRequest.responseType
}

@Route(Path="/{version}/account/password/reset/confirm", Verbs="POST")
open class ConfirmAccountPasswordResetRequest : RequestBase(), IReturn<EmptyResponse>
{
    open var token:String? = null
    open var newPassword:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ConfirmAccountPasswordResetRequest.responseType
}

@Route(Path="/{version}/account/userauth/has-passkey", Verbs="POST")
@DataContract
open class AccountHasPasskeyRequest : RequestBase(), IReturn<AccountPasskeyOkResponse>
{
    @DataMember
    open var email:String? = null
    companion object { private val responseType = AccountPasskeyOkResponse::class.java }
    override fun getResponseType(): Any? = AccountHasPasskeyRequest.responseType
}

@Route(Path="/{version}/account/userauth/email/start-verification", Verbs="POST")
@DataContract
open class AccountStartEmailVerificationRequest : RequestBase(), IReturn<AccountPasskeyOkResponse>
{
    @DataMember
    open var email:String? = null
    companion object { private val responseType = AccountPasskeyOkResponse::class.java }
    override fun getResponseType(): Any? = AccountStartEmailVerificationRequest.responseType
}

@Route(Path="/{version}/account/userauth/email/confirm-verification", Verbs="POST")
@DataContract
open class AccountConfirmEmailVerificationRequest : RequestBase(), IReturn<AccountPasskeyVerificationTokenResponse>
{
    @DataMember
    open var email:String? = null

    @DataMember
    open var code:String? = null
    companion object { private val responseType = AccountPasskeyVerificationTokenResponse::class.java }
    override fun getResponseType(): Any? = AccountConfirmEmailVerificationRequest.responseType
}

@Route(Path="/{version}/account/userauth/passkey/registration-options", Verbs="POST")
@DataContract
open class AccountPasskeyRegistrationOptionsRequest : RequestBase(), IReturn<AccountPasskeyCeremonyOptionsResponse>
{
    @DataMember
    open var verificationToken:String? = null
    companion object { private val responseType = AccountPasskeyCeremonyOptionsResponse::class.java }
    override fun getResponseType(): Any? = AccountPasskeyRegistrationOptionsRequest.responseType
}

@Route(Path="/{version}/account/userauth/passkey/verify-registration", Verbs="POST")
@DataContract
open class AccountVerifyPasskeyRegistrationRequest : RequestBase(), IReturn<AccountPasskeyAuthTokensResponse>
{
    @DataMember
    open var verificationToken:String? = null

    @DataMember
    open var ceremonyId:String? = null

    @DataMember
    open var attestationResponse:String? = null

    @DataMember
    open var friendlyName:String? = null
    companion object { private val responseType = AccountPasskeyAuthTokensResponse::class.java }
    override fun getResponseType(): Any? = AccountVerifyPasskeyRegistrationRequest.responseType
}

@Route(Path="/{version}/account/userauth/passkey/authentication-options", Verbs="POST")
@DataContract
open class AccountPasskeyAuthenticationOptionsRequest : RequestBase(), IReturn<AccountPasskeyCeremonyOptionsResponse>
{
    @DataMember
    open var email:String? = null
    companion object { private val responseType = AccountPasskeyCeremonyOptionsResponse::class.java }
    override fun getResponseType(): Any? = AccountPasskeyAuthenticationOptionsRequest.responseType
}

@Route(Path="/{version}/account/userauth/passkey/verify-authentication", Verbs="POST")
@DataContract
open class AccountVerifyPasskeyAuthenticationRequest : RequestBase(), IReturn<AccountPasskeyAuthTokensResponse>
{
    @DataMember
    open var ceremonyId:String? = null

    @DataMember
    open var assertionResponse:String? = null
    companion object { private val responseType = AccountPasskeyAuthTokensResponse::class.java }
    override fun getResponseType(): Any? = AccountVerifyPasskeyAuthenticationRequest.responseType
}

@Route(Path="/{version}/account/userauth/passkeys", Verbs="GET")
@DataContract
open class ListAccountPasskeysRequest : RequestBase(), IReturn<AccountPasskeyListResponse>
{
    companion object { private val responseType = AccountPasskeyListResponse::class.java }
    override fun getResponseType(): Any? = ListAccountPasskeysRequest.responseType
}

@Route(Path="/{version}/account/userauth/passkeys/{CredentialId}/rename", Verbs="POST")
@DataContract
open class RenameAccountPasskeyRequest : RequestBase(), IReturn<AccountPasskeyOkResponse>
{
    @DataMember
    open var credentialId:String? = null

    @DataMember
    open var friendlyName:String? = null
    companion object { private val responseType = AccountPasskeyOkResponse::class.java }
    override fun getResponseType(): Any? = RenameAccountPasskeyRequest.responseType
}

@Route(Path="/{version}/account/userauth/passkeys/{CredentialId}/revoke", Verbs="POST")
@DataContract
open class RevokeAccountPasskeyRequest : RequestBase(), IReturn<AccountPasskeyOkResponse>
{
    @DataMember
    open var credentialId:String? = null
    companion object { private val responseType = AccountPasskeyOkResponse::class.java }
    override fun getResponseType(): Any? = RevokeAccountPasskeyRequest.responseType
}

@Route(Path="/{version}/account/userauth/passkey/enrollment-options", Verbs="POST")
@DataContract
open class AccountPasskeyEnrollmentOptionsRequest : RequestBase(), IReturn<AccountPasskeyCeremonyOptionsResponse>
{
    companion object { private val responseType = AccountPasskeyCeremonyOptionsResponse::class.java }
    override fun getResponseType(): Any? = AccountPasskeyEnrollmentOptionsRequest.responseType
}

@Route(Path="/{version}/account/userauth/passkey/verify-enrollment", Verbs="POST")
@DataContract
open class AccountVerifyPasskeyEnrollmentRequest : RequestBase(), IReturn<AccountPasskeyEnrollmentResponse>
{
    @DataMember
    open var ceremonyId:String? = null

    @DataMember
    open var attestationResponse:String? = null

    @DataMember
    open var friendlyName:String? = null
    companion object { private val responseType = AccountPasskeyEnrollmentResponse::class.java }
    override fun getResponseType(): Any? = AccountVerifyPasskeyEnrollmentRequest.responseType
}

@Route(Path="/{version}/account/emails/onboarding/{Token}", Verbs="GET")
// @Route(Path="/v3/v3/account/emails/onboarding/{Token}", Verbs="GET")
@DataContract
open class OpenOnboardingEmailsLink : RequestBase(), IReturn<OnboardingEmailsResponse>
{
    @DataMember
    open var token:String? = null
    companion object { private val responseType = OnboardingEmailsResponse::class.java }
    override fun getResponseType(): Any? = OpenOnboardingEmailsLink.responseType
}

@Route(Path="/{version}/account/emails/onboarding/{Token}", Verbs="POST")
// @Route(Path="/v3/v3/account/emails/onboarding/{Token}", Verbs="POST")
@DataContract
open class UseOnboardingEmailsLink : RequestBase(), IReturn<OnboardingEmailsResponse>
{
    @DataMember
    open var token:String? = null

    @DataMember
    open var action:String? = null
    companion object { private val responseType = OnboardingEmailsResponse::class.java }
    override fun getResponseType(): Any? = UseOnboardingEmailsLink.responseType
}

@Route(Path="/{version}/account/me/email-preferences", Verbs="GET")
open class GetMyEmailPreferences : RequestBase(), IReturn<MyEmailPreferencesResponse>
{
    companion object { private val responseType = MyEmailPreferencesResponse::class.java }
    override fun getResponseType(): Any? = GetMyEmailPreferences.responseType
}

@Route(Path="/{version}/account/me/email-preferences", Verbs="PUT")
@DataContract
open class UpdateMyEmailPreferencesRequest : RequestBase(), IReturn<MyEmailPreferencesResponse>
{
    /**
    * "Getting started tips": the onboarding e-mails. Leave out to keep it as it is.
    */
    @DataMember
    @ApiMember(Description="\"Getting started tips\": the onboarding e-mails. Leave out to keep it as it is.")
    open var gettingStartedTips:Boolean? = null

    /**
    * "News and offers": product news and offers. Leave out to keep it as it is.
    */
    @DataMember
    @ApiMember(Description="\"News and offers\": product news and offers. Leave out to keep it as it is.")
    open var newsAndOffers:Boolean? = null
    companion object { private val responseType = MyEmailPreferencesResponse::class.java }
    override fun getResponseType(): Any? = UpdateMyEmailPreferencesRequest.responseType
}

@Route(Path="/{version}/account/me", Verbs="GET")
open class GetMyAccountUserProfile : RequestBase(), IReturn<GetMyAccountUserProfileResponse>
{
    companion object { private val responseType = GetMyAccountUserProfileResponse::class.java }
    override fun getResponseType(): Any? = GetMyAccountUserProfile.responseType
}

@Route(Path="/{version}/account/me/phone", Verbs="PUT")
@DataContract
open class UpdateMyAccountUserPhone : RequestBase(), IReturn<EmptyResponse>
{
    /**
    * Your phone number in E.164 format (+ and the country code, then digits, e.g. +37060000000). Empty clears it. Used by "Account users" SMS campaigns.
    */
    @DataMember
    @ApiMember(Description="Your phone number in E.164 format (+ and the country code, then digits, e.g. +37060000000). Empty clears it. Used by \"Account users\" SMS campaigns.")
    open var phone:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateMyAccountUserPhone.responseType
}

@Route(Path="/{version}/account/ai/service-users", Verbs="POST")
open class CreateAiServiceUserRequest : RequestBase(), IReturn<CreateAiServiceUserResponse>
{
    /**
    * A name people recognise, e.g. "Claude Code on my laptop".
    */
    @ApiMember(Description="A name people recognise, e.g. \"Claude Code on my laptop\".", IsRequired=true)
    open var name:String? = null

    /**
    * Account role ids (acc_…_nr_…) to give, built-in or custom. At least one role in total (account or project).
    */
    @ApiMember(Description="Account role ids (acc_…_nr_…) to give, built-in or custom. At least one role in total (account or project).")
    open var accountRoleIds:ArrayList<String>? = null

    /**
    * Project roles to give: [{ projectId, roleIds: [pr_…_nr_…] }]. Without an account role the service user is pinned to these projects.
    */
    @ApiMember(Description="Project roles to give: [{ projectId, roleIds: [pr_…_nr_…] }]. Without an account role the service user is pinned to these projects.")
    open var projectRoles:ArrayList<AiProjectRoleIdsDto>? = null

    /**
    * Optional "Applies in" per role (N41): [{ roleId, environments: ["TEST"] }]. A role given here applies only in those environments (requests in another environment get 403 CM-ERRORS-MEMBERSHIP-041). No entry or an empty list = every environment.
    */
    @ApiMember(Description="Optional \"Applies in\" per role (N41): [{ roleId, environments: [\"TEST\"] }]. A role given here applies only in those environments (requests in another environment get 403 CM-ERRORS-MEMBERSHIP-041). No entry or an empty list = every environment.")
    open var roleEnvironments:ArrayList<RoleEnvironmentsDto>? = null
    companion object { private val responseType = CreateAiServiceUserResponse::class.java }
    override fun getResponseType(): Any? = CreateAiServiceUserRequest.responseType
}

@Route(Path="/{version}/account/ai/service-users", Verbs="GET")
open class ListAiServiceUsersRequest : RequestBase(), IReturn<ListAiServiceUsersResponse>
{
    companion object { private val responseType = ListAiServiceUsersResponse::class.java }
    override fun getResponseType(): Any? = ListAiServiceUsersRequest.responseType
}

@Route(Path="/{version}/account/ai/service-users/{Id}/keys", Verbs="POST")
open class RotateAiServiceUserKeyRequest : RequestBase(), IReturn<RotateAiServiceUserKeyResponse>
{
    /**
    * The service user id (aisu_…).
    */
    @ApiMember(Description="The service user id (aisu_…).", IsRequired=true)
    open var id:String? = null

    /**
    * Optional key id (aisk_…) to revoke in the same change — a rotation.
    */
    @ApiMember(Description="Optional key id (aisk_…) to revoke in the same change — a rotation.")
    open var revokeKeyId:String? = null
    companion object { private val responseType = RotateAiServiceUserKeyResponse::class.java }
    override fun getResponseType(): Any? = RotateAiServiceUserKeyRequest.responseType
}

@Route(Path="/{version}/account/ai/service-users/{Id}/keys/{KeyId}", Verbs="DELETE")
open class RevokeAiServiceUserKeyRequest : RequestBase(), IReturn<EmptyResponse>
{
    /**
    * The service user id (aisu_…).
    */
    @ApiMember(Description="The service user id (aisu_…).", IsRequired=true)
    open var id:String? = null

    /**
    * The key id (aisk_…) to revoke.
    */
    @ApiMember(Description="The key id (aisk_…) to revoke.", IsRequired=true)
    open var keyId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = RevokeAiServiceUserKeyRequest.responseType
}

@Route(Path="/{version}/account/ai/service-users/{Id}", Verbs="PUT")
open class UpdateAiServiceUserRequest : RequestBase(), IReturn<EmptyResponse>
{
    /**
    * The service user id (aisu_…).
    */
    @ApiMember(Description="The service user id (aisu_…).", IsRequired=true)
    open var id:String? = null

    /**
    * The new name, unique in the account, e.g. "Claude Code on my laptop".
    */
    @ApiMember(Description="The new name, unique in the account, e.g. \"Claude Code on my laptop\".", IsRequired=true)
    open var name:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateAiServiceUserRequest.responseType
}

@Route(Path="/{version}/account/ai/service-users/{Id}", Verbs="DELETE")
open class DeleteAiServiceUserRequest : RequestBase(), IReturn<EmptyResponse>
{
    /**
    * The service user id (aisu_…).
    */
    @ApiMember(Description="The service user id (aisu_…).", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteAiServiceUserRequest.responseType
}

/**
* Import users with their existing password hashes
*/
@Route(Path="/{version}/membership/users/import", Verbs="POST")
@Api(Description="Import users with their existing password hashes")
open class ImportUsersRequest : CodeMashRequestBase(), IReturn<ImportUsersResponse>
{
    /**
    * True = check every row and write nothing. False = write. Empty = true (check only, write nothing).
    */
    @ApiMember(Description="True = check every row and write nothing. False = write. Empty = true (check only, write nothing).")
    open var dryRun:Boolean? = null

    /**
    * True = do not add the project's default roles (as 'ignoreUserRegistersAsRole' on registration).
    */
    @ApiMember(Description="True = do not add the project's default roles (as 'ignoreUserRegistersAsRole' on registration).")
    open var ignoreDefaultRoles:Boolean? = null

    /**
    * The users to import, 1 to 1000 per request.
    */
    @ApiMember(Description="The users to import, 1 to 1000 per request.", IsRequired=true)
    open var users:ArrayList<ImportUserRowDto> = ArrayList<ImportUserRowDto>()
    companion object { private val responseType = ImportUsersResponse::class.java }
    override fun getResponseType(): Any? = ImportUsersRequest.responseType
}

/**
* Repair project logins stored without a project id
*/
@Route(Path="/{version}/membership/users/repair-logins", Verbs="POST")
@Api(Description="Repair project logins stored without a project id")
open class RepairLoginProjectIdsRequest : CodeMashRequestBase(), IReturn<RepairLoginProjectIdsResponse>
{
    /**
    * True = only count what would change. False = write. Empty = true (only count).
    */
    @ApiMember(Description="True = only count what would change. False = write. Empty = true (only count).")
    open var dryRun:Boolean? = null
    companion object { private val responseType = RepairLoginProjectIdsResponse::class.java }
    override fun getResponseType(): Any? = RepairLoginProjectIdsRequest.responseType
}

/**
* Membership
*/
@Route(Path="/{version}/membership/users/{Id}/api-keys", Verbs="POST")
@Api(Description="Membership")
@DataContract
open class IssueServiceUserApiKeyRequest : CodeMashRequestBase(), IReturn<IssueServiceUserApiKeyResponse>
{
    @DataMember
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var scopes:ArrayList<String>? = null

    @DataMember
    open var expiresInDays:Int? = null

    @DataMember
    open var notes:String? = null
    companion object { private val responseType = IssueServiceUserApiKeyResponse::class.java }
    override fun getResponseType(): Any? = IssueServiceUserApiKeyRequest.responseType
}

/**
* Membership
*/
@Route(Path="/{version}/membership/users/{Id}/api-keys", Verbs="GET")
@Api(Description="Membership")
@DataContract
open class ListServiceUserApiKeysRequest : CodeMashRequestBase(), IReturn<ListServiceUserApiKeysResponse>
{
    /**
    * The service user's auth id.
    */
    @DataMember
    @ApiMember(Description="The service user's auth id.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = ListServiceUserApiKeysResponse::class.java }
    override fun getResponseType(): Any? = ListServiceUserApiKeysRequest.responseType
}

/**
* Membership
*/
@Route(Path="/{version}/membership/users/{Id}/api-keys/{KeyId}", Verbs="DELETE")
@Api(Description="Membership")
@DataContract
open class DeleteServiceUserApiKeyRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The service user's auth id.
    */
    @DataMember
    @ApiMember(Description="The service user's auth id.", IsRequired=true)
    open var id:String? = null

    /**
    * The key id to delete, from list_service_user_api_keys.
    */
    @DataMember
    @ApiMember(Description="The key id to delete, from list_service_user_api_keys.", IsRequired=true)
    open var keyId:Int? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteServiceUserApiKeyRequest.responseType
}

@Route(Path="/{version}/membership/triggers/{triggerId}", Verbs="DELETE")
@DataContract
open class DeleteMembershipTrigger : DeleteTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteMembershipTrigger.responseType
}

@Route(Path="/{version}/membership/triggers/{triggerId}/disable", Verbs="PATCH")
@DataContract
open class DisableMembershipTrigger : DisableTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableMembershipTrigger.responseType
}

@Route(Path="/{version}/membership/triggers/{triggerId}/enable", Verbs="PATCH")
@DataContract
open class EnableMembershipTrigger : EnableTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableMembershipTrigger.responseType
}

/**
* Gets membership trigger by specified Id
*/
@Route(Path="/{version}/membership/triggers/{id}", Verbs="GET")
@Api(Description="Gets membership trigger by specified Id")
open class GetMembershipTrigger : GetTrigger(), IReturn<GetMembershipTriggerResponse>
{
    companion object { private val responseType = GetMembershipTriggerResponse::class.java }
    override fun getResponseType(): Any? = GetMembershipTrigger.responseType
}

/**
* Gets membership triggers
*/
@Route(Path="/{version}/membership/triggers", Verbs="GET")
@Api(Description="Gets membership triggers")
open class GetMembershipTriggers : GetTriggers(), IReturn<GetMembershipTriggersResponse>
{
    companion object { private val responseType = GetMembershipTriggersResponse::class.java }
    override fun getResponseType(): Any? = GetMembershipTriggers.responseType
}

/**
* Lists the values each membership trigger event carries, by name, for token bindings.
*/
@Route(Path="/{version}/membership/triggers/event-values", Verbs="GET")
@Api(Description="Lists the values each membership trigger event carries, by name, for token bindings.")
open class GetMembershipTriggerEventValues : CodeMashRequestBase(), IReturn<GetMembershipTriggerEventValuesResponse>
{
    companion object { private val responseType = GetMembershipTriggerEventValuesResponse::class.java }
    override fun getResponseType(): Any? = GetMembershipTriggerEventValues.responseType
}

@Route(Path="/{version}/membership/triggers", Verbs="POST")
@DataContract
open class SaveMembershipTrigger : SaveTrigger(), IReturn<IdResponse>
{
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveMembershipTrigger.responseType
}

/**
* Create a new custom role for project.
*/
@Route(Path="/{version}/membership/roles", Verbs="POST")
@Api(Description="Create a new custom role for project.")
open class CreateRole : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Display name of the new role, unique within the project.
    */
    @ApiMember(Description="Display name of the new role, unique within the project.", IsRequired=true)
    open var roleName:String? = null

    open var description:String? = null
    /**
    * Policy ids to attach. These are OPAQUE ids from get_policies (e.g. 'pol_3kJ9xJ2mQ0aBcDeFgHiJk') — NEVER invent them or guess from a policy name. Omit this to create a role with no policies and attach them later.
    */
    @ApiMember(Description="Policy ids to attach. These are OPAQUE ids from get_policies (e.g. 'pol_3kJ9xJ2mQ0aBcDeFgHiJk') — NEVER invent them or guess from a policy name. Omit this to create a role with no policies and attach them later.")
    open var policies:ArrayList<String>? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateRole.responseType
}

/**
* Deletes custom role from project.
*/
@Route(Path="/{version}/membership/roles", Verbs="DELETE")
@Api(Description="Deletes custom role from project.")
open class DeleteRole : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the role to delete, from get_roles.
    */
    @ApiMember(Description="Id of the role to delete, from get_roles.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteRole.responseType
}

/**
* Gets project role details.
*/
@Route(Path="/{version}/membership/roles/{Id}", Verbs="GET")
@Api(Description="Gets project role details.")
open class GetRole : CodeMashRequestBase(), IReturn<GetRoleResponse>
{
    /**
    * Role id from get_roles.
    */
    @ApiMember(Description="Role id from get_roles.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetRoleResponse::class.java }
    override fun getResponseType(): Any? = GetRole.responseType
}

/**
* Gets project roles.
*/
@Route(Path="/{version}/membership/roles", Verbs="GET")
@Api(Description="Gets project roles.")
open class GetRoles : CodeMashRequestBase(), IReturn<GetRolesResponse>
{
    companion object { private val responseType = GetRolesResponse::class.java }
    override fun getResponseType(): Any? = GetRoles.responseType
}

/**
* Updates role policies
*/
@Route(Path="/{version}/membership/roles", Verbs="PATCH")
@Api(Description="Updates role policies")
open class UpdateRolePolicies : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the role to update, from get_roles.
    */
    @ApiMember(Description="Id of the role to update, from get_roles.", IsRequired=true)
    open var id:String? = null

    /**
    * The role's name — required; resend the current name to keep it.
    */
    @ApiMember(Description="The role's name — required; resend the current name to keep it.", IsRequired=true)
    open var roleName:String? = null

    open var description:String? = null
    /**
    * The complete new list of attached policy ids (full replacement), opaque ids from get_policies (e.g. 'pol_3kJ9xJ2mQ0aBcDeFgHiJk') — never invent or guess them.
    */
    @ApiMember(Description="The complete new list of attached policy ids (full replacement), opaque ids from get_policies (e.g. 'pol_3kJ9xJ2mQ0aBcDeFgHiJk') — never invent or guess them.")
    open var policies:ArrayList<String>? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateRolePolicies.responseType
}

/**
* Create a new custom policy for project.
*/
@Route(Path="/{version}/membership/policies", Verbs="POST")
@Api(Description="Create a new custom policy for project.")
open class CreatePolicy : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Display name of the new policy, unique within the project.
    */
    @ApiMember(Description="Display name of the new policy, unique within the project.", IsRequired=true)
    open var policyName:String? = null

    /**
    * Optional human-readable description of what the policy grants.
    */
    @ApiMember(Description="Optional human-readable description of what the policy grants.")
    open var description:String? = null

    /**
    * AWS-IAM-style policy document as a raw JSON string (an object with a permission statement list) matching PolicyDocument.schema.json. Malformed or invalid documents are rejected before any change is made.
    */
    @ApiMember(Description="AWS-IAM-style policy document as a raw JSON string (an object with a permission statement list) matching PolicyDocument.schema.json. Malformed or invalid documents are rejected before any change is made.")
    open var policyDocumentJson:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreatePolicy.responseType
}

/**
* Deletes custom policy from project.
*/
@Route(Path="/{version}/membership/policies", Verbs="DELETE")
@Api(Description="Deletes custom policy from project.")
open class DeletePolicy : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Public policy id, e.g. 'pol_database-read', from get_policies.
    */
    @ApiMember(Description="Public policy id, e.g. 'pol_database-read', from get_policies.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeletePolicy.responseType
}

/**
* Gets project policy details.
*/
@Route(Path="/{version}/membership/policies/{Id}", Verbs="GET")
@Api(Description="Gets project policy details.")
open class GetPolicy : CodeMashRequestBase(), IReturn<GetPolicyResponse>
{
    /**
    * Public policy id, e.g. 'pol_database-read', from get_policies.
    */
    @ApiMember(Description="Public policy id, e.g. 'pol_database-read', from get_policies.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetPolicyResponse::class.java }
    override fun getResponseType(): Any? = GetPolicy.responseType
}

/**
* Gets project policies.
*/
@Route(Path="/{version}/membership/policies", Verbs="GET")
@Api(Description="Gets project policies.")
open class GetPolicies : CodeMashRequestBase(), IReturn<GetPoliciesResponse>
{
    companion object { private val responseType = GetPoliciesResponse::class.java }
    override fun getResponseType(): Any? = GetPolicies.responseType
}

/**
* Updates a custom policy for project.
*/
@Route(Path="/{version}/membership/policies", Verbs="PUT")
@Api(Description="Updates a custom policy for project.")
open class UpdatePolicy : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Public policy id, e.g. 'pol_database-read', from get_policies.
    */
    @ApiMember(Description="Public policy id, e.g. 'pol_database-read', from get_policies.", IsRequired=true)
    open var id:String? = null

    /**
    * The policy's name — required; resend the current name to keep it.
    */
    @ApiMember(Description="The policy's name — required; resend the current name to keep it.", IsRequired=true)
    open var policyName:String? = null

    /**
    * Optional human-readable description of what the policy grants.
    */
    @ApiMember(Description="Optional human-readable description of what the policy grants.")
    open var description:String? = null

    /**
    * AWS-IAM-style policy document as a raw JSON string (an object with a permission statement list) matching PolicyDocument.schema.json — this is a FULL replacement of the policy's current permissions.
    */
    @ApiMember(Description="AWS-IAM-style policy document as a raw JSON string (an object with a permission statement list) matching PolicyDocument.schema.json — this is a FULL replacement of the policy's current permissions.")
    open var policyDocumentJson:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = UpdatePolicy.responseType
}

/**
* Gets the project's passkey authentication settings.
*/
@Route(Path="/{version}/membership/passkey/settings", Verbs="GET")
@Api(Description="Gets the project's passkey authentication settings.")
open class GetPasskeySettings : CodeMashRequestBase(), IReturn<GetPasskeySettingsResponse>
{
    companion object { private val responseType = GetPasskeySettingsResponse::class.java }
    override fun getResponseType(): Any? = GetPasskeySettings.responseType
}

/**
* Saves the project's passkey authentication settings.
*/
@Route(Path="/{version}/membership/passkey/settings", Verbs="POST")
@Api(Description="Saves the project's passkey authentication settings.")
open class SavePasskeySettings : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Whether the email + passkey sign-in flow is enabled for the project.
    */
    @ApiMember(Description="Whether the email + passkey sign-in flow is enabled for the project.")
    open var enabled:Boolean? = null

    /**
    * Email verification code lifetime, in minutes. Allowed range: 3-15.
    */
    @ApiMember(Description="Email verification code lifetime, in minutes. Allowed range: 3-15.")
    open var codeTtlMinutes:Int? = null

    /**
    * Maximum passkeys a single user may register. Allowed range: 1-20.
    */
    @ApiMember(Description="Maximum passkeys a single user may register. Allowed range: 1-20.")
    open var maxCredentialsPerUser:Int? = null

    /**
    * Number of recovery codes generated at signup. Allowed range: 5-20.
    */
    @ApiMember(Description="Number of recovery codes generated at signup. Allowed range: 5-20.")
    open var recoveryCodeCount:Int? = null

    /**
    * Whether recovery codes are generated automatically at signup. Empty = true (generated).
    */
    @ApiMember(Description="Whether recovery codes are generated automatically at signup. Empty = true (generated).")
    open var generateRecoveryCodesAtSignup:Boolean? = null

    /**
    * Accepted authenticator types: 'Any', 'Platform', or 'CrossPlatform'.
    */
    @ApiMember(Description="Accepted authenticator types: 'Any', 'Platform', or 'CrossPlatform'.")
    open var authenticatorAttachment:String? = null

    /**
    * Per-project opt-in for magic-link account recovery (off by default).
    */
    @ApiMember(Description="Per-project opt-in for magic-link account recovery (off by default).")
    open var allowMagicLinkRecovery:Boolean? = null

    /**
    * Absolute refresh-token lifetime, in days. Allowed range: 7-90.
    */
    @ApiMember(Description="Absolute refresh-token lifetime, in days. Allowed range: 7-90.")
    open var refreshTokenTtlDays:Int? = null

    /**
    * Optional explicit WebAuthn RP-ID — a bare DNS host (e.g. 'app.example.com', no scheme/port/path). Leave null/empty to derive it from the project's CORS origins. WARNING: changing this value invalidates every existing passkey on the project — set it once before going live and avoid changing it afterward.
    */
    @ApiMember(Description="Optional explicit WebAuthn RP-ID — a bare DNS host (e.g. 'app.example.com', no scheme/port/path). Leave null/empty to derive it from the project's CORS origins. WARNING: changing this value invalidates every existing passkey on the project — set it once before going live and avoid changing it afterward.")
    open var rpId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SavePasskeySettings.responseType
}

@Route(Path="/{version}/membership/integrations/{Id}", Verbs="DELETE")
open class DeleteMembershipIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Integration id, from get_membership_integrations.
    */
    @ApiMember(Description="Integration id, from get_membership_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteMembershipIntegrationRequest.responseType
}

@Route(Path="/{version}/membership/integrations/{Id}/disable", Verbs="PUT")
open class DisableMembershipIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Integration id, from get_membership_integrations.
    */
    @ApiMember(Description="Integration id, from get_membership_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableMembershipIntegrationRequest.responseType
}

@Route(Path="/{version}/membership/integrations/{Id}/enable", Verbs="PUT")
open class EnableMembershipIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Integration id, from get_membership_integrations.
    */
    @ApiMember(Description="Integration id, from get_membership_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableMembershipIntegrationRequest.responseType
}

@Route(Path="/{version}/membership/integrations/{id}", Verbs="GET")
open class GetMembershipIntegration : CodeMashRequestBase(), IReturn<GetMembershipIntegrationResponse>
{
    /**
    * Integration id, from get_membership_integrations.
    */
    @ApiMember(Description="Integration id, from get_membership_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetMembershipIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetMembershipIntegration.responseType
}

@Route(Path="/{version}/membership/integrations", Verbs="GET")
open class GetMembershipIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetMembershipIntegrationsResponse>
{
    companion object { private val responseType = GetMembershipIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetMembershipIntegrations.responseType
}

@Route(Path="/{version}/membership/integrations", Verbs="POST")
@DataContract
open class SaveMembershipIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:MembershipIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveMembershipIntegration.responseType
}

/**
* Lists the execution identities (project service users) of an environment.
*/
@Route(Path="/{version}/membership/execution-identities", Verbs="GET")
@Api(Description="Lists the execution identities (project service users) of an environment.")
open class GetExecutionIdentitiesRequest : CodeMashRequestBase(), IReturn<GetExecutionIdentitiesResponse>
{
    companion object { private val responseType = GetExecutionIdentitiesResponse::class.java }
    override fun getResponseType(): Any? = GetExecutionIdentitiesRequest.responseType
}

/**
* Creates an execution identity: a project service user with roles, in one call.
*/
@Route(Path="/{version}/membership/execution-identities", Verbs="POST")
@Api(Description="Creates an execution identity: a project service user with roles, in one call.")
open class CreateExecutionIdentityRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Display name of the identity, e.g. 'Orders bot'.
    */
    @ApiMember(Description="Display name of the identity, e.g. 'Orders bot'.", IsRequired=true)
    open var name:String? = null

    /**
    * Roles to give: role ids (pr_…_nr_…) or role names from GET membership/roles.
    */
    @ApiMember(Description="Roles to give: role ids (pr_…_nr_…) or role names from GET membership/roles.")
    open var roleIds:ArrayList<String> = ArrayList<String>()
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateExecutionIdentityRequest.responseType
}

/**
* Gets the project's membership authorization (role-assignment) settings.
*/
@Route(Path="/{version}/membership/authorization", Verbs="GET")
@Api(Description="Gets the project's membership authorization (role-assignment) settings.")
open class GetAuthorizationSettings : CodeMashRequestBase(), IReturn<GetAuthorizationSettingsResponse>
{
    companion object { private val responseType = GetAuthorizationSettingsResponse::class.java }
    override fun getResponseType(): Any? = GetAuthorizationSettings.responseType
}

/**
* Lists the tokens of a membership e-mail template and how each one gets its value.
*/
@Route(Path="/{version}/membership/settings/email-bindings", Verbs="GET")
@Api(Description="Lists the tokens of a membership e-mail template and how each one gets its value.")
open class GetMembershipEmailBindings : CodeMashRequestBase(), IReturn<GetMembershipEmailBindingsResponse>
{
    /**
    * Welcome, Verification, PasswordReset, Invitation, Deactivation, LoginAlert or PasswordChanged.
    */
    @ApiMember(Description="Welcome, Verification, PasswordReset, Invitation, Deactivation, LoginAlert or PasswordChanged.", IsRequired=true)
    open var setting:String? = null

    /**
    * The template to check (tmpl_…). Omit = the template chosen now, else the built-in one.
    */
    @ApiMember(Description="The template to check (tmpl_…). Omit = the template chosen now, else the built-in one.")
    open var templateId:String? = null
    companion object { private val responseType = GetMembershipEmailBindingsResponse::class.java }
    override fun getResponseType(): Any? = GetMembershipEmailBindings.responseType
}

/**
* Updates the project's membership authorization settings.
*/
@Route(Path="/{version}/membership/authorization", Verbs="PUT")
@Api(Description="Updates the project's membership authorization settings.")
open class UpdateAuthorizationSettings : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Single-setting change (dashboard tabs), e.g. 'DefaultRegisterRole' with userRegistersAsRole, or 'PasswordComplexity'. Unknown values are refused. Leave empty to change defaultRoles / allowedRegistrationRoles / allowGuestUsers / guestCleanupPeriodDays — only the fields you send change.
    */
    @ApiMember(Description="Single-setting change (dashboard tabs), e.g. 'DefaultRegisterRole' with userRegistersAsRole, or 'PasswordComplexity'. Unknown values are refused. Leave empty to change defaultRoles / allowedRegistrationRoles / allowGuestUsers / guestCleanupPeriodDays — only the fields you send change.")
    open var setting:String? = null

    /**
    * Role names given to a user who registers without naming roles. Omit = keep; [] = none.
    */
    @ApiMember(Description="Role names given to a user who registers without naming roles. Omit = keep; [] = none.")
    open var defaultRoles:ArrayList<String>? = null

    /**
    * Role names a user may pick when registering. Omit = keep; [] = none.
    */
    @ApiMember(Description="Role names a user may pick when registering. Omit = keep; [] = none.")
    open var allowedRegistrationRoles:ArrayList<String>? = null

    /**
    * Whether guest (anonymous) users may be created. Omit = keep. When sent, guestCleanupPeriodDays is taken with it (null = never clean up).
    */
    @ApiMember(Description="Whether guest (anonymous) users may be created. Omit = keep. When sent, guestCleanupPeriodDays is taken with it (null = never clean up).")
    open var allowGuestUsers:Boolean? = null

    /**
    * Days after which inactive guests are removed; null or 0 = never. Omit both guest fields = keep.
    */
    @ApiMember(Description="Days after which inactive guests are removed; null or 0 = never. Omit both guest fields = keep.")
    open var guestCleanupPeriodDays:Int? = null

    open var userRegistersAsRole:String? = null
    open var guestRegistersAsRole:String? = null
    open var allowedRegisterRoles:ArrayList<String>? = null
    open var needVerification:Boolean? = null
    open var verificationEmailTemplate:String? = null
    open var deactivationEmailTemplate:String? = null
    open var allowInviteUsers:Boolean? = null
    open var allowDeactivateUsers:Boolean? = null
    open var inviteUserEmailTemplate:String? = null
    open var invitationExpiration:Int? = null
    open var emailVerificationExpiration:Int? = null
    open var deactivationExpiration:Int? = null
    open var defaultSubscribeToNews:Boolean? = null
    /**
    * "Email registration": the public register/email route accepts sign-ups. Omit = keep.
    */
    @ApiMember(Description="\"Email registration\": the public register/email route accepts sign-ups. Omit = keep.")
    open var allowEmailRegistration:Boolean? = null

    /**
    * "Invite-only": public sign-up (email and username) is refused; only invitations create users. Omit = keep.
    */
    @ApiMember(Description="\"Invite-only\": public sign-up (email and username) is refused; only invitations create users. Omit = keep.")
    open var inviteOnly:Boolean? = null

    /**
    * "Allow anyone to sign up": grants (true) / revokes (false) membership:register on the project's Guest role. Omit = keep.
    */
    @ApiMember(Description="\"Allow anyone to sign up\": grants (true) / revokes (false) membership:register on the project's Guest role. Omit = keep.")
    open var allowAnyoneToSignUp:Boolean? = null

    /**
    * Setting = 'AllowPasswordReset': true = a reset request sends the e-mail, false = it sends nothing (the answer stays the same).
    */
    @ApiMember(Description="Setting = 'AllowPasswordReset': true = a reset request sends the e-mail, false = it sends nothing (the answer stays the same).")
    open var allowResetPassword:Boolean? = null

    /**
    * Setting = 'PasswordResetTemplate': the project's e-mail template id (tmpl_…); empty = the built-in "Password reset" template.
    */
    @ApiMember(Description="Setting = 'PasswordResetTemplate': the project's e-mail template id (tmpl_…); empty = the built-in \"Password reset\" template.")
    open var resetPasswordEmailTemplate:String? = null

    /**
    * Setting = 'PasswordResetExpiration': how many minutes the reset link works (5–1440); empty = 30.
    */
    @ApiMember(Description="Setting = 'PasswordResetExpiration': how many minutes the reset link works (5–1440); empty = 30.")
    open var resetPasswordTokenExpiration:Int? = null

    /**
    * Setting = 'PasswordResetCallback': your own "choose a new password" page (https://…, http only for localhost); the link is it + #token=…. Empty = the portal page.
    */
    @ApiMember(Description="Setting = 'PasswordResetCallback': your own \"choose a new password\" page (https://…, http only for localhost); the link is it + #token=…. Empty = the portal page.")
    open var resetPasswordCallback:String? = null

    /**
    * Setting = 'RequireEmailVerification': true = a password sign-in is refused (CM-ERRORS-MEMBERSHIP-USERS-052) until the user opened the verification link. Needs verification e-mails on ('AllowUserVerification'). Default false.
    */
    @ApiMember(Description="Setting = 'RequireEmailVerification': true = a password sign-in is refused (CM-ERRORS-MEMBERSHIP-USERS-052) until the user opened the verification link. Needs verification e-mails on ('AllowUserVerification'). Default false.")
    open var requireEmailVerification:Boolean? = null

    /**
    * Setting = 'RequireSignInEmailCode': true = every password sign-in of this project's users also needs a 6-digit code sent to the login's e-mail address. The first sign-in call answers 401 CM-ERRORS-MEMBERSHIP-USERS-055 (meta.method = EmailCode, meta.sentTo); the second sends the same password plus meta.signInCode. Needs an e-mail integration. A login with no e-mail address is not asked. Default false.
    */
    @ApiMember(Description="Setting = 'RequireSignInEmailCode': true = every password sign-in of this project's users also needs a 6-digit code sent to the login's e-mail address. The first sign-in call answers 401 CM-ERRORS-MEMBERSHIP-USERS-055 (meta.method = EmailCode, meta.sentTo); the second sends the same password plus meta.signInCode. Needs an e-mail integration. A login with no e-mail address is not asked. Default false.")
    open var requireSignInEmailCode:Boolean? = null

    /**
    * Setting = 'UserVerificationCallback': your app's "confirm your e-mail" page (https://…, http only for localhost); the link is it + #token=…, and the page confirms the token. Empty = the admin portal page.
    */
    @ApiMember(Description="Setting = 'UserVerificationCallback': your app's \"confirm your e-mail\" page (https://…, http only for localhost); the link is it + #token=…, and the page confirms the token. Empty = the admin portal page.")
    open var verificationCallback:String? = null

    /**
    * Setting = 'RegistrationTemplate': the welcome e-mail template id (tmpl_…) of this environment; empty = no welcome e-mail in this environment (a sign-up trigger may send it instead).
    */
    @ApiMember(Description="Setting = 'RegistrationTemplate': the welcome e-mail template id (tmpl_…) of this environment; empty = no welcome e-mail in this environment (a sign-up trigger may send it instead).")
    open var welcomeEmailTemplate:String? = null

    /**
    * Setting = 'AllowPasswordChangedEmail': true = a password change or a finished reset sends the "Your password was changed" security e-mail (the default), false = it sends nothing.
    */
    @ApiMember(Description="Setting = 'AllowPasswordChangedEmail': true = a password change or a finished reset sends the \"Your password was changed\" security e-mail (the default), false = it sends nothing.")
    open var allowPasswordChangedEmail:Boolean? = null

    /**
    * Setting = 'PasswordChangedTemplate': the "Password changed" e-mail template id (tmpl_…) of this environment; empty = the built-in "Password changed" template.
    */
    @ApiMember(Description="Setting = 'PasswordChangedTemplate': the \"Password changed\" e-mail template id (tmpl_…) of this environment; empty = the built-in \"Password changed\" template.")
    open var passwordChangedEmailTemplate:String? = null

    /**
    * With a template setting (RegistrationTemplate, PasswordResetTemplate, UserInvitationTemplate, UserVerificationTemplate, UserDeactivationTemplate, PasswordChangedTemplate) or Setting = 'EmailBindings': the values of the template's tokens Norbix does not fill (GET membership/settings/email-bindings lists them). Omit = keep the stored ones; the save is refused while a token has no value.
    */
    @ApiMember(Description="With a template setting (RegistrationTemplate, PasswordResetTemplate, UserInvitationTemplate, UserVerificationTemplate, UserDeactivationTemplate, PasswordChangedTemplate) or Setting = 'EmailBindings': the values of the template's tokens Norbix does not fill (GET membership/settings/email-bindings lists them). Omit = keep the stored ones; the save is refused while a token has no value.")
    open var bindings:ArrayList<MembershipTokenBindingDto>? = null

    /**
    * Setting = 'EmailBindings': which e-mail the bindings are for (Welcome, Verification, PasswordReset, Invitation, Deactivation, LoginAlert, PasswordChanged).
    */
    @ApiMember(Description="Setting = 'EmailBindings': which e-mail the bindings are for (Welcome, Verification, PasswordReset, Invitation, Deactivation, LoginAlert, PasswordChanged).")
    open var bindingsEvent:String? = null

    open var minLength:Int? = null
    open var maxLength:Int? = null
    open var minNumbers:Int? = null
    open var maxNumbers:Int? = null
    open var minUpper:Int? = null
    open var maxUpper:Int? = null
    open var minLower:Int? = null
    open var maxLower:Int? = null
    open var minSpecial:Int? = null
    open var maxSpecial:Int? = null
    open var allowedSpecial:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateAuthorizationSettings.responseType
}

/**
* Updates the project's membership password complexity policy.
*/
@Route(Path="/{version}/membership/authorization/password-complexity", Verbs="PUT")
@Api(Description="Updates the project's membership password complexity policy.")
open class UpdatePasswordComplexity : CodeMashRequestBase(), IReturn<UpdatePasswordComplexityResponse>
{
    /**
    * Minimum password length. Default 6 — the rule a project uses when it stores none.
    */
    @ApiMember(Description="Minimum password length. Default 6 — the rule a project uses when it stores none.")
    open var minLength:Int? = null

    /**
    * Maximum password length, if capped.
    */
    @ApiMember(Description="Maximum password length, if capped.")
    open var maxLength:Int? = null

    /**
    * Minimum number of numeric characters required.
    */
    @ApiMember(Description="Minimum number of numeric characters required.")
    open var minNumbers:Int? = null

    /**
    * Maximum number of numeric characters allowed.
    */
    @ApiMember(Description="Maximum number of numeric characters allowed.")
    open var maxNumbers:Int? = null

    /**
    * Minimum number of uppercase characters required.
    */
    @ApiMember(Description="Minimum number of uppercase characters required.")
    open var minUpper:Int? = null

    /**
    * Maximum number of uppercase characters allowed.
    */
    @ApiMember(Description="Maximum number of uppercase characters allowed.")
    open var maxUpper:Int? = null

    /**
    * Minimum number of lowercase characters required.
    */
    @ApiMember(Description="Minimum number of lowercase characters required.")
    open var minLower:Int? = null

    /**
    * Maximum number of lowercase characters allowed.
    */
    @ApiMember(Description="Maximum number of lowercase characters allowed.")
    open var maxLower:Int? = null

    /**
    * Minimum number of special characters required.
    */
    @ApiMember(Description="Minimum number of special characters required.")
    open var minSpecial:Int? = null

    /**
    * Maximum number of special characters allowed.
    */
    @ApiMember(Description="Maximum number of special characters allowed.")
    open var maxSpecial:Int? = null

    /**
    * The set of characters counted as 'special', if restricted.
    */
    @ApiMember(Description="The set of characters counted as 'special', if restricted.")
    open var allowedSpecial:String? = null
    companion object { private val responseType = UpdatePasswordComplexityResponse::class.java }
    override fun getResponseType(): Any? = UpdatePasswordComplexity.responseType
}

/**
* Replaces the app return addresses a social sign-in may come back to.
*/
@Route(Path="/{version}/membership/authentication/app-return-urls", Verbs="PUT")
@Api(Description="Replaces the app return addresses a social sign-in may come back to.")
open class UpdateAppReturnUrls : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The complete new list, e.g. ["myapp://auth/callback"]. Exact match; whatever is not in the list stops being allowed.
    */
    @ApiMember(Description="The complete new list, e.g. [\"myapp://auth/callback\"]. Exact match; whatever is not in the list stops being allowed.")
    open var urls:ArrayList<String> = ArrayList<String>()
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateAppReturnUrls.responseType
}

/**
* Gets the project's configured membership authentication sign-in flows.
*/
@Route(Path="/{version}/membership/authentication", Verbs="GET")
@Api(Description="Gets the project's configured membership authentication sign-in flows.")
open class GetAuthenticationSettings : CodeMashRequestBase(), IReturn<GetAuthenticationSettingsResponse>
{
    companion object { private val responseType = GetAuthenticationSettingsResponse::class.java }
    override fun getResponseType(): Any? = GetAuthenticationSettings.responseType
}

/**
* Updates the project's membership authentication preferences.
*/
@Route(Path="/{version}/membership/authentication", Verbs="PUT")
@Api(Description="Updates the project's membership authentication preferences.")
open class UpdateAuthenticationSettings : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Whether end users may sign in with a username in addition to email.
    */
    @ApiMember(Description="Whether end users may sign in with a username in addition to email.")
    open var allowUsernames:Boolean? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateAuthenticationSettings.responseType
}

/**
* Delete database trigger
*/
@Route(Path="/{version}/database/schemas/triggers/{triggerId}", Verbs="DELETE")
@Api(Description="Delete database trigger")
@DataContract
open class DeleteSchemaTrigger : DeleteTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteSchemaTrigger.responseType
}

/**
* Disable database trigger
*/
@Route(Path="/{version}/database/schemas/triggers/{triggerId}/disable", Verbs="PATCH")
@Api(Description="Disable database trigger")
@DataContract
open class DisableSchemaTrigger : DisableTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableSchemaTrigger.responseType
}

/**
* Enable database trigger
*/
@Route(Path="/{version}/database/schemas/triggers/{triggerId}/enable", Verbs="PATCH")
@Api(Description="Enable database trigger")
@DataContract
open class EnableSchemaTrigger : EnableTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableSchemaTrigger.responseType
}

/**
* Gets database trigger by specified Id
*/
@Route(Path="/{version}/database/schemas/triggers/{id}", Verbs="GET")
@Api(Description="Gets database trigger by specified Id")
open class GetSchemaTrigger : GetTrigger(), IReturn<GetSchemaTriggerResponse>
{
    companion object { private val responseType = GetSchemaTriggerResponse::class.java }
    override fun getResponseType(): Any? = GetSchemaTrigger.responseType
}

/**
* Gets database triggers
*/
@Route(Path="/{version}/database/schemas/triggers", Verbs="GET")
@Api(Description="Gets database triggers")
open class GetSchemaTriggers : GetTriggers(), IReturn<GetSchemaTriggersResponse>
{
    companion object { private val responseType = GetSchemaTriggersResponse::class.java }
    override fun getResponseType(): Any? = GetSchemaTriggers.responseType
}

@Route(Path="/{version}/database/schemas/triggers", Verbs="POST")
@DataContract
open class SaveSchemaTrigger : SaveTrigger(), IReturn<IdResponse>
{
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveSchemaTrigger.responseType
}

/**
* Delete database taxonomy
*/
@Route(Path="/{version}/database/taxonomies/{Id}", Verbs="DELETE")
@Api(Description="Delete database taxonomy")
open class DeleteDatabaseTaxonomyRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Taxonomy id to delete, from get_database_taxonomies.
    */
    @ApiMember(Description="Taxonomy id to delete, from get_database_taxonomies.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteDatabaseTaxonomyRequest.responseType
}

/**
* Gets database taxonomy by id
*/
@Route(Path="/{version}/database/taxonomies/{id}", Verbs="GET")
@Api(Description="Gets database taxonomy by id")
open class GetDatabaseTaxonomy : CodeMashRequestBase(), IReturn<GetDatabaseTaxonomyResponse>
{
    /**
    * Taxonomy id from get_database_taxonomies.
    */
    @ApiMember(Description="Taxonomy id from get_database_taxonomies.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetDatabaseTaxonomyResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseTaxonomy.responseType
}

/**
* Gets database taxonomies
*/
@Route(Path="/{version}/database/taxonomies", Verbs="GET")
@Api(Description="Gets database taxonomies")
open class GetDatabaseTaxonomies : CodeMashListPaginationRequestBase(), IReturn<GetDatabaseTaxonomiesResponse>
{
    open var pagingArgs:PagingArgs? = null
    companion object { private val responseType = GetDatabaseTaxonomiesResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseTaxonomies.responseType
}

/**
* Returns the single-parent taxonomy structure tree
*/
@Route(Path="/{version}/database/taxonomies/tree", Verbs="GET")
@Api(Description="Returns the single-parent taxonomy structure tree")
@DataContract
open class GetDatabaseTaxonomyTreeRequest : CodeMashRequestBase(), IReturn<GetDatabaseTaxonomyTreeResponse>
{
    /**
    * Set true to keep name / description as stored even when Accept-Language is sent (editors). The full translations are always in names / descriptions.
    */
    @DataMember
    @ApiMember(Description="Set true to keep name / description as stored even when Accept-Language is sent (editors). The full translations are always in names / descriptions.")
    open var allLanguages:Boolean? = null

    /**
    * When true, each taxonomy node also carries its own term tree (heavier response).
    */
    @DataMember
    @ApiMember(Description="When true, each taxonomy node also carries its own term tree (heavier response).")
    open var includeTerms:Boolean? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetDatabaseTaxonomyTreeResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseTaxonomyTreeRequest.responseType
}

/**
* Creates or updates a database taxonomy
*/
@Route(Path="/{version}/database/taxonomies", Verbs="POST")
@Api(Description="Creates or updates a database taxonomy")
@DataContract
open class SaveDatabaseTaxonomyRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Empty to create a new taxonomy; set to an existing taxonomy id (from get_database_taxonomies) to update it. An update replaces the whole taxonomy: send every field you want to keep (parentId, dependencies, description, schemas).
    */
    @DataMember
    @ApiMember(Description="Empty to create a new taxonomy; set to an existing taxonomy id (from get_database_taxonomies) to update it. An update replaces the whole taxonomy: send every field you want to keep (parentId, dependencies, description, schemas).")
    open var viewId:String? = null

    /**
    * Human-entered taxonomy title (e.g. "Countries"); a slug is derived server-side.
    */
    @DataMember
    @ApiMember(Description="Human-entered taxonomy title (e.g. \"Countries\"); a slug is derived server-side.", IsRequired=true)
    open var taxonomyName:String? = null

    /**
    * Optional free-text description of the taxonomy.
    */
    @DataMember
    @ApiMember(Description="Optional free-text description of the taxonomy.")
    open var description:String? = null

    /**
    * Optional raw JSON string (Norbix data meta-schema) describing custom meta fields for terms in this taxonomy. Omit to leave the taxonomy structural-only.
    */
    @DataMember
    @ApiMember(Description="Optional raw JSON string (Norbix data meta-schema) describing custom meta fields for terms in this taxonomy. Omit to leave the taxonomy structural-only.")
    open var termsMetaDataSchema:String? = null

    /**
    * Optional raw JSON string (Norbix UI/visual meta-schema) describing the term meta edit form.
    */
    @DataMember
    @ApiMember(Description="Optional raw JSON string (Norbix UI/visual meta-schema) describing the term meta edit form.")
    open var termsMetaVisualSchema:String? = null

    /**
    * Optional parent taxonomy id. The child taxonomy points to its parent — e.g. set the Countries taxonomy's parentId to the Regions taxonomy id so each country term can be parented by a region term. Omit for a root taxonomy.
    */
    @DataMember
    @ApiMember(Description="Optional parent taxonomy id. The child taxonomy points to its parent — e.g. set the Countries taxonomy's parentId to the Regions taxonomy id so each country term can be parented by a region term. Omit for a root taxonomy.")
    open var parentId:String? = null

    /**
    * Optional list of other taxonomy ids this taxonomy depends on for multi-parent terms. Omit for a self-contained taxonomy.
    */
    @DataMember
    @ApiMember(Description="Optional list of other taxonomy ids this taxonomy depends on for multi-parent terms. Omit for a self-contained taxonomy.")
    open var dependencies:ArrayList<String>? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveDatabaseTaxonomyRequest.responseType
}

/**
* Delete a single term from a taxonomy by id
*/
@Route(Path="/{version}/database/taxonomies/{TaxonomyId}/terms/{Id}", Verbs="DELETE")
@Api(Description="Delete a single term from a taxonomy by id")
@DataContract
open class DeleteDatabaseTaxonomyTermRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Taxonomy id that owns the term, from get_database_taxonomies — or the taxonomy name (slug or title).
    */
    @DataMember
    @ApiMember(Description="Taxonomy id that owns the term, from get_database_taxonomies — or the taxonomy name (slug or title).", IsRequired=true)
    open var taxonomyId:String? = null

    /**
    * Term id to delete, from get_database_taxonomy_term_tree.
    */
    @DataMember
    @ApiMember(Description="Term id to delete, from get_database_taxonomy_term_tree.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteDatabaseTaxonomyTermRequest.responseType
}

/**
* Delete many terms in a taxonomy matching the given filter
*/
@Route(Path="/{version}/database/taxonomies/{TaxonomyId}/terms/many", Verbs="DELETE")
@Api(Description="Delete many terms in a taxonomy matching the given filter")
@DataContract
open class DeleteManyDatabaseTaxonomyTermsRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Taxonomy id whose terms to delete, from get_database_taxonomies — or the taxonomy name (slug or title).
    */
    @DataMember
    @ApiMember(Description="Taxonomy id whose terms to delete, from get_database_taxonomies — or the taxonomy name (slug or title).", IsRequired=true)
    open var taxonomyId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * MongoDB extended-JSON match filter (a raw JSON object, e.g. {"active":false}) selecting which terms to delete. Automatically ANDed server-side with the taxonomyId, so it cannot affect other taxonomies.
    */
    @DataMember
    @ApiMember(Description="MongoDB extended-JSON match filter (a raw JSON object, e.g. {\"active\":false}) selecting which terms to delete. Automatically ANDed server-side with the taxonomyId, so it cannot affect other taxonomies.", IsRequired=true)
    open var filter:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteManyDatabaseTaxonomyTermsRequest.responseType
}

/**
* Get a single term from a taxonomy by id
*/
@Route(Path="/{version}/database/taxonomies/{TaxonomyId}/terms/{Id}", Verbs="GET")
@Api(Description="Get a single term from a taxonomy by id")
@DataContract
open class GetDatabaseTaxonomyTermRequest : CodeMashRequestBase(), IReturn<GetDatabaseTaxonomyTermResponse>
{
    /**
    * Set true to keep name / description as stored even when Accept-Language is sent (editors). The full translations are always in names / descriptions.
    */
    @DataMember
    @ApiMember(Description="Set true to keep name / description as stored even when Accept-Language is sent (editors). The full translations are always in names / descriptions.")
    open var allLanguages:Boolean? = null

    /**
    * Taxonomy id from get_database_taxonomies — or the taxonomy name (slug or title).
    */
    @DataMember
    @ApiMember(Description="Taxonomy id from get_database_taxonomies — or the taxonomy name (slug or title).", IsRequired=true)
    open var taxonomyId:String? = null

    /**
    * Term id from get_database_taxonomy_term_tree.
    */
    @DataMember
    @ApiMember(Description="Term id from get_database_taxonomy_term_tree.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetDatabaseTaxonomyTermResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseTaxonomyTermRequest.responseType
}

/**
* Returns a merged term tree across a taxonomy and its child taxonomies
*/
@Route(Path="/{version}/database/taxonomies/{TaxonomyName}/merged-tree", Verbs="GET")
@Api(Description="Returns a merged term tree across a taxonomy and its child taxonomies")
@DataContract
open class GetDatabaseMergedTermTreeRequest : CodeMashRequestBase(), IReturn<GetDatabaseMergedTermTreeResponse>
{
    /**
    * Set true to keep name / description as stored even when Accept-Language is sent (editors). The full translations are always in names / descriptions.
    */
    @DataMember
    @ApiMember(Description="Set true to keep name / description as stored even when Accept-Language is sent (editors). The full translations are always in names / descriptions.")
    open var allLanguages:Boolean? = null

    /**
    * Root taxonomy slug/name or id, txn_… (from get_database_taxonomies). Its terms are the roots; child-taxonomy terms nest under them.
    */
    @DataMember
    @ApiMember(Description="Root taxonomy slug/name or id, txn_… (from get_database_taxonomies). Its terms are the roots; child-taxonomy terms nest under them.", IsRequired=true)
    open var taxonomyName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetDatabaseMergedTermTreeResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseMergedTermTreeRequest.responseType
}

/**
* Returns the whole term tree of a taxonomy (or a sub-tree) in one call
*/
@Route(Path="/{version}/database/taxonomies/{TaxonomyName}/terms/tree", Verbs="GET")
@Api(Description="Returns the whole term tree of a taxonomy (or a sub-tree) in one call")
@DataContract
open class GetDatabaseTaxonomyTermTreeRequest : CodeMashRequestBase(), IReturn<GetDatabaseTaxonomyTermTreeResponse>
{
    /**
    * Set true to keep name / description as stored even when Accept-Language is sent (editors). The full translations are always in names / descriptions.
    */
    @DataMember
    @ApiMember(Description="Set true to keep name / description as stored even when Accept-Language is sent (editors). The full translations are always in names / descriptions.")
    open var allLanguages:Boolean? = null

    /**
    * Taxonomy slug/name (or its id, txn_…) to fetch the term tree for, from get_database_taxonomies.
    */
    @DataMember
    @ApiMember(Description="Taxonomy slug/name (or its id, txn_…) to fetch the term tree for, from get_database_taxonomies.", IsRequired=true)
    open var taxonomyName:String? = null

    /**
    * Optional term id to root the returned tree at a sub-tree instead of the whole taxonomy.
    */
    @DataMember
    @ApiMember(Description="Optional term id to root the returned tree at a sub-tree instead of the whole taxonomy.")
    open var rootTermId:String? = null

    /**
    * Optional maximum depth to return below the root.
    */
    @DataMember
    @ApiMember(DataType="integer", Description="Optional maximum depth to return below the root.")
    open var depth:Int? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetDatabaseTaxonomyTermTreeResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseTaxonomyTermTreeRequest.responseType
}

/**
* Insert a single term into a taxonomy
*/
@Route(Path="/{version}/database/taxonomies/{TaxonomyId}/terms", Verbs="POST")
@Api(Description="Insert a single term into a taxonomy")
@DataContract
open class SaveDatabaseTaxonomyTermRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Taxonomy id to insert the term into, from get_database_taxonomies — or the taxonomy name (slug or title).
    */
    @DataMember
    @ApiMember(Description="Taxonomy id to insert the term into, from get_database_taxonomies — or the taxonomy name (slug or title).", IsRequired=true)
    open var taxonomyId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The term to insert, as a MongoDB extended-JSON document string (a raw JSON object). Supported term fields: name (string, or a {lang:value} map — required); description; slug (optional — the URL-safe name, unique inside the taxonomy; derived from name when omitted, e.g. 'France' → 'france', with a -2, -3… suffix when another term of the taxonomy already has that derived slug; an explicit slug another term has is refused, CM-ERRORS-TAXONOMIES-012); order (integer sort position, lower shows first — omit for unordered); parentId (id of the single parent term); multiParents ("additional categories": array of {taxonomyId, parentId}). The server stamps taxonomyId/taxonomyName automatically — do not include them. Example: {"name":"France","order":1}.
    */
    @DataMember
    @ApiMember(Description="The term to insert, as a MongoDB extended-JSON document string (a raw JSON object). Supported term fields: name (string, or a {lang:value} map — required); description; slug (optional — the URL-safe name, unique inside the taxonomy; derived from name when omitted, e.g. 'France' → 'france', with a -2, -3… suffix when another term of the taxonomy already has that derived slug; an explicit slug another term has is refused, CM-ERRORS-TAXONOMIES-012); order (integer sort position, lower shows first — omit for unordered); parentId (id of the single parent term); multiParents (\"additional categories\": array of {taxonomyId, parentId}). The server stamps taxonomyId/taxonomyName automatically — do not include them. Example: {\"name\":\"France\",\"order\":1}.", IsRequired=true)
    open var document:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveDatabaseTaxonomyTermRequest.responseType
}

/**
* Update a single term in a taxonomy by id
*/
@Route(Path="/{version}/database/taxonomies/{TaxonomyId}/terms/{Id}", Verbs="PUT")
@Api(Description="Update a single term in a taxonomy by id")
@DataContract
open class UpdateDatabaseTaxonomyTermRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Taxonomy id that owns the term, from get_database_taxonomies — or the taxonomy name (slug or title).
    */
    @DataMember
    @ApiMember(Description="Taxonomy id that owns the term, from get_database_taxonomies — or the taxonomy name (slug or title).", IsRequired=true)
    open var taxonomyId:String? = null

    /**
    * Term id to update, from get_database_taxonomy_term_tree.
    */
    @DataMember
    @ApiMember(Description="Term id to update, from get_database_taxonomy_term_tree.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Partial update document as MongoDB extended-JSON (a raw JSON object of fields to change), applied with $set — only the given fields change. Updatable term fields: name (string or {lang:value} map — a new name re-derives the slug unless 'slug' is sent too; a derived slug another term has gets a -2, -3… suffix); slug (optional — set explicitly, unique inside the taxonomy, CM-ERRORS-TAXONOMIES-012 when another term has it); description; order (integer sort position, lower shows first — use this to numerate/rank terms; set null to clear); parentId (single parent term id — a term from THIS taxonomy's parent taxonomy; e.g. link a country to its region by setting the country term's parentId to the region term id); multiParents ("additional categories": array of {taxonomyId, parentId}). Example to rank a term: {"order":1}.
    */
    @DataMember
    @ApiMember(Description="Partial update document as MongoDB extended-JSON (a raw JSON object of fields to change), applied with $set — only the given fields change. Updatable term fields: name (string or {lang:value} map — a new name re-derives the slug unless 'slug' is sent too; a derived slug another term has gets a -2, -3… suffix); slug (optional — set explicitly, unique inside the taxonomy, CM-ERRORS-TAXONOMIES-012 when another term has it); description; order (integer sort position, lower shows first — use this to numerate/rank terms; set null to clear); parentId (single parent term id — a term from THIS taxonomy's parent taxonomy; e.g. link a country to its region by setting the country term's parentId to the region term id); multiParents (\"additional categories\": array of {taxonomyId, parentId}). Example to rank a term: {\"order\":1}.", IsRequired=true)
    open var update:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateDatabaseTaxonomyTermRequest.responseType
}

/**
* Creates every collection and taxonomy of a compiled IF bundle, linked and published
*/
@Route(Path="/{version}/database/schemas/apply-bundle", Verbs="POST")
@Api(Description="Creates every collection and taxonomy of a compiled IF bundle, linked and published")
@DataContract
open class ApplyDatabaseSchemaBundleRequest : CodeMashRequestBase(), IReturn<ApplyDatabaseSchemaBundleResponse>
{
    /**
    * Comma-separated catalog entity ids to create from the reviewed catalog (e.g. "blog_posts,comments"). The usual input.
    */
    @DataMember
    @ApiMember(Description="Comma-separated catalog entity ids to create from the reviewed catalog (e.g. \"blog_posts,comments\"). The usual input.")
    open var entities:String? = null

    /**
    * Only for entities the catalog lacks: one IF entity object or an array of IF objects (JSON string). May also hold catalog refs with add_fields / remove_fields.
    */
    @DataMember
    @ApiMember(Description="Only for entities the catalog lacks: one IF entity object or an array of IF objects (JSON string). May also hold catalog refs with add_fields / remove_fields.")
    open var bundleJson:String? = null

    /**
    * Field tier to compile: minimal | standard (default) | extended.
    */
    @DataMember
    @ApiMember(Description="Field tier to compile: minimal | standard (default) | extended.")
    open var tier:String? = null

    /**
    * true = mark free-text fields (title, body, excerpt …) translatable for multilingual content. Default false.
    */
    @DataMember
    @ApiMember(Description="true = mark free-text fields (title, body, excerpt …) translatable for multilingual content. Default false.")
    open var translatable:Boolean? = null

    /**
    * false = leave every collection as a draft instead of publishing v1. Empty = true (publish v1).
    */
    @DataMember
    @ApiMember(Description="false = leave every collection as a draft instead of publishing v1. Empty = true (publish v1).")
    open var publish:Boolean? = null
    companion object { private val responseType = ApplyDatabaseSchemaBundleResponse::class.java }
    override fun getResponseType(): Any? = ApplyDatabaseSchemaBundleRequest.responseType
}

/**
* Delete database schema (collection)
*/
@Route(Path="/{version}/database/schemas/{Id}", Verbs="DELETE")
@Api(Description="Delete database schema (collection)")
open class DeleteDatabaseSchemaRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Schema id to delete, from get_database_schemas.
    */
    @ApiMember(Description="Schema id to delete, from get_database_schemas.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteDatabaseSchemaRequest.responseType
}

/**
* Discards the working-copy draft of a database schema without publishing
*/
@Route(Path="/{version}/database/schemas/{Id}/draft", Verbs="DELETE")
@Api(Description="Discards the working-copy draft of a database schema without publishing")
@DataContract
open class DiscardDatabaseSchemaDraftRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Schema id whose draft to discard, from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id whose draft to discard, from get_database_schemas.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DiscardDatabaseSchemaDraftRequest.responseType
}

/**
* List the endUserOwnRecords switch of every schema (and turn it on for named schemas)
*/
@Route(Path="/{version}/database/schemas/end-user-own-records", Verbs="POST")
@Api(Description="List the endUserOwnRecords switch of every schema (and turn it on for named schemas)")
open class EndUserOwnRecordsReportRequest : CodeMashRequestBase(), IReturn<EndUserOwnRecordsReportResponse>
{
    /**
    * True = only list. False = turn the switch on for the schemas in 'enable'. Empty = true (only list).
    */
    @ApiMember(Description="True = only list. False = turn the switch on for the schemas in 'enable'. Empty = true (only list).")
    open var dryRun:Boolean? = null

    /**
    * Schema names to turn the switch ON for (only with dryRun:false). Empty = change nothing.
    */
    @ApiMember(Description="Schema names to turn the switch ON for (only with dryRun:false). Empty = change nothing.")
    open var enable:ArrayList<String> = ArrayList<String>()
    companion object { private val responseType = EndUserOwnRecordsReportResponse::class.java }
    override fun getResponseType(): Any? = EndUserOwnRecordsReportRequest.responseType
}

/**
* Gets database schema by id
*/
@Route(Path="/{version}/database/schemas/{id}", Verbs="GET")
@Api(Description="Gets database schema by id")
@DataContract
open class GetDatabaseSchema : CodeMashRequestBase(), IReturn<GetDatabaseSchemaResponse>
{
    /**
    * Schema id from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id from get_database_schemas.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional published version number to pin; omit for the latest published version.
    */
    @DataMember(Name="version")
    @SerializedName("version")
    @ApiMember(DataType="integer", Description="Optional published version number to pin; omit for the latest published version.", Name="version", ParameterType="query")
    open var schemaVersion:Int? = null
    companion object { private val responseType = GetDatabaseSchemaResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseSchema.responseType
}

/**
* Gets database schemas (collections)
*/
@Route(Path="/{version}/database/schemas", Verbs="GET")
@Api(Description="Gets database schemas (collections)")
open class GetDatabaseSchemas : CodeMashListPaginationRequestBase(), IReturn<GetDatabaseSchemasResponse>
{
    open var pagingArgs:PagingArgs? = null
    companion object { private val responseType = GetDatabaseSchemasResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseSchemas.responseType
}

/**
* Gets the current draft of a database schema
*/
@Route(Path="/{version}/database/schemas/{Id}/draft", Verbs="GET")
@Api(Description="Gets the current draft of a database schema")
@DataContract
open class GetDatabaseSchemaDraft : CodeMashRequestBase(), IReturn<GetDatabaseSchemaDraftResponse>
{
    /**
    * Schema id from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id from get_database_schemas.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetDatabaseSchemaDraftResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseSchemaDraft.responseType
}

/**
* Gets the Norbix index status of a database schema
*/
@Route(Path="/{version}/database/schemas/{Id}/index-status", Verbs="GET")
@Api(Description="Gets the Norbix index status of a database schema")
@DataContract
open class GetDatabaseSchemaIndexStatus : CodeMashRequestBase(), IReturn<GetDatabaseSchemaIndexStatusResponse>
{
    /**
    * Schema id from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id from get_database_schemas.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetDatabaseSchemaIndexStatusResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseSchemaIndexStatus.responseType
}

/**
* Gets database schema records-list display settings
*/
@Route(Path="/{version}/database/schemas/{Id}/list-settings", Verbs="GET")
@Api(Description="Gets database schema records-list display settings")
@DataContract
open class GetDatabaseSchemaListSettings : CodeMashRequestBase(), IReturn<GetDatabaseSchemaListSettingsResponse>
{
    /**
    * Schema id from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id from get_database_schemas.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetDatabaseSchemaListSettingsResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseSchemaListSettings.responseType
}

/**
* Structural diff between two published versions of a database schema
*/
@Route(Path="/{version}/database/schemas/{Id}/versions/diff", Verbs="GET")
@Api(Description="Structural diff between two published versions of a database schema")
@DataContract
open class GetDatabaseSchemaVersionDiff : CodeMashRequestBase(), IReturn<GetDatabaseSchemaVersionDiffResponse>
{
    /**
    * Schema id from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id from get_database_schemas.", IsRequired=true)
    open var id:String? = null

    /**
    * Earlier published version number to diff from. Get valid values from get_database_schema_versions.
    */
    @DataMember
    @ApiMember(DataType="integer", Description="Earlier published version number to diff from. Get valid values from get_database_schema_versions.", IsRequired=true)
    open var fromVersion:Int? = null

    /**
    * Later published version number to diff to. Get valid values from get_database_schema_versions.
    */
    @DataMember
    @ApiMember(DataType="integer", Description="Later published version number to diff to. Get valid values from get_database_schema_versions.", IsRequired=true)
    open var toVersion:Int? = null
    companion object { private val responseType = GetDatabaseSchemaVersionDiffResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseSchemaVersionDiff.responseType
}

/**
* Lists published version summaries for a database schema
*/
@Route(Path="/{version}/database/schemas/{Id}/versions", Verbs="GET")
@Api(Description="Lists published version summaries for a database schema")
@DataContract
open class GetDatabaseSchemaVersions : CodeMashRequestBase(), IReturn<GetDatabaseSchemaVersionsResponse>
{
    /**
    * Schema id from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id from get_database_schemas.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetDatabaseSchemaVersionsResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseSchemaVersions.responseType
}

@Route(Path="/{version}/database/schemas/{Id}/publish", Verbs="POST")
@DataContract
open class PublishDatabaseSchemaRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var confirmed:Boolean? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = PublishDatabaseSchemaRequest.responseType
}

/**
* Renames a database schema (collection)
*/
@Route(Path="/{version}/database/schemas/{Id}/rename", Verbs="PUT")
@Api(Description="Renames a database schema (collection)")
@DataContract
open class RenameDatabaseSchemaRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Schema id to rename, from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id to rename, from get_database_schemas.", IsRequired=true)
    open var id:String? = null

    /**
    * New human-entered title (e.g. "Company Employees"); the slug is derived server-side.
    */
    @DataMember
    @ApiMember(Description="New human-entered title (e.g. \"Company Employees\"); the slug is derived server-side.", IsRequired=true)
    open var title:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = RenameDatabaseSchemaRequest.responseType
}

@Route(Path="/{version}/database/schemas", Verbs="POST")
@DataContract
open class SaveDatabaseSchemaRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Empty to create a new schema; set to an existing schema id (from get_database_schemas) to update its draft.
    */
    @DataMember
    @ApiMember(Description="Empty to create a new schema; set to an existing schema id (from get_database_schemas) to update its draft.")
    open var viewId:String? = null

    /**
    * Human-entered schema title (e.g. "Company Employees"); a slug is derived server-side.
    */
    @DataMember
    @ApiMember(Description="Human-entered schema title (e.g. \"Company Employees\"); a slug is derived server-side.", IsRequired=true)
    open var schemaName:String? = null

    /**
    * Raw JSON string matching the Norbix data meta-schema (https://norbix.ai/schemas/meta/v1.json). When unsure of the shape, read an existing schema with get_database_schema first.
    */
    @DataMember
    @ApiMember(Description="Raw JSON string matching the Norbix data meta-schema (https://norbix.ai/schemas/meta/v1.json). When unsure of the shape, read an existing schema with get_database_schema first.")
    open var dataSchema:String? = null

    /**
    * OPTIONAL raw JSON string matching the Norbix UI/visual meta-schema (https://norbix.ai/schemas/ui/v1.json), describing the record form layout. If omitted or invalid, the backend auto-generates a flat-list form from the data schema; provide it to control the layout.
    */
    @DataMember
    @ApiMember(Description="OPTIONAL raw JSON string matching the Norbix UI/visual meta-schema (https://norbix.ai/schemas/ui/v1.json), describing the record form layout. If omitted or invalid, the backend auto-generates a flat-list form from the data schema; provide it to control the layout.")
    open var visualSchema:String? = null

    /**
    * Optional schema-level settings (e.g. record validation behavior).
    */
    @DataMember
    @ApiMember(Description="Optional schema-level settings (e.g. record validation behavior).")
    open var settings:SchemaSettingsDto? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveDatabaseSchemaRequest.responseType
}

/**
* Saves the working-copy draft of a database schema
*/
@Route(Path="/{version}/database/schemas/{Id}/draft", Verbs="PUT")
@Api(Description="Saves the working-copy draft of a database schema")
@DataContract
open class UpdateDatabaseSchemaDraftRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Schema id whose draft to replace, from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id whose draft to replace, from get_database_schemas.", IsRequired=true)
    open var id:String? = null

    /**
    * Raw JSON string matching the Norbix data meta-schema (https://norbix.ai/schemas/meta/v1.json) for the draft's data schema.
    */
    @DataMember
    @ApiMember(Description="Raw JSON string matching the Norbix data meta-schema (https://norbix.ai/schemas/meta/v1.json) for the draft's data schema.")
    open var dataSchema:String? = null

    /**
    * OPTIONAL raw JSON string matching the Norbix UI/visual meta-schema (https://norbix.ai/schemas/ui/v1.json) for the draft's record form. If omitted or empty (no field cell), the backend auto-generates a flat-list form from the data schema; a layout that fails the meta-schema is refused with the key named.
    */
    @DataMember
    @ApiMember(Description="OPTIONAL raw JSON string matching the Norbix UI/visual meta-schema (https://norbix.ai/schemas/ui/v1.json) for the draft's record form. If omitted or empty (no field cell), the backend auto-generates a flat-list form from the data schema; a layout that fails the meta-schema is refused with the key named.")
    open var visualSchema:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateDatabaseSchemaDraftRequest.responseType
}

/**
* Saves a database schema's embed setting: which records go into the project's AI knowledge
*/
@Route(Path="/{version}/database/schemas/{Id}/embed", Verbs="PUT")
@Api(Description="Saves a database schema's embed setting: which records go into the project's AI knowledge")
@DataContract
open class UpdateDatabaseSchemaEmbedRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Schema id whose embed setting to save, from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id whose embed setting to save, from get_database_schemas.", IsRequired=true)
    open var id:String? = null

    /**
    * The complete embed setting (full replace): enabled, fields, embeddingIntegrationId (empty = the project's default), perUser.
    */
    @DataMember
    @ApiMember(Description="The complete embed setting (full replace): enabled, fields, embeddingIntegrationId (empty = the project's default), perUser.", IsRequired=true)
    open var embed:SchemaEmbedSettingsDto? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateDatabaseSchemaEmbedRequest.responseType
}

/**
* Updates database schema records-list display settings
*/
@Route(Path="/{version}/database/schemas/{Id}/list-settings", Verbs="PUT")
@Api(Description="Updates database schema records-list display settings")
@DataContract
open class UpdateDatabaseSchemaListSettingsRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Schema id whose list settings to update, from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id whose list settings to update, from get_database_schemas.", IsRequired=true)
    open var id:String? = null

    /**
    * The complete new list settings object (full replace).
    */
    @DataMember
    @ApiMember(Description="The complete new list settings object (full replace).", IsRequired=true)
    open var settings:SchemaListSettingsDto? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateDatabaseSchemaListSettingsRequest.responseType
}

/**
* Updates database schema settings
*/
@Route(Path="/{version}/database/schemas/{Id}/settings", Verbs="PUT")
@Api(Description="Updates database schema settings")
@DataContract
open class UpdateDatabaseSchemaSettingsRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Schema id whose settings to update, from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id whose settings to update, from get_database_schemas.", IsRequired=true)
    open var id:String? = null

    /**
    * The new schema settings object.
    */
    @DataMember
    @ApiMember(Description="The new schema settings object.", IsRequired=true)
    open var settings:SchemaSettingsDto? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateDatabaseSchemaSettingsRequest.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/aggregate", Verbs="POST")
@Api(Description="Database")
open class AggregateRecords : CodeMashRequestBase(), IReturn<AggregateRecordsResponse>
{
    /**
    * The collection (schema) name to run the aggregation against.
    */
    @ApiMember(Description="The collection (schema) name to run the aggregation against.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The aggregation pipeline as a MongoDB extended-JSON array of stages.
    */
    @ApiMember(Description="The aggregation pipeline as a MongoDB extended-JSON array of stages.", IsRequired=true)
    open var pipeline:String? = null
    companion object { private val responseType = AggregateRecordsResponse::class.java }
    override fun getResponseType(): Any? = AggregateRecords.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/{id}/responsibility", Verbs="PUT")
@Api(Description="Database")
open class ChangeRecordResponsibility : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The collection (schema) name the record lives in.
    */
    @ApiMember(Description="The collection (schema) name the record lives in.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * The id of the record whose responsibility changes.
    */
    @ApiMember(Description="The id of the record whose responsibility changes.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The new responsible user (owner) id.
    */
    @ApiMember(Description="The new responsible user (owner) id.", IsRequired=true)
    open var newResponsibleUserId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ChangeRecordResponsibility.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/count", Verbs="GET")
@Api(Description="Database")
open class CountRecords : CodeMashRequestBase(), IReturn<CountRecordsResponse>
{
    /**
    * The collection (schema) name to count records in.
    */
    @ApiMember(Description="The collection (schema) name to count records in.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional MongoDB extended-JSON filter. Empty means count all records.
    */
    @ApiMember(Description="Optional MongoDB extended-JSON filter. Empty means count all records.")
    open var filter:String? = null

    open var schemaVersion:Int? = null
    companion object { private val responseType = CountRecordsResponse::class.java }
    override fun getResponseType(): Any? = CountRecords.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/many", Verbs="DELETE")
@Api(Description="Database")
open class DeleteManyRecords : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The collection (schema) name the records live in.
    */
    @ApiMember(Description="The collection (schema) name the records live in.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The match filter as a MongoDB extended-JSON document. Required. An empty object ({}) matches every record and is refused unless AllRecords is true.
    */
    @ApiMember(Description="The match filter as a MongoDB extended-JSON document. Required. An empty object ({}) matches every record and is refused unless AllRecords is true.", IsRequired=true)
    open var filter:String? = null

    /**
    * Set to true to delete EVERY record of the collection with an empty filter ({}). Without it an empty filter is refused (CM-ERRORS-DATABASE-037).
    */
    @ApiMember(Description="Set to true to delete EVERY record of the collection with an empty filter ({}). Without it an empty filter is refused (CM-ERRORS-DATABASE-037).")
    open var allRecords:Boolean? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteManyRecords.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/{id}", Verbs="DELETE")
@Api(Description="Database")
open class DeleteRecord : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The collection (schema) name the record lives in.
    */
    @ApiMember(Description="The collection (schema) name the record lives in.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * The id of the record to delete.
    */
    @ApiMember(Description="The id of the record to delete.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteRecord.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/distinct", Verbs="GET")
@Api(Description="Database")
open class DistinctRecordValues : CodeMashRequestBase(), IReturn<DistinctRecordValuesResponse>
{
    /**
    * The collection (schema) name to read from.
    */
    @ApiMember(Description="The collection (schema) name to read from.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The document field (dotted path allowed) to get distinct values for, e.g. 'status'.
    */
    @ApiMember(Description="The document field (dotted path allowed) to get distinct values for, e.g. 'status'.", IsRequired=true)
    open var field:String? = null

    /**
    * Optional MongoDB extended-JSON filter. Empty means consider all records.
    */
    @ApiMember(Description="Optional MongoDB extended-JSON filter. Empty means consider all records.")
    open var filter:String? = null

    open var schemaVersion:Int? = null
    companion object { private val responseType = DistinctRecordValuesResponse::class.java }
    override fun getResponseType(): Any? = DistinctRecordValues.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/aggregates/{aggregateId}/execute", Verbs="POST")
@Api(Description="Database")
open class ExecuteRecordsAggregate : CodeMashRequestBase(), IReturn<ExecuteRecordsAggregateResponse>
{
    /**
    * The collection (schema) name to run the saved aggregation against.
    */
    @ApiMember(Description="The collection (schema) name to run the saved aggregation against.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * The saved aggregate id (maggr_…) to execute.
    */
    @ApiMember(Description="The saved aggregate id (maggr_…) to execute.", IsRequired=true)
    open var aggregateId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional key/value substitutions for {TokenKey} placeholders in the saved pipeline.
    */
    @ApiMember(Description="Optional key/value substitutions for {TokenKey} placeholders in the saved pipeline.")
    open var tokens:HashMap<String,String>? = null
    companion object { private val responseType = ExecuteRecordsAggregateResponse::class.java }
    override fun getResponseType(): Any? = ExecuteRecordsAggregate.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}", Verbs="GET")
@Api(Description="Database")
open class FindRecords : CodeMashListPaginationRequestBase(), IReturn<FindRecordsResponse>
{
    /**
    * The collection (schema) name to read from.
    */
    @ApiMember(Description="The collection (schema) name to read from.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional MongoDB extended-JSON filter. Empty means match all records.
    */
    @ApiMember(Description="Optional MongoDB extended-JSON filter. Empty means match all records.")
    open var filter:String? = null

    /**
    * Optional contact id (ct_…) — only that contact's records are returned.
    */
    @ApiMember(Description="Optional contact id (ct_…) — only that contact's records are returned.")
    open var contactId:String? = null

    open var schemaVersion:Int? = null
    open var pagingArgs:PagingArgs? = null
    open var sortBy:String? = null
    open var sortOrder:Int? = null
    /**
    * Set true to get every reference value as { id, display } (display = the target's displayField per the schema; null when the target is gone). Needs read permission on every source the schema links to (users, roles, taxonomy, collection, files) — otherwise the read is refused with CM-ERRORS-DATABASE-056 naming the source. Default false returns the stored ids.
    */
    @ApiMember(Description="Set true to get every reference value as { id, display } (display = the target's displayField per the schema; null when the target is gone). Needs read permission on every source the schema links to (users, roles, taxonomy, collection, files) — otherwise the read is refused with CM-ERRORS-DATABASE-056 naming the source. Default false returns the stored ids.")
    open var expandReferences:Boolean? = null

    open var allLanguages:Boolean? = null
    companion object { private val responseType = FindRecordsResponse::class.java }
    override fun getResponseType(): Any? = FindRecords.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/{id}", Verbs="GET")
@Api(Description="Database")
open class FindOneRecord : CodeMashRequestBase(), IReturn<FindOneRecordResponse>
{
    /**
    * The collection (schema) name to read from.
    */
    @ApiMember(Description="The collection (schema) name to read from.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * The id of the record to fetch.
    */
    @ApiMember(Description="The id of the record to fetch.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Set true to get every reference value as { id, display } (display = the target's displayField per the schema; null when the target is gone). Needs read permission on every source the schema links to (users, roles, taxonomy, collection, files) — otherwise the read is refused with CM-ERRORS-DATABASE-056 naming the source. Default false returns the stored ids.
    */
    @ApiMember(Description="Set true to get every reference value as { id, display } (display = the target's displayField per the schema; null when the target is gone). Needs read permission on every source the schema links to (users, roles, taxonomy, collection, files) — otherwise the read is refused with CM-ERRORS-DATABASE-056 naming the source. Default false returns the stored ids.")
    open var expandReferences:Boolean? = null

    open var allLanguages:Boolean? = null
    companion object { private val responseType = FindOneRecordResponse::class.java }
    override fun getResponseType(): Any? = FindOneRecord.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/indexes", Verbs="GET")
@Api(Description="Database")
@DataContract
open class GetCollectionIndexes : CodeMashRequestBase(), IReturn<GetCollectionIndexesResponse>
{
    /**
    * The collection (schema) name to inspect.
    */
    @DataMember
    @ApiMember(Description="The collection (schema) name to inspect.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetCollectionIndexesResponse::class.java }
    override fun getResponseType(): Any? = GetCollectionIndexes.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/many", Verbs="POST")
@Api(Description="Database")
open class InsertManyRecords : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The collection (schema) name to insert into.
    */
    @ApiMember(Description="The collection (schema) name to insert into.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The records to insert as a MongoDB extended-JSON array of documents. A sent _id that belongs to a soft-deleted record of the collection is refused with CM-ERRORS-DATABASE-071 (409): use a new id or leave _id out.
    */
    @ApiMember(Description="The records to insert as a MongoDB extended-JSON array of documents. A sent _id that belongs to a soft-deleted record of the collection is refused with CM-ERRORS-DATABASE-071 (409): use a new id or leave _id out.", IsRequired=true)
    open var documents:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = InsertManyRecords.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}", Verbs="POST")
@Api(Description="Database")
open class InsertRecord : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The collection (schema) name to insert into.
    */
    @ApiMember(Description="The collection (schema) name to insert into.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The record to insert, as a MongoDB extended-JSON document string. A sent _id that belongs to a soft-deleted record of the collection is refused with CM-ERRORS-DATABASE-071 (409): use a new id or leave _id out.
    */
    @ApiMember(Description="The record to insert, as a MongoDB extended-JSON document string. A sent _id that belongs to a soft-deleted record of the collection is refused with CM-ERRORS-DATABASE-071 (409): use a new id or leave _id out.", IsRequired=true)
    open var document:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = InsertRecord.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/{id}/replace", Verbs="PUT")
@Api(Description="Database")
open class ReplaceRecord : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The collection (schema) name the record lives in.
    */
    @ApiMember(Description="The collection (schema) name the record lives in.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * The id of the record to replace.
    */
    @ApiMember(Description="The id of the record to replace.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The replacement document as MongoDB extended-JSON.
    */
    @ApiMember(Description="The replacement document as MongoDB extended-JSON.", IsRequired=true)
    open var replacement:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ReplaceRecord.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/seed", Verbs="POST")
@Api(Description="Database")
open class SeedCollectionRecords : CodeMashRequestBase(), IReturn<SeedCollectionRecordsResponse>
{
    /**
    * Seeding mode: 'dummy' (server-generated sample data, default) or 'realistic' (caller-supplied documents).
    */
    @ApiMember(Description="Seeding mode: 'dummy' (server-generated sample data, default) or 'realistic' (caller-supplied documents).")
    open var mode:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * JSON array of {collectionName, count?, documents?}. count applies to dummy mode (max 100 per collection); documents (extended-JSON objects, may contain $seedRef placeholders) apply to realistic mode.
    */
    @ApiMember(Description="JSON array of {collectionName, count?, documents?}. count applies to dummy mode (max 100 per collection); documents (extended-JSON objects, may contain $seedRef placeholders) apply to realistic mode.", IsRequired=true)
    open var collections:String? = null
    companion object { private val responseType = SeedCollectionRecordsResponse::class.java }
    override fun getResponseType(): Any? = SeedCollectionRecords.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/many", Verbs="PUT")
@Api(Description="Database")
open class UpdateManyRecords : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The collection (schema) name the records live in.
    */
    @ApiMember(Description="The collection (schema) name the records live in.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The match filter as a MongoDB extended-JSON document. An empty object ({}) matches every record and is refused unless AllRecords is true.
    */
    @ApiMember(Description="The match filter as a MongoDB extended-JSON document. An empty object ({}) matches every record and is refused unless AllRecords is true.", IsRequired=true)
    open var filter:String? = null

    /**
    * Set to true to update EVERY record of the collection with an empty filter ({}). Without it an empty filter is refused (CM-ERRORS-DATABASE-037).
    */
    @ApiMember(Description="Set to true to update EVERY record of the collection with an empty filter ({}). Without it an empty filter is refused (CM-ERRORS-DATABASE-037).")
    open var allRecords:Boolean? = null

    /**
    * The partial update document (applied with $set), as MongoDB extended-JSON. Dotted paths reach nested data: {"address.city":"Vilnius"}, {"lines.$[].qty":1}, or {"lines.$[line].qty":3} together with ArrayFilters.
    */
    @ApiMember(Description="The partial update document (applied with $set), as MongoDB extended-JSON. Dotted paths reach nested data: {\"address.city\":\"Vilnius\"}, {\"lines.$[].qty\":1}, or {\"lines.$[line].qty\":3} together with ArrayFilters.", IsRequired=true)
    open var update:String? = null

    /**
    * Optional MongoDB arrayFilters — a JSON array of filter documents, one per $[name] identifier used in the Update paths, e.g. [{"line.sku":"A-1"}] for {"lines.$[line].qty":3}.
    */
    @ApiMember(Description="Optional MongoDB arrayFilters — a JSON array of filter documents, one per $[name] identifier used in the Update paths, e.g. [{\"line.sku\":\"A-1\"}] for {\"lines.$[line].qty\":3}.")
    open var arrayFilters:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateManyRecords.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/collections/{collectionName}/{id}", Verbs="PUT")
@Api(Description="Database")
open class UpdateOneRecord : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The collection (schema) name the record lives in.
    */
    @ApiMember(Description="The collection (schema) name the record lives in.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * The id of the record to update.
    */
    @ApiMember(Description="The id of the record to update.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The partial update document (applied with $set), as MongoDB extended-JSON. Dotted paths reach nested data: {"address.city":"Vilnius"}, {"lines.2.qty":3}, {"lines.$[].qty":1}, or {"lines.$[line].qty":3} together with ArrayFilters.
    */
    @ApiMember(Description="The partial update document (applied with $set), as MongoDB extended-JSON. Dotted paths reach nested data: {\"address.city\":\"Vilnius\"}, {\"lines.2.qty\":3}, {\"lines.$[].qty\":1}, or {\"lines.$[line].qty\":3} together with ArrayFilters.", IsRequired=true)
    open var update:String? = null

    /**
    * Optional MongoDB arrayFilters — a JSON array of filter documents, one per $[name] identifier used in the Update paths, e.g. [{"line.sku":"A-1"}] for {"lines.$[line].qty":3}.
    */
    @ApiMember(Description="Optional MongoDB arrayFilters — a JSON array of filter documents, one per $[name] identifier used in the Update paths, e.g. [{\"line.sku\":\"A-1\"}] for {\"lines.$[line].qty\":3}.")
    open var arrayFilters:String? = null

    /**
    * Optional condition — a MongoDB extended-JSON filter the record must also match to be changed, e.g. {"revision":4}. When the record exists but does not match, nothing is written and the call fails with CM-ERRORS-DATABASE-070 (409).
    */
    @ApiMember(Description="Optional condition — a MongoDB extended-JSON filter the record must also match to be changed, e.g. {\"revision\":4}. When the record exists but does not match, nothing is written and the call fails with CM-ERRORS-DATABASE-070 (409).")
    open var condition:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateOneRecord.responseType
}

/**
* Delete integration for particular project
*/
@Route(Path="/{version}/database/integrations/{Id}", Verbs="DELETE")
@Api(Description="Delete integration for particular project")
open class DeleteDatabaseIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Database integration id to delete, from get_database_integrations.
    */
    @ApiMember(Description="Database integration id to delete, from get_database_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteDatabaseIntegrationRequest.responseType
}

/**
* Disable integration for particular project
*/
@Route(Path="/{version}/database/integrations/{Id}/disable", Verbs="PUT")
@Api(Description="Disable integration for particular project")
open class DisableDatabaseIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Database integration id to disable, from get_database_integrations.
    */
    @ApiMember(Description="Database integration id to disable, from get_database_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableDatabaseIntegrationRequest.responseType
}

/**
* Enable integration for particular project
*/
@Route(Path="/{version}/database/integrations/{Id}/enable", Verbs="PUT")
@Api(Description="Enable integration for particular project")
open class EnableDatabaseIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Database integration id to enable, from get_database_integrations.
    */
    @ApiMember(Description="Database integration id to enable, from get_database_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableDatabaseIntegrationRequest.responseType
}

/**
* Gets integration by specified Id
*/
@Route(Path="/{version}/database/integrations/{id}", Verbs="GET")
@Api(Description="Gets integration by specified Id")
open class GetDatabaseIntegration : CodeMashRequestBase(), IReturn<GetDatabaseIntegrationResponse>
{
    /**
    * Database integration id from get_database_integrations.
    */
    @ApiMember(Description="Database integration id from get_database_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetDatabaseIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseIntegration.responseType
}

/**
* Gets database integrations
*/
@Route(Path="/{version}/database/integrations", Verbs="GET")
@Api(Description="Gets database integrations")
open class GetDatabaseIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetDatabaseIntegrationsResponse>
{
    open var pagingArgs:PagingArgs? = null
    companion object { private val responseType = GetDatabaseIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseIntegrations.responseType
}

/**
* Returns the Flex tiers this account is entitled to pick
*/
@Route(Path="/{version}/database/integrations/flex-tiers", Verbs="GET")
@Api(Description="Returns the Flex tiers this account is entitled to pick")
open class GetAllowedFlexTiers : CodeMashRequestBase(), IReturn<GetAllowedFlexTiersResponse>
{
    companion object { private val responseType = GetAllowedFlexTiersResponse::class.java }
    override fun getResponseType(): Any? = GetAllowedFlexTiers.responseType
}

/**
* Returns the IP addresses Norbix connects to databases from, per region
*/
@Route(Path="/{version}/database/network-addresses", Verbs="GET")
@Api(Description="Returns the IP addresses Norbix connects to databases from, per region")
open class GetNetworkAddresses : CodeMashRequestBase(), IReturn<GetNetworkAddressesResponse>
{
    /**
    * A Norbix region code, e.g. nb-eu-germany; empty = every region
    */
    @ApiMember(Description="A Norbix region code, e.g. nb-eu-germany; empty = every region", ParameterType="query")
    open var regionCode:String? = null
    companion object { private val responseType = GetNetworkAddressesResponse::class.java }
    override fun getResponseType(): Any? = GetNetworkAddresses.responseType
}

/**
* Saves database integration
*/
@Route(Path="/{version}/database/integrations", Verbs="POST")
@Api(Description="Saves database integration")
@DataContract
open class SaveDatabaseIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:DatabaseIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveDatabaseIntegration.responseType
}

/**
* Sets integration as default
*/
@Route(Path="/{version}/database/integrations/{Id}/default", Verbs="PUT")
@Api(Description="Sets integration as default")
open class SetDatabaseIntegrationAsDefaultRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Database integration id to set as default, from get_database_integrations.
    */
    @ApiMember(Description="Database integration id to set as default, from get_database_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SetDatabaseIntegrationAsDefaultRequest.responseType
}

/**
* Test database integration
*/
@Route(Path="/{version}/database/integrations/test", Verbs="POST")
@Api(Description="Test database integration")
open class TestDatabaseIntegration : CodeMashRequestBase(), IReturn<TestDatabaseIntegrationResponse>
{
    /**
    * Database integration id to test, from get_database_integrations.
    */
    @ApiMember(Description="Database integration id to test, from get_database_integrations.", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = TestDatabaseIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestDatabaseIntegration.responseType
}

/**
* Delete saved Mongo aggregation
*/
@Route(Path="/{version}/database/aggregates/{Id}", Verbs="DELETE")
@Api(Description="Delete saved Mongo aggregation")
@DataContract
open class DeleteDatabaseAggregateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Aggregate id to delete, from get_database_aggregates.
    */
    @DataMember
    @ApiMember(Description="Aggregate id to delete, from get_database_aggregates.", IsRequired=true)
    open var id:String? = null

    /**
    * Schema id that owns this aggregate, from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id that owns this aggregate, from get_database_schemas.", IsRequired=true)
    open var schemaId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteDatabaseAggregateRequest.responseType
}

/**
* Get saved Mongo aggregation by id
*/
@Route(Path="/{version}/database/aggregates/{Id}", Verbs="GET")
@Api(Description="Get saved Mongo aggregation by id")
open class GetDatabaseAggregate : CodeMashRequestBase(), IReturn<GetDatabaseAggregateResponse>
{
    /**
    * Aggregate id from get_database_aggregates.
    */
    @ApiMember(Description="Aggregate id from get_database_aggregates.", IsRequired=true)
    open var id:String? = null

    /**
    * Schema id that owns this aggregate, from get_database_schemas.
    */
    @ApiMember(Description="Schema id that owns this aggregate, from get_database_schemas.", IsRequired=true)
    open var schemaId:String? = null
    companion object { private val responseType = GetDatabaseAggregateResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseAggregate.responseType
}

/**
* Lists saved Mongo aggregations for a schema
*/
@Route(Path="/{version}/database/aggregates", Verbs="GET")
@Api(Description="Lists saved Mongo aggregations for a schema")
open class GetDatabaseAggregates : CodeMashListPaginationRequestBase(), IReturn<GetDatabaseAggregatesResponse>
{
    /**
    * Schema id whose saved aggregates to list, from get_database_schemas.
    */
    @ApiMember(Description="Schema id whose saved aggregates to list, from get_database_schemas.", IsRequired=true)
    open var schemaId:String? = null

    open var pagingArgs:PagingArgs? = null
    companion object { private val responseType = GetDatabaseAggregatesResponse::class.java }
    override fun getResponseType(): Any? = GetDatabaseAggregates.responseType
}

/**
* Creates or updates a saved Mongo aggregation
*/
@Route(Path="/{version}/database/aggregates", Verbs="POST")
@Api(Description="Creates or updates a saved Mongo aggregation")
@DataContract
open class SaveDatabaseAggregateRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Empty to create a new saved aggregate; set to an existing aggregate id (from get_database_aggregates) to update it.
    */
    @DataMember
    @ApiMember(Description="Empty to create a new saved aggregate; set to an existing aggregate id (from get_database_aggregates) to update it.")
    open var viewId:String? = null

    /**
    * Schema id that owns this aggregate, from get_database_schemas.
    */
    @DataMember
    @ApiMember(Description="Schema id that owns this aggregate, from get_database_schemas.", IsRequired=true)
    open var schemaId:String? = null

    /**
    * Human-readable display name for the saved aggregate.
    */
    @DataMember
    @ApiMember(Description="Human-readable display name for the saved aggregate.", IsRequired=true)
    open var displayName:String? = null

    /**
    * Optional free-text description of what the aggregate does.
    */
    @DataMember
    @ApiMember(Description="Optional free-text description of what the aggregate does.")
    open var description:String? = null

    /**
    * MongoDB aggregation pipeline JSON, optionally containing {TokenKey} placeholders substituted at execute time.
    */
    @DataMember
    @ApiMember(Description="MongoDB aggregation pipeline JSON, optionally containing {TokenKey} placeholders substituted at execute time.", IsRequired=true)
    open var pipeline:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveDatabaseAggregateRequest.responseType
}

/**
* Test-run an aggregation pipeline with caller-supplied tokens
*/
@Route(Path="/{version}/database/aggregates/test", Verbs="POST")
@Api(Description="Test-run an aggregation pipeline with caller-supplied tokens")
@DataContract
open class TestDatabaseAggregateRequest : CodeMashRequestBase(), IReturn<TestDatabaseAggregateResponse>
{
    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Name of the collection (schema) to run the aggregation against.
    */
    @DataMember
    @ApiMember(Description="Name of the collection (schema) to run the aggregation against.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * MongoDB aggregation pipeline JSON, optionally containing {TokenKey} placeholders to be substituted from tokens.
    */
    @DataMember
    @ApiMember(Description="MongoDB aggregation pipeline JSON, optionally containing {TokenKey} placeholders to be substituted from tokens.", IsRequired=true)
    open var pipeline:String? = null

    /**
    * Optional key/value substitutions for {TokenKey} placeholders in the pipeline.
    */
    @DataMember
    @ApiMember(Description="Optional key/value substitutions for {TokenKey} placeholders in the pipeline.")
    open var tokens:HashMap<String,String>? = null
    companion object { private val responseType = TestDatabaseAggregateResponse::class.java }
    override fun getResponseType(): Any? = TestDatabaseAggregateRequest.responseType
}

@Route(Path="/{version}/files/disable", Verbs="PUT")
open class DisableFiles : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableFiles.responseType
}

@Route(Path="/{version}/files/enable", Verbs="PUT")
open class EnableFiles : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableFiles.responseType
}

@Route(Path="/{version}/files/triggers/{triggerId}", Verbs="DELETE")
@DataContract
open class DeleteFilesTrigger : DeleteTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteFilesTrigger.responseType
}

@Route(Path="/{version}/files/triggers/{triggerId}/disable", Verbs="PATCH")
@DataContract
open class DisableFilesTrigger : DisableTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableFilesTrigger.responseType
}

@Route(Path="/{version}/files/triggers/{triggerId}/enable", Verbs="PATCH")
@DataContract
open class EnableFilesTrigger : EnableTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableFilesTrigger.responseType
}

/**
* Gets files trigger by specified Id
*/
@Route(Path="/{version}/files/triggers/{id}", Verbs="GET")
@Api(Description="Gets files trigger by specified Id")
open class GetFilesTrigger : GetTrigger(), IReturn<GetFilesTriggerResponse>
{
    companion object { private val responseType = GetFilesTriggerResponse::class.java }
    override fun getResponseType(): Any? = GetFilesTrigger.responseType
}

/**
* Gets files triggers
*/
@Route(Path="/{version}/files/triggers", Verbs="GET")
@Api(Description="Gets files triggers")
open class GetFilesTriggers : GetTriggers(), IReturn<GetFilesTriggersResponse>
{
    companion object { private val responseType = GetFilesTriggersResponse::class.java }
    override fun getResponseType(): Any? = GetFilesTriggers.responseType
}

@Route(Path="/{version}/files/triggers", Verbs="POST")
@DataContract
open class SaveFilesTrigger : SaveTrigger(), IReturn<IdResponse>
{
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveFilesTrigger.responseType
}

/**
* Changes the biggest file the project accepts, 1 to 5120 MB (500 MB until you change it). A bigger upload is refused when it is committed, and an import from a link stops at the limit.
*/
@Route(Path="/{version}/files/settings/max-upload-size", Verbs="PATCH")
@Api(Description="Changes the biggest file the project accepts, 1 to 5120 MB (500 MB until you change it). A bigger upload is refused when it is committed, and an import from a link stops at the limit.")
open class UpdateFilesMaxUploadSize : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The limit for one file, in MB: 1 to 5120.
    */
    @ApiMember(Description="The limit for one file, in MB: 1 to 5120.", IsRequired=true)
    open var maxUploadSizeMb:Int? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateFilesMaxUploadSize.responseType
}

@Route(Path="/{version}/files/integrations/{Id}", Verbs="DELETE")
open class DeleteFilesIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Files integration id to delete, from get_files_integrations.
    */
    @ApiMember(Description="Files integration id to delete, from get_files_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteFilesIntegrationRequest.responseType
}

@Route(Path="/{version}/files/integrations/{Id}/disable", Verbs="PUT")
open class DisableFilesIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Files integration id to disable, from get_files_integrations.
    */
    @ApiMember(Description="Files integration id to disable, from get_files_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableFilesIntegrationRequest.responseType
}

@Route(Path="/{version}/files/integrations/{Id}/enable", Verbs="PUT")
open class EnableFilesIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Files integration id to enable, from get_files_integrations.
    */
    @ApiMember(Description="Files integration id to enable, from get_files_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableFilesIntegrationRequest.responseType
}

/**
* Gets integration by specified Id
*/
@Route(Path="/{version}/files/integrations/{id}", Verbs="GET")
@Api(Description="Gets integration by specified Id")
open class GetFilesIntegration : CodeMashRequestBase(), IReturn<GetFilesIntegrationResponse>
{
    /**
    * Files integration id to fetch, from get_files_integrations.
    */
    @ApiMember(Description="Files integration id to fetch, from get_files_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetFilesIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetFilesIntegration.responseType
}

/**
* Gets integrations
*/
@Route(Path="/{version}/files/integrations", Verbs="GET")
@Api(Description="Gets integrations")
open class GetFilesIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetFilesIntegrationsResponse>
{
    companion object { private val responseType = GetFilesIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetFilesIntegrations.responseType
}

@Route(Path="/{version}/integrations/{IntegrationId}/secrets", Verbs="GET")
open class GetIntegrationSecrets : CodeMashRequestBase(), IReturn<GetIntegrationSecretsResponse>
{
    /**
    * The integration id (any module).
    */
    @ApiMember(Description="The integration id (any module).", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = GetIntegrationSecretsResponse::class.java }
    override fun getResponseType(): Any? = GetIntegrationSecrets.responseType
}

@Route(Path="/{version}/integrations/keyless/setup", Verbs="GET")
open class GetKeylessIntegrationSetup : CodeMashRequestBase(), IReturn<GetKeylessIntegrationSetupResponse>
{
    /**
    * files, email, code, logs, push, payments or database (logs: aws or azure; push and payments: google; database: atlas).
    */
    @ApiMember(Description="files, email, code, logs, push, payments or database (logs: aws or azure; push and payments: google; database: atlas).", IsRequired=true)
    open var module:String? = null

    /**
    * azure, aws, google or atlas (MongoDB Atlas M10+, module database).
    */
    @ApiMember(Description="azure, aws, google or atlas (MongoDB Atlas M10+, module database).", IsRequired=true)
    open var cloud:String? = null

    /**
    * The integration view id; empty = a new one is made for the save.
    */
    @ApiMember(Description="The integration view id; empty = a new one is made for the save.")
    open var integrationId:String? = null
    companion object { private val responseType = GetKeylessIntegrationSetupResponse::class.java }
    override fun getResponseType(): Any? = GetKeylessIntegrationSetup.responseType
}

@Route(Path="/{version}/integrations/{IntegrationId}/secrets/remove", Verbs="POST")
open class RemoveIntegrationSecretsRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The integration id (any module).
    */
    @ApiMember(Description="The integration id (any module).", IsRequired=true)
    open var integrationId:String? = null

    /**
    * Secret keys to remove, as GET /integrations/{integrationId}/secrets lists them (only optional ones).
    */
    @ApiMember(Description="Secret keys to remove, as GET /integrations/{integrationId}/secrets lists them (only optional ones).", IsRequired=true)
    open var keys:ArrayList<String> = ArrayList<String>()
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = RemoveIntegrationSecretsRequest.responseType
}

@Route(Path="/{version}/files/integrations", Verbs="POST")
@DataContract
open class SaveFilesIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:FilesIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveFilesIntegration.responseType
}

@Route(Path="/{version}/files/integrations/{Id}/default", Verbs="PUT")
open class SetFilesIntegrationAsDefaultRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Files integration id to set as default, from get_files_integrations.
    */
    @ApiMember(Description="Files integration id to set as default, from get_files_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SetFilesIntegrationAsDefaultRequest.responseType
}

@Route(Path="/{version}/files/integrations/test", Verbs="POST")
open class TestFilesIntegration : CodeMashRequestBase(), IReturn<TestFilesIntegrationResponse>
{
    /**
    * Integration id, from get_files_integrations.
    */
    @ApiMember(Description="Integration id, from get_files_integrations.", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = TestFilesIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestFilesIntegration.responseType
}

@Route(Path="/{version}/files/item/by-id", Verbs="GET")
open class GetFileById : CodeMashRequestBase(), IReturn<GetFileByIdResponse>
{
    /**
    * The files integration id to read from, from get_files_integrations.
    */
    @ApiMember(Description="The files integration id to read from, from get_files_integrations.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * The file id — nbfl_… as the Files endpoints return it, or its bare UUID.
    */
    @ApiMember(Description="The file id — nbfl_… as the Files endpoints return it, or its bare UUID.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetFileByIdResponse::class.java }
    override fun getResponseType(): Any? = GetFileById.responseType
}

@Route(Path="/{version}/files/item/by-id/copies", Verbs="GET")
open class GetFileCopies : CodeMashRequestBase(), IReturn<GetFileCopiesResponse>
{
    /**
    * The files integration id the file is in, from get_files_integrations.
    */
    @ApiMember(Description="The files integration id the file is in, from get_files_integrations.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * The file id — nbfl_… as the Files endpoints return it, or its bare UUID.
    */
    @ApiMember(Description="The file id — nbfl_… as the Files endpoints return it, or its bare UUID.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetFileCopiesResponse::class.java }
    override fun getResponseType(): Any? = GetFileCopies.responseType
}

@Route(Path="/{version}/files/item/use", Verbs="POST")
open class UseFileRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The files integration the file lives on.
    */
    @ApiMember(Description="The files integration the file lives on.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * Path of the file, relative to the integration.
    */
    @ApiMember(Description="Path of the file, relative to the integration.", IsRequired=true)
    open var path:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = UseFileRequest.responseType
}

/**
* Disable email service
*/
@Route(Path="/{version}/notifications/email/disable", Verbs="PUT")
@Api(Description="Disable email service")
open class DisableEmail : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableEmail.responseType
}

/**
* Get email disable dependencies
*/
@Route(Path="/{version}/notifications/email/disable-dependencies", Verbs="GET")
@Api(Description="Get email disable dependencies")
open class GetEmailDisableDependencies : CodeMashRequestBase(), IReturn<GetNotificationModuleDisableDependenciesResponse>
{
    companion object { private val responseType = GetNotificationModuleDisableDependenciesResponse::class.java }
    override fun getResponseType(): Any? = GetEmailDisableDependencies.responseType
}

/**
* Enable email service
*/
@Route(Path="/{version}/notifications/email/enable", Verbs="PUT")
@Api(Description="Enable email service")
open class EnableEmail : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableEmail.responseType
}

@Route(Path="/{version}/notifications/email/validation/integrations", Verbs="POST")
@DataContract
open class SaveEmailValidationIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:EmailValidationIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveEmailValidationIntegration.responseType
}

@Route(Path="/{version}/notifications/email/validation/integrations/test", Verbs="POST")
open class TestEmailValidationIntegration : CodeMashRequestBase(), IReturn<TestEmailValidationIntegrationResponse>
{
    open var integrationId:String? = null
    companion object { private val responseType = TestEmailValidationIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestEmailValidationIntegration.responseType
}

/**
* Attach a file to an email template
*/
@Route(Path="/{version}/notifications/email/templates/attachments", Verbs="POST")
@Api(Description="Attach a file to an email template")
open class AttachFileToTemplateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Optional language code to scope the attachment to a single translation. Omit to attach at the template level.
    */
    @ApiMember(Description="Optional language code to scope the attachment to a single translation. Omit to attach at the template level.")
    open var language:String? = null

    /**
    * The email template id to attach the file to. Get it from get_email_templates.
    */
    @ApiMember(Description="The email template id to attach the file to. Get it from get_email_templates.", IsRequired=true)
    open var templateId:String? = null

    /**
    * The file resource reference to attach (from a prior file upload).
    */
    @ApiMember(Description="The file resource reference to attach (from a prior file upload).", IsRequired=true)
    open var fileRef:FileResourceRefDto? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = AttachFileToTemplateRequest.responseType
}

/**
* Create an email template
*/
@Route(Path="/{version}/notifications/email/templates", Verbs="POST")
@Api(Description="Create an email template")
open class CreateEmailTemplateRequest : SaveEmailTemplate(), IReturn<IdResponse>
{
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateEmailTemplateRequest.responseType
}

/**
* Delete an email template
*/
@Route(Path="/{version}/notifications/email/templates/{Id}", Verbs="DELETE")
@Api(Description="Delete an email template")
open class DeleteEmailTemplateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The email template id to delete. Get it from get_email_templates.
    */
    @ApiMember(Description="The email template id to delete. Get it from get_email_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteEmailTemplateRequest.responseType
}

/**
* Get an email template
*/
@Route(Path="/{version}/notifications/email/templates/{id}", Verbs="GET")
@Api(Description="Get an email template")
open class GetEmailTemplate : CodeMashRequestBase(), IReturn<GetEmailTemplateResponse>
{
    /**
    * The email template id to fetch. Get it from get_email_templates.
    */
    @ApiMember(Description="The email template id to fetch. Get it from get_email_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetEmailTemplateResponse::class.java }
    override fun getResponseType(): Any? = GetEmailTemplate.responseType
}

/**
* Gets email templates
*/
@Route(Path="/{version}/notifications/email/templates", Verbs="GET")
@Api(Description="Gets email templates")
open class GetEmailTemplates : CodeMashListPaginationRequestBase(), IReturn<GetEmailTemplatesResponse>
{
    /**
    * Set true to include archived templates.
    */
    @ApiMember(Description="Set true to include archived templates.")
    open var showArchived:Boolean? = null

    /**
    * Optional: return only the template with this id.
    */
    @ApiMember(Description="Optional: return only the template with this id.")
    open var templateId:String? = null
    companion object { private val responseType = GetEmailTemplatesResponse::class.java }
    override fun getResponseType(): Any? = GetEmailTemplates.responseType
}

/**
* Render MJML email template
*/
@Route(Path="/{version}/notifications/email/templates/mjml", Verbs="POST")
@Api(Description="Render MJML email template")
open class GetMjml : CodeMashRequestBase(), IReturn<GetHtmlFromMjmlResponse>
{
    /**
    * The MJML/Razor template source code to render.
    */
    @ApiMember(Description="The MJML/Razor template source code to render.", IsRequired=true)
    open var code:String? = null

    /**
    * Optional token values to bind into the template while rendering.
    */
    @ApiMember(Description="Optional token values to bind into the template while rendering.")
    open var tokens:ArrayList<TokenMappingDto>? = null

    /**
    * Set true when rendering for a preview (vs. a final save), to affect how missing tokens are handled.
    */
    @ApiMember(Description="Set true when rendering for a preview (vs. a final save), to affect how missing tokens are handled.")
    open var isForPreview:Boolean? = null

    /**
    * Membership trigger preview: the project user (usr_…) the simulated event is about — the 'Registered user'. Set = the event's User.* tokens and every New / Old binding in Tokens are resolved as the trigger send resolves them.
    */
    @ApiMember(Description="Membership trigger preview: the project user (usr_…) the simulated event is about — the 'Registered user'. Set = the event's User.* tokens and every New / Old binding in Tokens are resolved as the trigger send resolves them.")
    open var triggerSubjectUserId:String? = null

    /**
    * Membership trigger preview: the same person before the change (Old.User.* tokens), for update events.
    */
    @ApiMember(Description="Membership trigger preview: the same person before the change (Old.User.* tokens), for update events.")
    open var triggerSubjectBeforeUserId:String? = null

    /**
    * A trigger event to simulate (the dashboard's Test Tokens panel): the trigger type, its action and real test data — a collection and a record, a file, a received payment webhook or a user. Set = the event's tokens (Record.*, File.*, Payment.*, Order.*, User.*) and every New / Old binding in Tokens are filled the way the real trigger fills them when it sends. Nothing is saved. When set, it is used instead of TriggerSubjectUserId / TriggerSubjectBeforeUserId.
    */
    @ApiMember(Description="A trigger event to simulate (the dashboard's Test Tokens panel): the trigger type, its action and real test data — a collection and a record, a file, a received payment webhook or a user. Set = the event's tokens (Record.*, File.*, Payment.*, Order.*, User.*) and every New / Old binding in Tokens are filled the way the real trigger fills them when it sends. Nothing is saved. When set, it is used instead of TriggerSubjectUserId / TriggerSubjectBeforeUserId.")
    open var triggerEvent:TriggerPreviewEventDto? = null
    companion object { private val responseType = GetHtmlFromMjmlResponse::class.java }
    override fun getResponseType(): Any? = GetMjml.responseType
}

/**
* Get a system email template
*/
@Route(Path="/{version}/notifications/email/system-templates/{id}", Verbs="GET")
@Api(Description="Get a system email template")
open class GetSystemEmailTemplate : CodeMashRequestBase(), IReturn<GetSystemEmailTemplateResponse>
{
    /**
    * The system email template id to fetch. Get it from get_system_email_templates.
    */
    @ApiMember(Description="The system email template id to fetch. Get it from get_system_email_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetSystemEmailTemplateResponse::class.java }
    override fun getResponseType(): Any? = GetSystemEmailTemplate.responseType
}

/**
* Get system email templates
*/
@Route(Path="/{version}/notifications/email/system-templates", Verbs="GET")
@Api(Description="Get system email templates")
open class GetSystemEmailTemplates : CodeMashListPaginationRequestBase(), IReturn<GetSystemEmailTemplatesResponse>
{
    /**
    * Optional group tags to filter templates by (e.g. newsletter, onboarding).
    */
    @ApiMember(Description="Optional group tags to filter templates by (e.g. newsletter, onboarding).")
    open var groupTags:ArrayList<String>? = null

    /**
    * Optional visual themes to filter templates by.
    */
    @ApiMember(Description="Optional visual themes to filter templates by.")
    open var themes:ArrayList<String>? = null

    /**
    * Optional communication channel to filter templates by (e.g. Transactional, Marketing).
    */
    @ApiMember(Description="Optional communication channel to filter templates by (e.g. Transactional, Marketing).")
    open var communicationChannel:CommunicationChannel? = null

    /**
    * Optional trigger type to filter templates that are designed for a specific automated trigger.
    */
    @ApiMember(Description="Optional trigger type to filter templates that are designed for a specific automated trigger.")
    open var forTrigger:TriggerType? = null
    companion object { private val responseType = GetSystemEmailTemplatesResponse::class.java }
    override fun getResponseType(): Any? = GetSystemEmailTemplates.responseType
}

/**
* Gets the tokens used by an email template
*/
@Route(Path="/{version}/notifications/email/templates/{id}/tokens", Verbs="GET")
@Api(Description="Gets the tokens used by an email template")
open class GetEmailTemplateAvailableTokens : CodeMashRequestBase(), IReturn<GetEmailTemplateAvailableTokensResponse>
{
    /**
    * Template id from get_email_templates.
    */
    @ApiMember(Description="Template id from get_email_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetEmailTemplateAvailableTokensResponse::class.java }
    override fun getResponseType(): Any? = GetEmailTemplateAvailableTokens.responseType
}

/**
* Update an email template
*/
@Route(Path="/{version}/notifications/email/templates", Verbs="PUT")
@Api(Description="Update an email template")
open class UpdateEmailTemplateRequest : SaveEmailTemplate(), IReturn<IdResponse>
{
    /**
    * The email template id to update. Get it from get_email_templates.
    */
    @ApiMember(Description="The email template id to update. Get it from get_email_templates.", IsRequired=true)
    open var viewId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = UpdateEmailTemplateRequest.responseType
}

/**
* Delete an email signature
*/
@Route(Path="/{version}/notifications/email/signatures/{id}", Verbs="DELETE")
@Api(Description="Delete an email signature")
open class DeleteEmailSignature : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The email signature id to delete. Get it from get_email_signatures.
    */
    @ApiMember(Description="The email signature id to delete. Get it from get_email_signatures.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteEmailSignature.responseType
}

/**
* Get an email signature
*/
@Route(Path="/{version}/notifications/email/signatures/{id}", Verbs="GET")
@Api(Description="Get an email signature")
open class GetEmailSignature : CodeMashRequestBase(), IReturn<GetEmailSignatureResponse>
{
    /**
    * The email signature id to fetch. Get it from get_email_signatures.
    */
    @ApiMember(Description="The email signature id to fetch. Get it from get_email_signatures.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetEmailSignatureResponse::class.java }
    override fun getResponseType(): Any? = GetEmailSignature.responseType
}

/**
* Get email signatures
*/
@Route(Path="/{version}/notifications/email/signatures", Verbs="GET")
@Api(Description="Get email signatures")
open class GetEmailSignatures : CodeMashListPaginationRequestBase(), IReturn<GetEmailSignaturesResponse>
{
    companion object { private val responseType = GetEmailSignaturesResponse::class.java }
    override fun getResponseType(): Any? = GetEmailSignatures.responseType
}

/**
* Save an email signature
*/
@Route(Path="/{version}/notifications/email/signatures", Verbs="POST")
@Api(Description="Save an email signature")
open class SaveEmailSignatureRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The signature id to update. Omit to create a new signature. Get it from get_email_signatures.
    */
    @ApiMember(Description="The signature id to update. Omit to create a new signature. Get it from get_email_signatures.")
    open var viewId:String? = null

    /**
    * The display name of the signature.
    */
    @ApiMember(Description="The display name of the signature.", IsRequired=true)
    open var displayName:String? = null

    /**
    * The per-language content translations for this signature.
    */
    @ApiMember(Description="The per-language content translations for this signature.", IsRequired=true)
    open var translations:ArrayList<TranslationDto> = ArrayList<TranslationDto>()
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveEmailSignatureRequest.responseType
}

/**
* Switches email click ids on or off. When on, every web link in the project's marketing emails gets ?nblid=<click id>. Clicks come back only from sites you own: your pages, server logs or analytics hand the nblid back with POST /notifications/email/clicks.
*/
@Route(Path="/{version}/notifications/email/settings/click-tracking", Verbs="PATCH")
@Api(Description="Switches email click ids on or off. When on, every web link in the project's marketing emails gets ?nblid=<click id>. Clicks come back only from sites you own: your pages, server logs or analytics hand the nblid back with POST /notifications/email/clicks.")
open class UpdateEmailClickTracking : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * true: links of marketing emails get ?nblid=<click id>. false: links are sent as written.
    */
    @ApiMember(Description="true: links of marketing emails get ?nblid=<click id>. false: links are sent as written.", IsRequired=true)
    open var enabled:Boolean? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateEmailClickTracking.responseType
}

/**
* Get email settings
*/
@Route(Path="/{version}/notifications/email/settings", Verbs="GET")
@Api(Description="Get email settings")
open class GetEmailSettings : CodeMashRequestBase(), IReturn<GetEmailSettingsResponse>
{
    /**
    * Unused legacy field; leave empty.
    */
    @ApiMember(Description="Unused legacy field; leave empty.")
    open var id:String? = null
    companion object { private val responseType = GetEmailSettingsResponse::class.java }
    override fun getResponseType(): Any? = GetEmailSettings.responseType
}

/**
* Confirm human delivery of a test email
*/
@Route(Path="/{version}/notifications/email/integrations/confirm-human-delivery", Verbs="POST")
@Api(Description="Confirm human delivery of a test email")
@DataContract
open class ConfirmEmailIntegrationHumanDeliveryRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The email integration id the test delivery was confirmed for. Get it from get_email_integrations.
    */
    @DataMember
    @ApiMember(Description="The email integration id the test delivery was confirmed for. Get it from get_email_integrations.", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ConfirmEmailIntegrationHumanDeliveryRequest.responseType
}

/**
* Delete an email integration
*/
@Route(Path="/{version}/notifications/email/integrations/{Id}", Verbs="DELETE")
@Api(Description="Delete an email integration")
open class DeleteEmailIntegration : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The email integration id to delete. Get it from get_email_integrations.
    */
    @ApiMember(Description="The email integration id to delete. Get it from get_email_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteEmailIntegration.responseType
}

/**
* Disable an email integration
*/
@Route(Path="/{version}/notifications/email/integrations/{Id}/disable", Verbs="PUT")
@Api(Description="Disable an email integration")
open class DisableEmailIntegration : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The email integration id to disable. Get it from get_email_integrations.
    */
    @ApiMember(Description="The email integration id to disable. Get it from get_email_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableEmailIntegration.responseType
}

/**
* Check email integration domain health
*/
@Route(Path="/{version}/notifications/email/integrations/domain-health", Verbs="POST")
@Api(Description="Check email integration domain health")
@DataContract
open class CheckEmailIntegrationDomainHealthRequest : CodeMashRequestBase(), IReturn<CheckEmailIntegrationDomainHealthResponse>
{
    /**
    * The email integration id to check DNS health for. Get it from get_email_integrations.
    */
    @DataMember
    @ApiMember(Description="The email integration id to check DNS health for. Get it from get_email_integrations.", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = CheckEmailIntegrationDomainHealthResponse::class.java }
    override fun getResponseType(): Any? = CheckEmailIntegrationDomainHealthRequest.responseType
}

/**
* Enable an email integration
*/
@Route(Path="/{version}/notifications/email/integrations/{Id}/enable", Verbs="PUT")
@Api(Description="Enable an email integration")
open class EnableEmailIntegration : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The email integration id to enable. Get it from get_email_integrations.
    */
    @ApiMember(Description="The email integration id to enable. Get it from get_email_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableEmailIntegration.responseType
}

/**
* Get an email integration
*/
@Route(Path="/{version}/notifications/email/integrations/{id}", Verbs="GET")
@Api(Description="Get an email integration")
open class GetEmailIntegration : CodeMashRequestBase(), IReturn<GetEmailIntegrationResponse>
{
    /**
    * The email integration id to fetch. Get it from get_email_integrations.
    */
    @ApiMember(Description="The email integration id to fetch. Get it from get_email_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetEmailIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetEmailIntegration.responseType
}

/**
* Gets email integrations
*/
@Route(Path="/{version}/notifications/email/integrations", Verbs="GET")
@Api(Description="Gets email integrations")
open class GetEmailIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetEmailIntegrationsResponse>
{
    companion object { private val responseType = GetEmailIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetEmailIntegrations.responseType
}

@Route(Path="/{version}/notifications/email/integrations", Verbs="POST")
@DataContract
open class SaveEmailIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:EmailIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveEmailIntegration.responseType
}

/**
* Set an email integration as default
*/
@Route(Path="/{version}/notifications/email/integrations/{Id}/default", Verbs="PUT")
@Api(Description="Set an email integration as default")
open class SetEmailsIntegrationAsDefault : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The email integration id to set as default. Get it from get_email_integrations.
    */
    @ApiMember(Description="The email integration id to set as default. Get it from get_email_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SetEmailsIntegrationAsDefault.responseType
}

/**
* Test an email integration
*/
@Route(Path="/{version}/notifications/email/integrations/test", Verbs="POST")
@Api(Description="Test an email integration")
open class TestEmailIntegration : CodeMashRequestBase(), IReturn<TestEmailIntegrationResponse>
{
    /**
    * The email integration id to test. Get it from get_email_integrations.
    */
    @ApiMember(Description="The email integration id to test. Get it from get_email_integrations.", IsRequired=true)
    open var integrationId:String? = null

    /**
    * The recipient email address to send the test email to.
    */
    @ApiMember(Description="The recipient email address to send the test email to.", IsRequired=true)
    open var to:String? = null
    companion object { private val responseType = TestEmailIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestEmailIntegration.responseType
}

/**
* Archive an email template
*/
@Route(Path="/{version}/notifications/email/templates/{Id}/archive", Verbs="PUT")
@Api(Description="Archive an email template")
open class ArchiveEmailTemplateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The email template id to archive. Get it from get_email_templates.
    */
    @ApiMember(Description="The email template id to archive. Get it from get_email_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ArchiveEmailTemplateRequest.responseType
}

/**
* Clone an email template
*/
@Route(Path="/{version}/notifications/email/templates/{Id}/clone", Verbs="POST")
@Api(Description="Clone an email template")
open class CloneEmailTemplateRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The email template id to clone. Get it from get_email_templates.
    */
    @ApiMember(Description="The email template id to clone. Get it from get_email_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CloneEmailTemplateRequest.responseType
}

/**
* Un-archive an email template
*/
@Route(Path="/{version}/notifications/email/templates/{Id}/unarchive", Verbs="PUT")
@Api(Description="Un-archive an email template")
open class UnArchiveEmailTemplateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The email template id to unarchive. Get it from get_email_templates.
    */
    @ApiMember(Description="The email template id to unarchive. Get it from get_email_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UnArchiveEmailTemplateRequest.responseType
}

/**
* Delete an email footer
*/
@Route(Path="/{version}/notifications/email/footers/{id}", Verbs="DELETE")
@Api(Description="Delete an email footer")
open class DeleteEmailFooter : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The email footer id to delete. Get it from get_email_footers.
    */
    @ApiMember(Description="The email footer id to delete. Get it from get_email_footers.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteEmailFooter.responseType
}

/**
* Get an email footer
*/
@Route(Path="/{version}/notifications/email/footers/{id}", Verbs="GET")
@Api(Description="Get an email footer")
open class GetEmailFooter : CodeMashRequestBase(), IReturn<GetEmailFooterResponse>
{
    /**
    * The email footer id to fetch. Get it from get_email_footers.
    */
    @ApiMember(Description="The email footer id to fetch. Get it from get_email_footers.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetEmailFooterResponse::class.java }
    override fun getResponseType(): Any? = GetEmailFooter.responseType
}

/**
* Get email footers
*/
@Route(Path="/{version}/notifications/email/footers", Verbs="GET")
@Api(Description="Get email footers")
open class GetEmailFooters : CodeMashListPaginationRequestBase(), IReturn<GetEmailFootersResponse>
{
    companion object { private val responseType = GetEmailFootersResponse::class.java }
    override fun getResponseType(): Any? = GetEmailFooters.responseType
}

/**
* Save an email footer
*/
@Route(Path="/{version}/notifications/email/footers", Verbs="POST")
@Api(Description="Save an email footer")
open class SaveEmailFooterRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The footer id to update. Omit to create a new footer. Get it from get_email_footers.
    */
    @ApiMember(Description="The footer id to update. Omit to create a new footer. Get it from get_email_footers.")
    open var viewId:String? = null

    /**
    * The display name of the footer.
    */
    @ApiMember(Description="The display name of the footer.", IsRequired=true)
    open var displayName:String? = null

    /**
    * The per-language content translations for this footer.
    */
    @ApiMember(Description="The per-language content translations for this footer.", IsRequired=true)
    open var translations:ArrayList<TranslationDto> = ArrayList<TranslationDto>()
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveEmailFooterRequest.responseType
}

/**
* This endpoint implements the RFC 8058 one-click unsubscribe flow used by mailbox providers.
*/
@Route(Path="/{version}/email/one-click-unsubscribe", Verbs="POST")
@Api(Description="This endpoint implements the RFC 8058 one-click unsubscribe flow used by mailbox providers.")
@DataContract
open class OneClickUnsubscribeRequest : RequestBase(), IReturn<EmptyResponse>
{
    /**
    * Encrypted unsubscribe token. The campaign batcher embedded this value in the List-Unsubscribe header.
    */
    @DataMember
    @ApiMember(Description="Encrypted unsubscribe token. The campaign batcher embedded this value in the List-Unsubscribe header.", IsRequired=true, Name="token", ParameterType="query")
    open var token:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = OneClickUnsubscribeRequest.responseType
}

/**
* Read the marketing e-mail preferences of the person a signed unsubscribe link belongs to. No sign-in: the link is the key.
*/
@Route(Path="/{version}/email/preferences", Verbs="GET")
@Api(Description="Read the marketing e-mail preferences of the person a signed unsubscribe link belongs to. No sign-in: the link is the key.")
@DataContract
open class GetEmailPreferencesByLinkRequest : RequestBase(), IReturn<GetEmailPreferencesByLinkResponse>
{
    /**
    * The signed unsubscribe link token from the e-mail's Preferences or Unsubscribe link.
    */
    @DataMember
    @ApiMember(Description="The signed unsubscribe link token from the e-mail's Preferences or Unsubscribe link.", IsRequired=true, Name="token", ParameterType="query")
    open var token:String? = null
    companion object { private val responseType = GetEmailPreferencesByLinkResponse::class.java }
    override fun getResponseType(): Any? = GetEmailPreferencesByLinkRequest.responseType
}

/**
* Records email clicks handed back with their click ids (nblid).
*/
@Route(Path="/{version}/notifications/email/clicks", Verbs="POST")
@Api(Description="Records email clicks handed back with their click ids (nblid).")
@DataContract
open class RecordEmailClicksRequest : CodeMashRequestBase(), IReturn<RecordEmailClicksResponse>
{
    /**
    * 1 to 500 clicks.
    */
    @DataMember
    @ApiMember(Description="1 to 500 clicks.", IsRequired=true)
    open var clicks:ArrayList<EmailClickDto> = ArrayList<EmailClickDto>()
    companion object { private val responseType = RecordEmailClicksResponse::class.java }
    override fun getResponseType(): Any? = RecordEmailClicksRequest.responseType
}

/**
* Disable SMS service
*/
@Route(Path="/{version}/notifications/sms/disable", Verbs="PUT")
@Api(Description="Disable SMS service")
open class DisableSms : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableSms.responseType
}

/**
* Lists SMS-module dependencies shown before disable
*/
@Route(Path="/{version}/notifications/sms/disable-dependencies", Verbs="GET")
@Api(Description="Lists SMS-module dependencies shown before disable")
open class GetSmsDisableDependencies : CodeMashRequestBase(), IReturn<GetNotificationModuleDisableDependenciesResponse>
{
    companion object { private val responseType = GetNotificationModuleDisableDependenciesResponse::class.java }
    override fun getResponseType(): Any? = GetSmsDisableDependencies.responseType
}

/**
* Enable SMS service
*/
@Route(Path="/{version}/notifications/sms/enable", Verbs="PUT")
@Api(Description="Enable SMS service")
open class EnableSms : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableSms.responseType
}

/**
* Archives sms template
*/
@Route(Path="/{version}/notifications/sms/templates/{Id}/archive", Verbs="PUT")
@Api(Description="Archives sms template")
open class ArchiveSmsTemplateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The SMS template id to archive. Get it from get_sms_templates.
    */
    @ApiMember(Description="The SMS template id to archive. Get it from get_sms_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ArchiveSmsTemplateRequest.responseType
}

/**
* Clones sms template
*/
@Route(Path="/{version}/notifications/sms/templates/{Id}/clone", Verbs="POST")
@Api(Description="Clones sms template")
open class CloneSmsTemplateRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The SMS template id to clone. Get it from get_sms_templates.
    */
    @ApiMember(Description="The SMS template id to clone. Get it from get_sms_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CloneSmsTemplateRequest.responseType
}

/**
* Create SMS template
*/
@Route(Path="/{version}/notifications/sms/templates", Verbs="POST")
@Api(Description="Create SMS template")
open class CreateSmsTemplateRequest : SaveSmsTemplate(), IReturn<IdResponse>
{
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateSmsTemplateRequest.responseType
}

/**
* Delete Sms Template for particular project
*/
@Route(Path="/{version}/notifications/sms/templates/{Id}", Verbs="DELETE")
@Api(Description="Delete Sms Template for particular project")
open class DeleteSmsTemplateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The SMS template id to delete. Get it from get_sms_templates.
    */
    @ApiMember(Description="The SMS template id to delete. Get it from get_sms_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteSmsTemplateRequest.responseType
}

/**
* Gets sms template by id
*/
@Route(Path="/{version}/notifications/sms/templates/{id}", Verbs="GET")
@Api(Description="Gets sms template by id")
open class GetSmsTemplate : CodeMashRequestBase(), IReturn<GetSmsTemplateResponse>
{
    /**
    * The SMS template id to fetch. Get it from get_sms_templates.
    */
    @ApiMember(Description="The SMS template id to fetch. Get it from get_sms_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetSmsTemplateResponse::class.java }
    override fun getResponseType(): Any? = GetSmsTemplate.responseType
}

/**
* Gets sms templates
*/
@Route(Path="/{version}/notifications/sms/templates", Verbs="GET")
@Api(Description="Gets sms templates")
open class GetSmsTemplates : CodeMashListPaginationRequestBase(), IReturn<GetSmsTemplatesResponse>
{
    /**
    * Set true to include archived templates.
    */
    @ApiMember(Description="Set true to include archived templates.")
    open var showArchived:Boolean? = null

    /**
    * Optional: return only the template with this id.
    */
    @ApiMember(Description="Optional: return only the template with this id.")
    open var templateId:String? = null
    companion object { private val responseType = GetSmsTemplatesResponse::class.java }
    override fun getResponseType(): Any? = GetSmsTemplates.responseType
}

/**
* Goes through the Sms template and returns all the tokens that are used in the template translations
*/
@Route(Path="/{version}/notifications/sms/templates/{id}/tokens", Verbs="GET")
@Api(Description="Goes through the Sms template and returns all the tokens that are used in the template translations")
open class GetSmsMessageContentTokens : CodeMashRequestBase(), IReturn<GetSmsMessageContentTokensResponse>
{
    /**
    * The SMS template id. Get it from get_sms_templates.
    */
    @ApiMember(Description="The SMS template id. Get it from get_sms_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetSmsMessageContentTokensResponse::class.java }
    override fun getResponseType(): Any? = GetSmsMessageContentTokens.responseType
}

/**
* Runs the SMS Razor template, returns the bound text or the list of unresolved tokens.
*/
@Route(Path="/{version}/notifications/sms/templates/render", Verbs="POST")
@Api(Description="Runs the SMS Razor template, returns the bound text or the list of unresolved tokens.")
open class RenderSms : CodeMashRequestBase(), IReturn<RenderSmsTextResponse>
{
    /**
    * The Razor SMS template code to render.
    */
    @ApiMember(Description="The Razor SMS template code to render.")
    open var code:String? = null

    /**
    * Token name/value pairs to bind into the template.
    */
    @ApiMember(Description="Token name/value pairs to bind into the template.")
    open var tokens:ArrayList<TokenMappingDto>? = null

    /**
    * Set true when rendering for a preview (relaxes some validation).
    */
    @ApiMember(Description="Set true when rendering for a preview (relaxes some validation).")
    open var isForPreview:Boolean? = null

    /**
    * A trigger event to simulate (the dashboard's Test Tokens panel): the trigger type, its action and real test data — a collection and a record, a file, a received payment webhook or a user. Set = the event's tokens (Record.*, File.*, Payment.*, Order.*, User.*) and every New / Old binding in Tokens are filled the way the real trigger fills them when it sends. Nothing is saved.
    */
    @ApiMember(Description="A trigger event to simulate (the dashboard's Test Tokens panel): the trigger type, its action and real test data — a collection and a record, a file, a received payment webhook or a user. Set = the event's tokens (Record.*, File.*, Payment.*, Order.*, User.*) and every New / Old binding in Tokens are filled the way the real trigger fills them when it sends. Nothing is saved.")
    open var triggerEvent:TriggerPreviewEventDto? = null
    companion object { private val responseType = RenderSmsTextResponse::class.java }
    override fun getResponseType(): Any? = RenderSms.responseType
}

/**
* Un-archives sms template
*/
@Route(Path="/{version}/notifications/sms/templates/{Id}/unarchive", Verbs="PUT")
@Api(Description="Un-archives sms template")
open class UnArchiveSmsTemplateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The SMS template id to unarchive.
    */
    @ApiMember(Description="The SMS template id to unarchive.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UnArchiveSmsTemplateRequest.responseType
}

/**
* Edit sms template
*/
@Route(Path="/{version}/notifications/sms/templates", Verbs="PUT")
@Api(Description="Edit sms template")
open class UpdateSmsTemplateRequest : SaveSmsTemplate(), IReturn<IdResponse>
{
    /**
    * The SMS template id to update. Get it from get_sms_templates.
    */
    @ApiMember(Description="The SMS template id to update. Get it from get_sms_templates.", IsRequired=true)
    open var viewId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = UpdateSmsTemplateRequest.responseType
}

/**
* Gets SMS settings
*/
@Route(Path="/{version}/notifications/sms/settings", Verbs="GET")
@Api(Description="Gets SMS settings")
open class GetSmsSettings : CodeMashRequestBase(), IReturn<GetSmsSettingsResponse>
{
    /**
    * Unused legacy parameter; leave empty.
    */
    @ApiMember(Description="Unused legacy parameter; leave empty.")
    open var id:String? = null
    companion object { private val responseType = GetSmsSettingsResponse::class.java }
    override fun getResponseType(): Any? = GetSmsSettings.responseType
}

/**
* Confirm that you received the test SMS delivery.
*/
@Route(Path="/{version}/notifications/sms/integrations/confirm-human-delivery", Verbs="POST")
@Api(Description="Confirm that you received the test SMS delivery.")
@DataContract
open class ConfirmSmsIntegrationHumanDeliveryRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The SMS integration id being verified. Get it from get_sms_integrations.
    */
    @DataMember
    @ApiMember(Description="The SMS integration id being verified. Get it from get_sms_integrations.")
    open var integrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ConfirmSmsIntegrationHumanDeliveryRequest.responseType
}

/**
* Delete integration for particular project
*/
@Route(Path="/{version}/notifications/sms/integrations/{Id}", Verbs="DELETE")
@Api(Description="Delete integration for particular project")
open class DeleteSmsIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The SMS integration id to delete. Get it from get_sms_integrations.
    */
    @ApiMember(Description="The SMS integration id to delete. Get it from get_sms_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteSmsIntegrationRequest.responseType
}

/**
* Disable integration for particular project
*/
@Route(Path="/{version}/notifications/sms/integrations/{Id}/disable", Verbs="PUT")
@Api(Description="Disable integration for particular project")
open class DisableSmsIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The SMS integration id to disable. Get it from get_sms_integrations.
    */
    @ApiMember(Description="The SMS integration id to disable. Get it from get_sms_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableSmsIntegrationRequest.responseType
}

/**
* Enable integration for particular project
*/
@Route(Path="/{version}/notifications/sms/integrations/{Id}/enable", Verbs="PUT")
@Api(Description="Enable integration for particular project")
open class EnableSmsIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The SMS integration id to enable. Get it from get_sms_integrations.
    */
    @ApiMember(Description="The SMS integration id to enable. Get it from get_sms_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableSmsIntegrationRequest.responseType
}

/**
* Gets integration by specified Id
*/
@Route(Path="/{version}/notifications/sms/integrations/{id}", Verbs="GET")
@Api(Description="Gets integration by specified Id")
open class GetSmsIntegration : CodeMashRequestBase(), IReturn<GetSmsIntegrationResponse>
{
    /**
    * The SMS integration id to fetch. Get it from get_sms_integrations.
    */
    @ApiMember(Description="The SMS integration id to fetch. Get it from get_sms_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetSmsIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetSmsIntegration.responseType
}

/**
* Gets sms integrations
*/
@Route(Path="/{version}/notifications/sms/integrations", Verbs="GET")
@Api(Description="Gets sms integrations")
open class GetSmsIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetSmsIntegrationsResponse>
{
    companion object { private val responseType = GetSmsIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetSmsIntegrations.responseType
}

@Route(Path="/{version}/notifications/sms/integrations", Verbs="POST")
@DataContract
open class SaveSmsIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:SmsIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveSmsIntegration.responseType
}

/**
* Sets integration as default
*/
@Route(Path="/{version}/notifications/sms/integrations/{Id}/default", Verbs="PUT")
@Api(Description="Sets integration as default")
open class SetSmsIntegrationAsDefaultRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The SMS integration id to set as default. Get it from get_sms_integrations.
    */
    @ApiMember(Description="The SMS integration id to set as default. Get it from get_sms_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SetSmsIntegrationAsDefaultRequest.responseType
}

/**
* Test SMS integration
*/
@Route(Path="/{version}/notifications/sms/integrations/test", Verbs="POST")
@Api(Description="Test SMS integration")
open class TestSmsIntegration : CodeMashRequestBase(), IReturn<TestSmsIntegrationResponse>
{
    /**
    * The SMS integration id to test. Get it from get_sms_integrations.
    */
    @ApiMember(Description="The SMS integration id to test. Get it from get_sms_integrations.")
    open var integrationId:String? = null

    /**
    * Optional phone number (international format) to send the test SMS to.
    */
    @ApiMember(Description="Optional phone number (international format) to send the test SMS to.")
    open var to:String? = null
    companion object { private val responseType = TestSmsIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestSmsIntegration.responseType
}

@Route(Path="/{version}/code/disable", Verbs="PUT")
open class DisableCode : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableCode.responseType
}

@Route(Path="/{version}/code/enable", Verbs="PUT")
open class EnableCode : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableCode.responseType
}

@Route(Path="/{version}/code/workflows", Verbs="PUT")
@DataContract
open class SaveCodeWorkflow : CodeMashRequestBase(), IReturn<WorkflowResponse>
{
    /**
    * The definition (JSON Schema v1 from GET /code/workflows/schema).
    */
    @DataMember
    @ApiMember(Description="The definition (JSON Schema v1 from GET /code/workflows/schema).", IsRequired=true)
    open var definition:WorkflowDefinitionDto? = null

    /**
    * The canvas document of the Cloud visual builder (JSON text, where the steps are drawn). Leave it out: the stored one stays.
    */
    @DataMember
    @ApiMember(Description="The canvas document of the Cloud visual builder (JSON text, where the steps are drawn). Leave it out: the stored one stays.")
    open var canvas:String? = null
    companion object { private val responseType = WorkflowResponse::class.java }
    override fun getResponseType(): Any? = SaveCodeWorkflow.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/canvas", Verbs="PUT")
@DataContract
open class SaveCodeWorkflowCanvas : CodeMashRequestBase(), IReturn<WorkflowResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null

    /**
    * The canvas document as JSON text (an object, 64 KB at most). Empty or absent: back to the automatic layout.
    */
    @DataMember
    @ApiMember(Description="The canvas document as JSON text (an object, 64 KB at most). Empty or absent: back to the automatic layout.")
    open var canvas:String? = null
    companion object { private val responseType = WorkflowResponse::class.java }
    override fun getResponseType(): Any? = SaveCodeWorkflowCanvas.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/start-event", Verbs="PUT")
@DataContract
open class SetCodeWorkflowStartEvent : CodeMashRequestBase(), IReturn<WorkflowResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null

    /**
    * { source, event, schema? (database), condition? }
    */
    @DataMember
    @ApiMember(Description="{ source, event, schema? (database), condition? }", IsRequired=true)
    open var start:WorkflowStartEventDto? = null
    companion object { private val responseType = WorkflowResponse::class.java }
    override fun getResponseType(): Any? = SetCodeWorkflowStartEvent.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/publish", Verbs="POST")
@DataContract
open class PublishCodeWorkflow : CodeMashRequestBase(), IReturn<WorkflowResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = WorkflowResponse::class.java }
    override fun getResponseType(): Any? = PublishCodeWorkflow.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/draft", Verbs="GET")
@DataContract
open class GetCodeWorkflowDraft : CodeMashRequestBase(), IReturn<WorkflowResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = WorkflowResponse::class.java }
    override fun getResponseType(): Any? = GetCodeWorkflowDraft.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/draft", Verbs="DELETE")
@DataContract
open class DiscardCodeWorkflowDraft : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DiscardCodeWorkflowDraft.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/versions", Verbs="GET")
@DataContract
open class GetCodeWorkflowVersions : CodeMashRequestBase(), IReturn<WorkflowVersionsResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = WorkflowVersionsResponse::class.java }
    override fun getResponseType(): Any? = GetCodeWorkflowVersions.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/versions/diff", Verbs="GET")
@DataContract
open class GetCodeWorkflowVersionDiff : CodeMashRequestBase(), IReturn<WorkflowVersionDiffResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null

    /**
    * The earlier version.
    */
    @DataMember
    @ApiMember(DataType="integer", Description="The earlier version.", IsRequired=true)
    open var fromVersion:Int? = null

    /**
    * The later version.
    */
    @DataMember
    @ApiMember(DataType="integer", Description="The later version.", IsRequired=true)
    open var toVersion:Int? = null
    companion object { private val responseType = WorkflowVersionDiffResponse::class.java }
    override fun getResponseType(): Any? = GetCodeWorkflowVersionDiff.responseType
}

@Route(Path="/{version}/code/workflows/validate", Verbs="POST")
@DataContract
open class ValidateCodeWorkflow : CodeMashRequestBase(), IReturn<ValidateCodeWorkflowResponse>
{
    @DataMember
    @ApiMember(IsRequired=true)
    open var definition:WorkflowDefinitionDto? = null
    companion object { private val responseType = ValidateCodeWorkflowResponse::class.java }
    override fun getResponseType(): Any? = ValidateCodeWorkflow.responseType
}

@Route(Path="/{version}/code/workflows", Verbs="GET")
@DataContract
open class GetCodeWorkflows : CodeMashListPaginationRequestBase(), IReturn<WorkflowsResponse>
{
    /**
    * Only enabled (true) or only disabled (false) workflows.
    */
    @DataMember
    @ApiMember(Description="Only enabled (true) or only disabled (false) workflows.")
    open var isEnabled:Boolean? = null

    /**
    * Only workflows whose name contains this text (any case). Empty = every workflow.
    */
    @DataMember
    @ApiMember(Description="Only workflows whose name contains this text (any case). Empty = every workflow.")
    open var search:String? = null
    companion object { private val responseType = WorkflowsResponse::class.java }
    override fun getResponseType(): Any? = GetCodeWorkflows.responseType
}

@Route(Path="/{version}/code/workflows/{Id}", Verbs="GET")
@DataContract
open class GetCodeWorkflow : CodeMashRequestBase(), IReturn<WorkflowResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null

    /**
    * A pinned published version; absent = the latest.
    */
    @DataMember
    @ApiMember(DataType="integer", Description="A pinned published version; absent = the latest.")
    open var pinnedVersion:Int? = null
    companion object { private val responseType = WorkflowResponse::class.java }
    override fun getResponseType(): Any? = GetCodeWorkflow.responseType
}

@Route(Path="/{version}/code/workflows/{Id}", Verbs="DELETE")
@DataContract
open class DeleteCodeWorkflow : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteCodeWorkflow.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/enable", Verbs="PUT")
@DataContract
open class EnableCodeWorkflow : CodeMashRequestBase(), IReturn<WorkflowResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = WorkflowResponse::class.java }
    override fun getResponseType(): Any? = EnableCodeWorkflow.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/disable", Verbs="PUT")
@DataContract
open class DisableCodeWorkflow : CodeMashRequestBase(), IReturn<WorkflowResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = WorkflowResponse::class.java }
    override fun getResponseType(): Any? = DisableCodeWorkflow.responseType
}

@Route(Path="/{version}/code/workflows/schema", Verbs="GET")
@DataContract
open class GetCodeWorkflowSchema : CodeMashRequestBase(), IReturn<WorkflowSchemaResponse>
{
    companion object { private val responseType = WorkflowSchemaResponse::class.java }
    override fun getResponseType(): Any? = GetCodeWorkflowSchema.responseType
}

@Route(Path="/{version}/code/workflows/enable", Verbs="PUT")
@DataContract
open class EnableCodeWorkflows : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableCodeWorkflows.responseType
}

@Route(Path="/{version}/code/workflows/disable", Verbs="PUT")
@DataContract
open class DisableCodeWorkflows : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableCodeWorkflows.responseType
}

@Route(Path="/{version}/code/marketplace/listings/{ListingViewId}", Verbs="GET")
open class GetMarketplaceListing : CodeMashRequestBase(), IReturn<GetMarketplaceListingResponse>
{
    /**
    * Listing view id (ml_…), from get_marketplace_listings.
    */
    @ApiMember(Description="Listing view id (ml_…), from get_marketplace_listings.", IsRequired=true)
    open var listingViewId:String? = null
    companion object { private val responseType = GetMarketplaceListingResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceListing.responseType
}

@Route(Path="/{version}/code/marketplace/listings/{ListingViewId}/functions/{FunctionKey}/tokens", Verbs="GET")
open class GetMarketplaceListingFunctionTokens : CodeMashRequestBase(), IReturn<GetMarketplaceTokensResponse>
{
    /**
    * Marketplace listing view id, from get_marketplace_listings.
    */
    @ApiMember(Description="Marketplace listing view id, from get_marketplace_listings.", IsRequired=true)
    open var listingViewId:String? = null

    /**
    * Function key on the listing, from get_marketplace_listings.
    */
    @ApiMember(Description="Function key on the listing, from get_marketplace_listings.", IsRequired=true)
    open var functionKey:String? = null
    companion object { private val responseType = GetMarketplaceTokensResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceListingFunctionTokens.responseType
}

@Route(Path="/{version}/code/marketplace/listings", Verbs="GET")
open class GetMarketplaceListings : CodeMashListPaginationRequestBase(), IReturn<GetMarketplaceListingsResponse>
{
    /**
    * Filter by one or more categories (Crm, Erp, Communication, etc.).
    */
    @ApiMember(Description="Filter by one or more categories (Crm, Erp, Communication, etc.).")
    open var categories:ArrayList<MarketplaceCategory>? = null

    /**
    * Filter by transport (Mcp, Rest, Code).
    */
    @ApiMember(Description="Filter by transport (Mcp, Rest, Code).")
    open var transports:ArrayList<MarketplaceTransport>? = null

    /**
    * Free-text search over the listing's display name, vendor, and description.
    */
    @ApiMember(Description="Free-text search over the listing's display name, vendor, and description.")
    open var search:String? = null

    /**
    * If true, return only listings curated and verified by Norbix.
    */
    @ApiMember(Description="If true, return only listings curated and verified by Norbix.")
    open var officialOnly:Boolean? = null

    /**
    * Filter by curated tag slugs (e.g. ai-llm, messaging, crm). Matches listings carrying any of the given tags.
    */
    @ApiMember(Description="Filter by curated tag slugs (e.g. ai-llm, messaging, crm). Matches listings carrying any of the given tags.")
    open var tags:ArrayList<String>? = null

    /**
    * Filter by where the listing's functions come from: Norbix (seeded by Norbix), Mcp (an MCP server's tools) or Composio (a Composio toolkit's tools, run with your own Composio key). Matches listings of any of the given sources.
    */
    @ApiMember(Description="Filter by where the listing's functions come from: Norbix (seeded by Norbix), Mcp (an MCP server's tools) or Composio (a Composio toolkit's tools, run with your own Composio key). Matches listings of any of the given sources.")
    open var sources:ArrayList<MarketplaceListingSource>? = null

    /**
    * Connector (the default) or Workflow: a curated workflow to install as a draft with install_marketplace_workflow.
    */
    @ApiMember(Description="Connector (the default) or Workflow: a curated workflow to install as a draft with install_marketplace_workflow.")
    open var kind:MarketplaceListingKind? = null
    companion object { private val responseType = GetMarketplaceListingsResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceListings.responseType
}

@Route(Path="/{version}/code/marketplace/listings/{ListingViewId}/tools", Verbs="GET")
open class GetMarketplaceListingTools : CodeMashRequestBase(), IReturn<GetMarketplaceListingToolsResponse>
{
    /**
    * Listing view id (ml_…), from get_marketplace_listings.
    */
    @ApiMember(Description="Listing view id (ml_…), from get_marketplace_listings.", IsRequired=true)
    open var listingViewId:String? = null

    /**
    * Tools per page, 1 to 100 (default 25).
    */
    @ApiMember(Description="Tools per page, 1 to 100 (default 25).")
    open var pageSize:Int? = null

    /**
    * The key of the last tool of the previous page; empty for the first page.
    */
    @ApiMember(Description="The key of the last tool of the previous page; empty for the first page.")
    open var startingAfter:String? = null

    /**
    * Only tools whose key or name starts with this text (any case), e.g. GMAIL_FETCH or send.
    */
    @ApiMember(Description="Only tools whose key or name starts with this text (any case), e.g. GMAIL_FETCH or send.")
    open var prefix:String? = null
    companion object { private val responseType = GetMarketplaceListingToolsResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceListingTools.responseType
}

@Route(Path="/{version}/code/marketplace/listings/{ListingViewId}/install-workflow", Verbs="POST")
@DataContract
open class InstallMarketplaceWorkflow : CodeMashRequestBase(), IReturn<WorkflowResponse>
{
    /**
    * ml_… a listing of kind Workflow.
    */
    @DataMember
    @ApiMember(Description="ml_… a listing of kind Workflow.", IsRequired=true)
    open var listingViewId:String? = null

    /**
    * The new workflow's name; absent = the listing's.
    */
    @DataMember
    @ApiMember(Description="The new workflow's name; absent = the listing's.")
    open var name:String? = null

    /**
    * usr_… the execution identity; absent = the env's default.
    */
    @DataMember
    @ApiMember(Description="usr_… the execution identity; absent = the env's default.")
    open var executionIdentityId:String? = null

    /**
    * A value for every reference the listing declares, by key: a collection name, a template id, an integration id.
    */
    @DataMember
    @ApiMember(Description="A value for every reference the listing declares, by key: a collection name, a template id, an integration id.", IsRequired=true)
    open var references:HashMap<String,String> = HashMap<String,String>()
    companion object { private val responseType = WorkflowResponse::class.java }
    override fun getResponseType(): Any? = InstallMarketplaceWorkflow.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/access", Verbs="GET")
open class GetMarketplaceIntegrationAccess : CodeMashRequestBase(), IReturn<GetMarketplaceIntegrationAccessResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = GetMarketplaceIntegrationAccessResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceIntegrationAccess.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/access/roles", Verbs="PUT")
@DataContract
open class SetMarketplaceIntegrationRoleAccess : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @DataMember
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null

    /**
    * The role's composite id: acc_…_nr_… (account / team role) or pr_…_nr_… (project role).
    */
    @DataMember
    @ApiMember(Description="The role's composite id: acc_…_nr_… (account / team role) or pr_…_nr_… (project role).", IsRequired=true)
    open var roleId:String? = null

    /**
    * None, Viewer, FunctionsOnly, ReadOnly or FullAccess.
    */
    @DataMember
    @ApiMember(Description="None, Viewer, FunctionsOnly, ReadOnly or FullAccess.")
    @SerializedName("package") open var Package:MarketplaceAccessLevel? = null

    /**
    * True to also give the Manage package (edit the connection, its secrets, validation and functions).
    */
    @DataMember
    @ApiMember(Description="True to also give the Manage package (edit the connection, its secrets, validation and functions).")
    open var manage:Boolean? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SetMarketplaceIntegrationRoleAccess.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/access/roles/custom", Verbs="POST")
@DataContract
open class SaveMarketplaceIntegrationCustomAccess : CodeMashRequestBase(), IReturn<SaveMarketplaceIntegrationCustomAccessResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @DataMember
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null

    /**
    * The role's composite id: acc_…_nr_… or pr_…_nr_….
    */
    @DataMember
    @ApiMember(Description="The role's composite id: acc_…_nr_… or pr_…_nr_….", IsRequired=true)
    open var roleId:String? = null

    /**
    * The package to start from: None, Viewer, FunctionsOnly, ReadOnly or FullAccess.
    */
    @DataMember
    @ApiMember(Description="The package to start from: None, Viewer, FunctionsOnly, ReadOnly or FullAccess.")
    open var basePackage:MarketplaceAccessLevel? = null

    /**
    * Tool names the role may run (from the connection's tools).
    */
    @DataMember
    @ApiMember(Description="Tool names the role may run (from the connection's tools).")
    open var tools:ArrayList<String> = ArrayList<String>()

    /**
    * Function ids (func_…) of this connection the role may run.
    */
    @DataMember
    @ApiMember(Description="Function ids (func_…) of this connection the role may run.")
    open var functions:ArrayList<String> = ArrayList<String>()

    /**
    * True to include the Manage rights (edit the connection, its secrets, validation and functions).
    */
    @DataMember
    @ApiMember(Description="True to include the Manage rights (edit the connection, its secrets, validation and functions).")
    open var manage:Boolean? = null

    /**
    * True to write a new policy for this role only when its current custom policy is shared with other roles.
    */
    @DataMember
    @ApiMember(Description="True to write a new policy for this role only when its current custom policy is shared with other roles.")
    open var newPolicyForThisRoleOnly:Boolean? = null
    companion object { private val responseType = SaveMarketplaceIntegrationCustomAccessResponse::class.java }
    override fun getResponseType(): Any? = SaveMarketplaceIntegrationCustomAccess.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}", Verbs="DELETE")
open class DeleteMarketplaceIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = DeleteMarketplaceIntegration.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/disable", Verbs="POST")
open class DisableMarketplaceIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = DisableMarketplaceIntegration.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/enable", Verbs="POST")
open class EnableMarketplaceIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = EnableMarketplaceIntegration.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}", Verbs="GET")
open class GetMarketplaceIntegration : CodeMashRequestBase(), IReturn<GetMarketplaceIntegrationResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = GetMarketplaceIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceIntegration.responseType
}

@Route(Path="/{version}/code/marketplace/integrations", Verbs="GET")
open class GetMarketplaceIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetMarketplaceIntegrationsResponse>
{
    companion object { private val responseType = GetMarketplaceIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceIntegrations.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/tools", Verbs="GET")
open class GetMarketplaceIntegrationTools : CodeMashRequestBase(), IReturn<GetMarketplaceIntegrationToolsResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = GetMarketplaceIntegrationToolsResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceIntegrationTools.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/oauth/start", Verbs="POST")
open class StartMarketplaceIntegrationSignIn : CodeMashRequestBase(), IReturn<StartMarketplaceIntegrationSignInResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = StartMarketplaceIntegrationSignInResponse::class.java }
    override fun getResponseType(): Any? = StartMarketplaceIntegrationSignIn.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/oauth/sign-out", Verbs="POST")
open class SignOutMarketplaceIntegration : CodeMashRequestBase(), IReturn<SignOutMarketplaceIntegrationResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = SignOutMarketplaceIntegrationResponse::class.java }
    override fun getResponseType(): Any? = SignOutMarketplaceIntegration.responseType
}

@Route(Path="/{version}/code/marketplace/integrations", Verbs="POST")
@DataContract
open class SaveMarketplaceIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The marketplace integration to install, from a get_marketplace_listings entry.
    */
    @DataMember
    @ApiMember(Description="The marketplace integration to install, from a get_marketplace_listings entry.", IsRequired=true)
    open var integration:MarketplaceIntegrationDto? = null

    @DataMember
    open var secrets:HashMap<String,String> = HashMap<String,String>()

    /**
    * Composio listings only: a new Composio API key. Creates the project's Composio integration in the same save. Send it or config.composioIntegrationId, not both. Write-only.
    */
    @DataMember
    @ApiMember(Description="Composio listings only: a new Composio API key. Creates the project's Composio integration in the same save. Send it or config.composioIntegrationId, not both. Write-only.")
    open var composioApiKey:String? = null

    /**
    * Composio listings only: the name of the Composio integration created from composioApiKey (default Composio). Needs composioApiKey.
    */
    @DataMember
    @ApiMember(Description="Composio listings only: the name of the Composio integration created from composioApiKey (default Composio). Needs composioApiKey.")
    open var composioIntegrationName:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveMarketplaceIntegration.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/secrets", Verbs="PUT")
@DataContract
open class ReplaceMarketplaceIntegrationSecretsRequest : CodeMashRequestBase(), IReturn<EmptyMarketplaceSecretsResponse>
{
    /**
    * Integration view id (int_…).
    */
    @DataMember
    @ApiMember(Description="Integration view id (int_…).", IsRequired=true)
    open var integrationViewId:String? = null

    @DataMember
    open var secrets:HashMap<String,String> = HashMap<String,String>()
    companion object { private val responseType = EmptyMarketplaceSecretsResponse::class.java }
    override fun getResponseType(): Any? = ReplaceMarketplaceIntegrationSecretsRequest.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/secrets/reveal", Verbs="POST")
@DataContract
open class RevealMarketplaceIntegrationSecretsRequest : CodeMashRequestBase(), IReturn<RevealMarketplaceIntegrationSecretsResponse>
{
    /**
    * Integration view id (int_…).
    */
    @DataMember
    @ApiMember(Description="Integration view id (int_…).", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = RevealMarketplaceIntegrationSecretsResponse::class.java }
    override fun getResponseType(): Any? = RevealMarketplaceIntegrationSecretsRequest.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/test", Verbs="POST")
open class TestMarketplaceIntegration : CodeMashRequestBase(), IReturn<TestMarketplaceIntegrationResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = TestMarketplaceIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestMarketplaceIntegration.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/token-mappings", Verbs="PUT")
@DataContract
open class SetMarketplaceIntegrationTokenMappingsRequest : CodeMashRequestBase(), IReturn<SetMarketplaceIntegrationTokenMappingsResponse>
{
    /**
    * Integration view id (int_…).
    */
    @DataMember
    @ApiMember(Description="Integration view id (int_…).", IsRequired=true)
    open var integrationViewId:String? = null

    @DataMember
    open var tokenMappings:ArrayList<TokenMappingDto> = ArrayList<TokenMappingDto>()
    companion object { private val responseType = SetMarketplaceIntegrationTokenMappingsResponse::class.java }
    override fun getResponseType(): Any? = SetMarketplaceIntegrationTokenMappingsRequest.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/functions/{FunctionViewId}", Verbs="DELETE")
open class DeleteMarketplaceFunction : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null

    /**
    * Function view id, from get_marketplace_functions.
    */
    @ApiMember(Description="Function view id, from get_marketplace_functions.", IsRequired=true)
    open var functionViewId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = DeleteMarketplaceFunction.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/functions/{FunctionViewId}/disable", Verbs="POST")
open class DisableMarketplaceFunction : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null

    /**
    * Function view id, from get_marketplace_functions.
    */
    @ApiMember(Description="Function view id, from get_marketplace_functions.", IsRequired=true)
    open var functionViewId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = DisableMarketplaceFunction.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/functions/{FunctionViewId}/enable", Verbs="POST")
open class EnableMarketplaceFunction : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null

    /**
    * Function view id, from get_marketplace_functions.
    */
    @ApiMember(Description="Function view id, from get_marketplace_functions.", IsRequired=true)
    open var functionViewId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = EnableMarketplaceFunction.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/functions/{FunctionViewId}", Verbs="GET")
open class GetMarketplaceFunction : CodeMashRequestBase(), IReturn<GetMarketplaceFunctionResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null

    /**
    * Function view id, from get_marketplace_functions.
    */
    @ApiMember(Description="Function view id, from get_marketplace_functions.", IsRequired=true)
    open var functionViewId:String? = null
    companion object { private val responseType = GetMarketplaceFunctionResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceFunction.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/functions", Verbs="GET")
open class GetMarketplaceFunctions : CodeMashListPaginationRequestBase(), IReturn<GetMarketplaceFunctionsResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null
    companion object { private val responseType = GetMarketplaceFunctionsResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceFunctions.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/catalog", Verbs="GET")
@DataContract
open class GetMarketplaceFunctionCatalog : CodeMashRequestBase(), IReturn<GetMarketplaceFunctionCatalogResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @DataMember
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null

    /**
    * Functions per page, 1 to 500 (default 500).
    */
    @DataMember
    @ApiMember(Description="Functions per page, 1 to 500 (default 500).")
    open var pageSize:Int? = null

    /**
    * The functionKey of the last function of the previous page; empty for the first page.
    */
    @DataMember
    @ApiMember(Description="The functionKey of the last function of the previous page; empty for the first page.")
    open var startingAfter:String? = null

    /**
    * Only functions whose functionKey or name starts with this text (any case), e.g. GMAIL_FETCH or fetch.
    */
    @DataMember
    @ApiMember(Description="Only functions whose functionKey or name starts with this text (any case), e.g. GMAIL_FETCH or fetch.")
    open var prefix:String? = null
    companion object { private val responseType = GetMarketplaceFunctionCatalogResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceFunctionCatalog.responseType
}

@Route(Path="/{version}/code/marketplace/functions/runs", Verbs="GET")
open class GetMarketplaceFunctionRuns : CodeMashRequestBase(), IReturn<GetMarketplaceFunctionRunsResponse>
{
    /**
    * The marketplace function whose runs to list, from every source (func_…). One of functionId / triggerId / taskId.
    */
    @ApiMember(Description="The marketplace function whose runs to list, from every source (func_…). One of functionId / triggerId / taskId.")
    open var functionId:String? = null

    /**
    * The trigger whose marketplace function runs to list (trg_…). One of functionId / triggerId / taskId.
    */
    @ApiMember(Description="The trigger whose marketplace function runs to list (trg_…). One of functionId / triggerId / taskId.")
    open var triggerId:String? = null

    /**
    * The scheduler task whose marketplace function runs to list (tsk_…). One of functionId / triggerId / taskId.
    */
    @ApiMember(Description="The scheduler task whose marketplace function runs to list (tsk_…). One of functionId / triggerId / taskId.")
    open var taskId:String? = null

    /**
    * The MCP connection whose tool runs to list — the calls an AI chat made to one of its tools without a saved function (int_…). One of functionId / triggerId / taskId / integrationId.
    */
    @ApiMember(Description="The MCP connection whose tool runs to list — the calls an AI chat made to one of its tools without a saved function (int_…). One of functionId / triggerId / taskId / integrationId.")
    open var integrationId:String? = null

    /**
    * How many runs, newest first: 1-50. Default 20.
    */
    @ApiMember(DataType="integer", Description="How many runs, newest first: 1-50. Default 20.")
    open var limit:Int? = null
    companion object { private val responseType = GetMarketplaceFunctionRunsResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceFunctionRuns.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/functions/{FunctionViewId}/tokens", Verbs="GET")
open class GetMarketplaceFunctionTokens : CodeMashRequestBase(), IReturn<GetMarketplaceTokensResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null

    /**
    * Function view id, from get_marketplace_functions.
    */
    @ApiMember(Description="Function view id, from get_marketplace_functions.", IsRequired=true)
    open var functionViewId:String? = null
    companion object { private val responseType = GetMarketplaceTokensResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceFunctionTokens.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/functions/preview-document", Verbs="POST")
@DataContract
open class PreviewMarketplaceFunctionDocument : CodeMashRequestBase(), IReturn<PreviewMarketplaceFunctionDocumentResponse>
{
    /**
    * Integration view id of the function's connection.
    */
    @DataMember
    @ApiMember(Description="Integration view id of the function's connection.", IsRequired=true)
    open var integrationViewId:String? = null

    /**
    * The function as the editor holds it: functionKey pdf.fromHtml, its arguments (template, header, footer, fileName, folder, paper …) and mapped tokens. It is not saved.
    */
    @DataMember
    @ApiMember(Description="The function as the editor holds it: functionKey pdf.fromHtml, its arguments (template, header, footer, fileName, folder, paper …) and mapped tokens. It is not saved.", IsRequired=true)
    open var function:MarketplaceFunctionDto? = null

    /**
    * Test values of the request bag (@Model.Request.*). Never saved.
    */
    @DataMember
    @ApiMember(Description="Test values of the request bag (@Model.Request.*). Never saved.")
    open var payload:HashMap<String,Object>? = null

    /**
    * A database trigger event to mimic (the dashboard's test data, the same shape the template render routes take): type Schema, the collection, the record, the action in 'when' (OnInserted — the default —, OnUpdated, OnDeleted) and, for an update, recordBeforeId as the record before the change. The document is filled from the record the way a database trigger fills it. Nothing is saved.
    */
    @DataMember
    @ApiMember(Description="A database trigger event to mimic (the dashboard's test data, the same shape the template render routes take): type Schema, the collection, the record, the action in 'when' (OnInserted — the default —, OnUpdated, OnDeleted) and, for an update, recordBeforeId as the record before the change. The document is filled from the record the way a database trigger fills it. Nothing is saved.")
    open var triggerEvent:TriggerPreviewEventDto? = null
    companion object { private val responseType = PreviewMarketplaceFunctionDocumentResponse::class.java }
    override fun getResponseType(): Any? = PreviewMarketplaceFunctionDocument.responseType
}

@Route(Path="/{version}/code/marketplace/integrations/{IntegrationViewId}/functions", Verbs="POST")
@DataContract
open class SaveMarketplaceFunction : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * Integration view id, from get_marketplace_integrations.
    */
    @DataMember
    @ApiMember(Description="Integration view id, from get_marketplace_integrations.", IsRequired=true)
    open var integrationViewId:String? = null

    /**
    * The function to create: functionKey, displayName, description, and one mapping per vendor function parameter.
    */
    @DataMember
    @ApiMember(Description="The function to create: functionKey, displayName, description, and one mapping per vendor function parameter.", IsRequired=true)
    open var function:MarketplaceFunctionDto? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveMarketplaceFunction.responseType
}

@Route(Path="/{version}/code/marketplace/categories", Verbs="GET")
@DataContract
open class GetMarketplaceCategories : CodeMashRequestBase(), IReturn<GetMarketplaceCategoriesResponse>
{
    companion object { private val responseType = GetMarketplaceCategoriesResponse::class.java }
    override fun getResponseType(): Any? = GetMarketplaceCategories.responseType
}

@Route(Path="/{version}/code/marketplace/discover", Verbs="GET")
@DataContract
open class DiscoverMarketplace : CodeMashRequestBase(), IReturn<DiscoverMarketplaceResponse>
{
    /**
    * A category key from get_marketplace_categories (email, chat, crm, database, …). Send this or vendor, not both.
    */
    @DataMember
    @ApiMember(Description="A category key from get_marketplace_categories (email, chat, crm, database, …). Send this or vendor, not both.")
    open var category:String? = null

    /**
    * A vendor key: a listing slug or a Composio toolkit slug (gmail, hubspot), exact or prefix. Send this or category, not both.
    */
    @DataMember
    @ApiMember(Description="A vendor key: a listing slug or a Composio toolkit slug (gmail, hubspot), exact or prefix. Send this or category, not both.")
    open var vendor:String? = null

    /**
    * Items per group, 1 to 50 (default 20).
    */
    @DataMember
    @ApiMember(Description="Items per group, 1 to 50 (default 20).")
    open var pageSize:Int? = null

    /**
    * The startingAfter of the previous answer, to read the next page of every group.
    */
    @DataMember
    @ApiMember(Description="The startingAfter of the previous answer, to read the next page of every group.")
    open var startingAfter:String? = null
    companion object { private val responseType = DiscoverMarketplaceResponse::class.java }
    override fun getResponseType(): Any? = DiscoverMarketplace.responseType
}

@Route(Path="/{version}/code/integrations/confirm-human-delivery", Verbs="POST")
@DataContract
open class ConfirmCodeIntegrationHumanDeliveryRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Integration id, from get_code_integrations.
    */
    @DataMember
    @ApiMember(Description="Integration id, from get_code_integrations.", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ConfirmCodeIntegrationHumanDeliveryRequest.responseType
}

@Route(Path="/{version}/code/integrations/{Id}", Verbs="DELETE")
open class DeleteCodeIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Integration id, from get_code_integrations.
    */
    @ApiMember(Description="Integration id, from get_code_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteCodeIntegrationRequest.responseType
}

@Route(Path="/{version}/code/integrations/{Id}/disable", Verbs="PUT")
open class DisableCodeIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Integration id, from get_code_integrations.
    */
    @ApiMember(Description="Integration id, from get_code_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableCodeIntegrationRequest.responseType
}

@Route(Path="/{version}/code/integrations/{Id}/enable", Verbs="PUT")
open class EnableCodeIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Integration id, from get_code_integrations.
    */
    @ApiMember(Description="Integration id, from get_code_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableCodeIntegrationRequest.responseType
}

@Route(Path="/{version}/code/integrations/{id}", Verbs="GET")
open class GetCodeIntegration : CodeMashRequestBase(), IReturn<GetCodeIntegrationResponse>
{
    /**
    * Integration id, from get_code_integrations.
    */
    @ApiMember(Description="Integration id, from get_code_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetCodeIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetCodeIntegration.responseType
}

@Route(Path="/{version}/code/integrations", Verbs="GET")
open class GetCodeIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetCodeIntegrationsResponse>
{
    companion object { private val responseType = GetCodeIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetCodeIntegrations.responseType
}

@Route(Path="/{version}/code/integrations", Verbs="POST")
@DataContract
open class SaveCodeIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:CodeIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveCodeIntegration.responseType
}

@Route(Path="/{version}/code/integrations/test", Verbs="POST")
open class TestCodeIntegration : CodeMashRequestBase(), IReturn<TestCodeIntegrationResponse>
{
    /**
    * Integration id, from get_code_integrations.
    */
    @ApiMember(Description="Integration id, from get_code_integrations.", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = TestCodeIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestCodeIntegration.responseType
}

@Route(Path="/{version}/code/functions", Verbs="GET")
open class GetCodeFunctions : CodeMashListPaginationRequestBase(), IReturn<GetCodeFunctionsResponse>
{
    /**
    * Code integration id (int_…), from get_code_integrations.
    */
    @ApiMember(Description="Code integration id (int_…), from get_code_integrations.", IsRequired=true)
    open var integrationId:String? = null

    /**
    * Only functions whose id starts with this.
    */
    @ApiMember(Description="Only functions whose id starts with this.")
    open var prefix:String? = null

    /**
    * Only functions carrying this tag: "key" or "key=value".
    */
    @ApiMember(Description="Only functions carrying this tag: \"key\" or \"key=value\".")
    open var tag:String? = null
    companion object { private val responseType = GetCodeFunctionsResponse::class.java }
    override fun getResponseType(): Any? = GetCodeFunctions.responseType
}

@Route(Path="/{version}/code/functions/event-sample", Verbs="GET")
open class GetCodeFunctionEventSample : CodeMashRequestBase(), IReturn<GetCodeFunctionEventSampleResponse>
{
    /**
    * Database | Membership | Files | Payments | Ai | Scheduler | Manual.
    */
    @ApiMember(Description="Database | Membership | Files | Payments | Ai | Scheduler | Manual.", IsRequired=true)
    open var source:CodeFunctionSource? = null

    /**
    * The event name, e.g. database.record.inserted; omitted = the source's usual one.
    */
    @ApiMember(Description="The event name, e.g. database.record.inserted; omitted = the source's usual one.")
    open var event:String? = null

    /**
    * The schema id to put into data.database.schemaId (Database source).
    */
    @ApiMember(Description="The schema id to put into data.database.schemaId (Database source).")
    open var schemaId:String? = null
    companion object { private val responseType = GetCodeFunctionEventSampleResponse::class.java }
    override fun getResponseType(): Any? = GetCodeFunctionEventSample.responseType
}

@Route(Path="/{version}/code/functions/qualifiers", Verbs="GET")
open class GetCodeFunctionQualifiers : CodeMashRequestBase(), IReturn<GetCodeFunctionQualifiersResponse>
{
    /**
    * Code integration id (int_…), from get_code_integrations.
    */
    @ApiMember(Description="Code integration id (int_…), from get_code_integrations.", IsRequired=true)
    open var integrationId:String? = null

    /**
    * Provider-native function id, from get_code_functions.
    */
    @ApiMember(Description="Provider-native function id, from get_code_functions.", IsRequired=true)
    open var functionId:String? = null
    companion object { private val responseType = GetCodeFunctionQualifiersResponse::class.java }
    override fun getResponseType(): Any? = GetCodeFunctionQualifiers.responseType
}

@Route(Path="/{version}/code/functions/runs", Verbs="GET")
open class GetCodeFunctionRuns : CodeMashRequestBase(), IReturn<GetCodeFunctionRunsResponse>
{
    /**
    * The trigger whose function runs to list (trg_…). One of triggerId / taskId.
    */
    @ApiMember(Description="The trigger whose function runs to list (trg_…). One of triggerId / taskId.")
    open var triggerId:String? = null

    /**
    * The scheduler task whose function runs to list (tsk_…). One of triggerId / taskId.
    */
    @ApiMember(Description="The scheduler task whose function runs to list (tsk_…). One of triggerId / taskId.")
    open var taskId:String? = null

    /**
    * The Code integration of the function (int_…). With functionId: every call of that function.
    */
    @ApiMember(Description="The Code integration of the function (int_…). With functionId: every call of that function.")
    open var integrationId:String? = null

    /**
    * The provider's function id (name or ARN), as GET /code/functions lists it. Needs integrationId.
    */
    @ApiMember(Description="The provider's function id (name or ARN), as GET /code/functions lists it. Needs integrationId.")
    open var functionId:String? = null

    /**
    * How many runs, newest first: 1-50. Default 20.
    */
    @ApiMember(DataType="integer", Description="How many runs, newest first: 1-50. Default 20.")
    open var limit:Int? = null
    companion object { private val responseType = GetCodeFunctionRunsResponse::class.java }
    override fun getResponseType(): Any? = GetCodeFunctionRuns.responseType
}

@Route(Path="/{version}/code/functions/invoke", Verbs="POST")
@DataContract
open class InvokeCodeFunction : CodeMashRequestBase(), IReturn<InvokeCodeFunctionResponse>
{
    /**
    * Which function: { integrationId, functionId, qualifier? }.
    */
    @DataMember
    @ApiMember(Description="Which function: { integrationId, functionId, qualifier? }.", IsRequired=true)
    open var functionRef:FunctionRefDto? = null

    @DataMember
    open var payload:HashMap<String,Object>? = null

    /**
    * Sync (wait for the result, default) or Async (fire and forget).
    */
    @DataMember
    @ApiMember(Description="Sync (wait for the result, default) or Async (fire and forget).")
    open var invocationType:CodeInvocationType? = null

    /**
    * The service user the function acts as (usr_…); omitted = you. An AI service user (aisu_…) cannot be run as: an AI caller passes a service user of the project.
    */
    @DataMember
    @ApiMember(Description="The service user the function acts as (usr_…); omitted = you. An AI service user (aisu_…) cannot be run as: an AI caller passes a service user of the project.")
    open var runAsUserId:String? = null

    /**
    * A JSON object → envelope config. No bindings: a manual call has nothing to bind them with.
    */
    @DataMember
    @ApiMember(Description="A JSON object → envelope config. No bindings: a manual call has nothing to bind them with.")
    open var config:String? = null
    companion object { private val responseType = InvokeCodeFunctionResponse::class.java }
    override fun getResponseType(): Any? = InvokeCodeFunction.responseType
}

@Route(Path="/{version}/code/marketplace/functions/{FunctionViewId}/invoke", Verbs="POST")
@DataContract
open class InvokeMarketplaceFunction : CodeMashRequestBase(), IReturn<InvokeMarketplaceFunctionResponse>
{
    /**
    * Function view id (func_…), from get_marketplace_functions.
    */
    @DataMember
    @ApiMember(Description="Function view id (func_…), from get_marketplace_functions.", IsRequired=true)
    open var functionViewId:String? = null

    @DataMember
    open var payload:HashMap<String,Object> = HashMap<String,Object>()
    companion object { private val responseType = InvokeMarketplaceFunctionResponse::class.java }
    override fun getResponseType(): Any? = InvokeMarketplaceFunction.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/invoke", Verbs="POST")
@DataContract
open class InvokeCodeWorkflow : CodeMashRequestBase(), IReturn<InvokeCodeWorkflowResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null

    /**
    * The @Model.Request object; checked against the definition's inputs when it has one.
    */
    @DataMember
    @ApiMember(Description="The @Model.Request object; checked against the definition's inputs when it has one.")
    open var payload:HashMap<String,Object>? = null

    /**
    * 0–30 seconds to wait for the run; default 10; 0 answers 202 at once.
    */
    @DataMember
    @ApiMember(DataType="integer", Description="0–30 seconds to wait for the run; default 10; 0 answers 202 at once.")
    open var waitSeconds:Int? = null

    /**
    * "draft" to test the draft, a version number to pin one; absent = the latest published.
    */
    @DataMember
    @ApiMember(Description="\"draft\" to test the draft, a version number to pin one; absent = the latest published.")
    open var runVersion:String? = null
    companion object { private val responseType = InvokeCodeWorkflowResponse::class.java }
    override fun getResponseType(): Any? = InvokeCodeWorkflow.responseType
}

@Route(Path="/{version}/code/workflows/runs", Verbs="GET")
@DataContract
open class GetCodeWorkflowWaitingRuns : CodeMashListPaginationRequestBase(), IReturn<WorkflowRunsResponse>
{
    /**
    * running | waiting (default) | succeeded | failed | cancelled
    */
    @DataMember
    @ApiMember(Description="running | waiting (default) | succeeded | failed | cancelled")
    open var status:String? = null

    /**
    * approval | event | delay | child
    */
    @DataMember
    @ApiMember(Description="approval | event | delay | child")
    open var waitingKind:String? = null

    /**
    * "me" or a usr_… id: only approvals assigned to that user. Without code:read only "me" (the default then).
    */
    @DataMember
    @ApiMember(Description="\"me\" or a usr_… id: only approvals assigned to that user. Without code:read only \"me\" (the default then).")
    open var assignee:String? = null

    /**
    * Only runs of this workflow (wf_…).
    */
    @DataMember
    @ApiMember(Description="Only runs of this workflow (wf_…).")
    open var workflowId:String? = null

    /**
    * The wait's rendered key, exact match.
    */
    @DataMember
    @ApiMember(Description="The wait's rendered key, exact match.")
    open var key:String? = null
    companion object { private val responseType = WorkflowRunsResponse::class.java }
    override fun getResponseType(): Any? = GetCodeWorkflowWaitingRuns.responseType
}

@Route(Path="/{version}/code/workflows/runs/{RunId}/resume", Verbs="POST")
@DataContract
open class ResumeCodeWorkflowRun : CodeMashRequestBase(), IReturn<WorkflowRunResponse>
{
    /**
    * wfr_…
    */
    @DataMember
    @ApiMember(Description="wfr_…", IsRequired=true)
    open var runId:String? = null

    /**
    * Required when several steps wait.
    */
    @DataMember
    @ApiMember(Description="Required when several steps wait.")
    open var stepId:String? = null

    /**
    * approved | rejected — required for an approval wait.
    */
    @DataMember
    @ApiMember(Description="approved | rejected — required for an approval wait.")
    open var decision:String? = null

    @DataMember
    open var payload:HashMap<String,Object>? = null

    /**
    * Optional: why — one or two sentences. Kept with the answer and shown on the run (at most 2 000 characters).
    */
    @DataMember
    @ApiMember(Description="Optional: why — one or two sentences. Kept with the answer and shown on the run (at most 2 000 characters).")
    open var reason:String? = null
    companion object { private val responseType = WorkflowRunResponse::class.java }
    override fun getResponseType(): Any? = ResumeCodeWorkflowRun.responseType
}

/**
* What a workflow's one-click link will do — no sign-in, nothing changes. POST the same URL to answer.
*/
@Route(Path="/{version}/code/workflows/resume/{Token}", Verbs="GET")
@Api(Description="What a workflow's one-click link will do — no sign-in, nothing changes. POST the same URL to answer.")
@DataContract
open class OpenCodeWorkflowResumeLink : RequestBase(), IReturn<CodeWorkflowResumeLinkResponse>
{
    /**
    * The signed link token from the wait's notification (@Model.Wait.ApproveUrl / RejectUrl / ResumeUrl).
    */
    @DataMember
    @ApiMember(Description="The signed link token from the wait's notification (@Model.Wait.ApproveUrl / RejectUrl / ResumeUrl).", IsRequired=true)
    open var token:String? = null
    companion object { private val responseType = CodeWorkflowResumeLinkResponse::class.java }
    override fun getResponseType(): Any? = OpenCodeWorkflowResumeLink.responseType
}

/**
* Answers a workflow's waiting step with a one-click link — no sign-in; the run goes on as the workflow's execution identity.
*/
@Route(Path="/{version}/code/workflows/resume/{Token}", Verbs="POST")
@Api(Description="Answers a workflow's waiting step with a one-click link — no sign-in; the run goes on as the workflow's execution identity.")
@DataContract
open class UseCodeWorkflowResumeLink : RequestBase(), IReturn<WorkflowRunResponse>
{
    /**
    * The signed link token.
    */
    @DataMember
    @ApiMember(Description="The signed link token.", IsRequired=true)
    open var token:String? = null
    companion object { private val responseType = WorkflowRunResponse::class.java }
    override fun getResponseType(): Any? = UseCodeWorkflowResumeLink.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/runs", Verbs="GET")
@DataContract
open class GetCodeWorkflowRuns : CodeMashListPaginationRequestBase(), IReturn<WorkflowRunsResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null

    /**
    * running | waiting | succeeded | failed | cancelled
    */
    @DataMember
    @ApiMember(Description="running | waiting | succeeded | failed | cancelled")
    open var status:String? = null

    @DataMember
    open var from:Date? = null

    @DataMember
    open var to:Date? = null

    /**
    * Only runs of this published workflow version (1, 2, …). Empty = every version.
    */
    @DataMember
    @ApiMember(DataType="integer", Description="Only runs of this published workflow version (1, 2, …). Empty = every version.")
    open var workflowVersion:Int? = null
    companion object { private val responseType = WorkflowRunsResponse::class.java }
    override fun getResponseType(): Any? = GetCodeWorkflowRuns.responseType
}

@Route(Path="/{version}/code/workflows/runs/{RunId}", Verbs="GET")
@DataContract
open class GetCodeWorkflowRun : CodeMashRequestBase(), IReturn<WorkflowRunResponse>
{
    /**
    * wfr_…
    */
    @DataMember
    @ApiMember(Description="wfr_…", IsRequired=true)
    open var runId:String? = null
    companion object { private val responseType = WorkflowRunResponse::class.java }
    override fun getResponseType(): Any? = GetCodeWorkflowRun.responseType
}

@Route(Path="/{version}/code/workflows/runs/{RunId}/logs", Verbs="GET")
@DataContract
open class GetCodeWorkflowRunLogs : CodeMashListPaginationRequestBase(), IReturn<WorkflowRunLogsResponse>
{
    /**
    * wfr_…
    */
    @DataMember
    @ApiMember(Description="wfr_…", IsRequired=true)
    open var runId:String? = null

    /**
    * Only this step's lines.
    */
    @DataMember
    @ApiMember(Description="Only this step's lines.")
    open var stepId:String? = null

    /**
    * Information | Warning | Error
    */
    @DataMember
    @ApiMember(Description="Information | Warning | Error")
    open var level:String? = null
    companion object { private val responseType = WorkflowRunLogsResponse::class.java }
    override fun getResponseType(): Any? = GetCodeWorkflowRunLogs.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/resume", Verbs="POST")
@DataContract
open class ResumeCodeWorkflowRunByKey : CodeMashRequestBase(), IReturn<WorkflowRunResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null

    /**
    * The wait's rendered key.
    */
    @DataMember
    @ApiMember(Description="The wait's rendered key.", IsRequired=true)
    open var key:String? = null

    @DataMember
    open var stepId:String? = null

    /**
    * approved | rejected — required for an approval wait.
    */
    @DataMember
    @ApiMember(Description="approved | rejected — required for an approval wait.")
    open var decision:String? = null

    @DataMember
    open var payload:HashMap<String,Object>? = null

    /**
    * Optional: why — one or two sentences. Kept with the answer and shown on the run (at most 2 000 characters).
    */
    @DataMember
    @ApiMember(Description="Optional: why — one or two sentences. Kept with the answer and shown on the run (at most 2 000 characters).")
    open var reason:String? = null
    companion object { private val responseType = WorkflowRunResponse::class.java }
    override fun getResponseType(): Any? = ResumeCodeWorkflowRunByKey.responseType
}

@Route(Path="/{version}/code/workflows/runs/{RunId}/retry", Verbs="POST")
@DataContract
open class RetryCodeWorkflowRunStep : CodeMashRequestBase(), IReturn<WorkflowRunResponse>
{
    /**
    * wfr_…
    */
    @DataMember
    @ApiMember(Description="wfr_…", IsRequired=true)
    open var runId:String? = null

    /**
    * The failed step; default = the step named in the run's error.
    */
    @DataMember
    @ApiMember(Description="The failed step; default = the step named in the run's error.")
    open var stepId:String? = null
    companion object { private val responseType = WorkflowRunResponse::class.java }
    override fun getResponseType(): Any? = RetryCodeWorkflowRunStep.responseType
}

@Route(Path="/{version}/code/workflows/runs/{RunId}/cancel", Verbs="POST")
@DataContract
open class CancelCodeWorkflowRun : CodeMashRequestBase(), IReturn<WorkflowRunResponse>
{
    /**
    * wfr_…
    */
    @DataMember
    @ApiMember(Description="wfr_…", IsRequired=true)
    open var runId:String? = null

    @DataMember
    open var reason:String? = null
    companion object { private val responseType = WorkflowRunResponse::class.java }
    override fun getResponseType(): Any? = CancelCodeWorkflowRun.responseType
}

@Route(Path="/{version}/code/workflows/{Id}/test", Verbs="POST")
@DataContract
open class TestCodeWorkflow : CodeMashRequestBase(), IReturn<InvokeCodeWorkflowResponse>
{
    /**
    * wf_…
    */
    @DataMember
    @ApiMember(Description="wf_…", IsRequired=true)
    open var id:String? = null

    /**
    * database | membership | manual.
    */
    @DataMember
    @ApiMember(Description="database | membership | manual.", IsRequired=true)
    open var source:String? = null

    /**
    * The event name, e.g. database.record.inserted; absent = inserted (database) or updated (membership).
    */
    @DataMember
    @ApiMember(Description="The event name, e.g. database.record.inserted; absent = inserted (database) or updated (membership).")
    open var event:String? = null

    /**
    * database: the collection the record is in.
    */
    @DataMember
    @ApiMember(Description="database: the collection the record is in.")
    open var collection:String? = null

    /**
    * database: the record's id.
    */
    @DataMember
    @ApiMember(Description="database: the record's id.")
    open var recordId:String? = null

    /**
    * membership: the user's id (usr_…).
    */
    @DataMember
    @ApiMember(Description="membership: the user's id (usr_…).")
    open var userId:String? = null

    /**
    * An update only: fields laid over the record or user as its new state (null removes a field).
    */
    @DataMember
    @ApiMember(Description="An update only: fields laid over the record or user as its new state (null removes a field).")
    open var edits:HashMap<String,Object>? = null

    /**
    * The @Model.Request object; for a manual test it is checked against the definition's inputs.
    */
    @DataMember
    @ApiMember(Description="The @Model.Request object; for a manual test it is checked against the definition's inputs.")
    open var payload:HashMap<String,Object>? = null

    /**
    * "draft" or a version number; absent = the draft when there is one, else the latest published.
    */
    @DataMember
    @ApiMember(Description="\"draft\" or a version number; absent = the draft when there is one, else the latest published.")
    open var runVersion:String? = null
    companion object { private val responseType = InvokeCodeWorkflowResponse::class.java }
    override fun getResponseType(): Any? = TestCodeWorkflow.responseType
}

/**
* Disable push service
*/
@Route(Path="/{version}/notifications/push/disable", Verbs="PUT")
@Api(Description="Disable push service")
open class DisablePush : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisablePush.responseType
}

/**
* Lists push disable dependencies
*/
@Route(Path="/{version}/notifications/push/disable-dependencies", Verbs="GET")
@Api(Description="Lists push disable dependencies")
open class GetPushDisableDependencies : CodeMashRequestBase(), IReturn<GetNotificationModuleDisableDependenciesResponse>
{
    companion object { private val responseType = GetNotificationModuleDisableDependenciesResponse::class.java }
    override fun getResponseType(): Any? = GetPushDisableDependencies.responseType
}

/**
* Enable push service
*/
@Route(Path="/{version}/notifications/push/enable", Verbs="PUT")
@Api(Description="Enable push service")
open class EnablePush : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnablePush.responseType
}

/**
* Archives push template
*/
@Route(Path="/{version}/notifications/push/templates/{Id}/archive", Verbs="PUT")
@Api(Description="Archives push template")
open class ArchivePushTemplateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The push template id to archive. Get it from get_push_templates.
    */
    @ApiMember(Description="The push template id to archive. Get it from get_push_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ArchivePushTemplateRequest.responseType
}

/**
* Clones push template
*/
@Route(Path="/{version}/notifications/push/templates/{Id}/clone", Verbs="POST")
@Api(Description="Clones push template")
open class ClonePushTemplateRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The push template id to clone. Get it from get_push_templates.
    */
    @ApiMember(Description="The push template id to clone. Get it from get_push_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = ClonePushTemplateRequest.responseType
}

/**
* Create push template
*/
@Route(Path="/{version}/notifications/push/templates", Verbs="POST")
@Api(Description="Create push template")
open class CreatePushTemplateRequest : SavePushTemplate(), IReturn<IdResponse>
{
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreatePushTemplateRequest.responseType
}

/**
* Delete push template
*/
@Route(Path="/{version}/notifications/push/templates/{Id}", Verbs="DELETE")
@Api(Description="Delete push template")
open class DeletePushTemplateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The push template id to delete. Get it from get_push_templates.
    */
    @ApiMember(Description="The push template id to delete. Get it from get_push_templates.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeletePushTemplateRequest.responseType
}

/**
* Gets a push template
*/
@Route(Path="/{version}/notifications/push/templates/{id}", Verbs="GET")
@Api(Description="Gets a push template")
open class GetPushTemplate : CodeMashRequestBase(), IReturn<GetPushTemplateResponse>
{
    /**
    * The push template id to fetch. Get it from get_push_templates.
    */
    @ApiMember(Description="The push template id to fetch. Get it from get_push_templates.")
    open var id:String? = null
    companion object { private val responseType = GetPushTemplateResponse::class.java }
    override fun getResponseType(): Any? = GetPushTemplate.responseType
}

/**
* Gets push templates
*/
@Route(Path="/{version}/notifications/push/templates", Verbs="GET")
@Api(Description="Gets push templates")
open class GetPushTemplates : CodeMashListPaginationRequestBase(), IReturn<GetPushTemplatesResponse>
{
    /**
    * Set true to include archived templates.
    */
    @ApiMember(Description="Set true to include archived templates.")
    open var showArchived:Boolean? = null

    /**
    * Optional: return only the template with this id.
    */
    @ApiMember(Description="Optional: return only the template with this id.")
    open var templateId:String? = null
    companion object { private val responseType = GetPushTemplatesResponse::class.java }
    override fun getResponseType(): Any? = GetPushTemplates.responseType
}

/**
* Gets push template content tokens
*/
@Route(Path="/{version}/notifications/push/templates/{id}/tokens", Verbs="GET")
@Api(Description="Gets push template content tokens")
open class GetPushMessageContentTokens : CodeMashRequestBase(), IReturn<GetPushMessageContentTokensResponse>
{
    /**
    * The push template id to scan for tokens. Get it from get_push_templates.
    */
    @ApiMember(Description="The push template id to scan for tokens. Get it from get_push_templates.")
    open var id:String? = null
    companion object { private val responseType = GetPushMessageContentTokensResponse::class.java }
    override fun getResponseType(): Any? = GetPushMessageContentTokens.responseType
}

/**
* Renders a push template field
*/
@Route(Path="/{version}/notifications/push/templates/render", Verbs="POST")
@Api(Description="Renders a push template field")
open class RenderPush : CodeMashRequestBase(), IReturn<RenderPushResponse>
{
    /**
    * The Razor template source for the field being rendered (Title, Body, or Subtitle).
    */
    @ApiMember(Description="The Razor template source for the field being rendered (Title, Body, or Subtitle).", IsRequired=true)
    open var code:String? = null

    /**
    * Optional token values already bound for this render pass.
    */
    @ApiMember(Description="Optional token values already bound for this render pass.")
    open var tokens:ArrayList<TokenMappingDto>? = null

    /**
    * Set true when rendering for a preview (relaxes strict validation).
    */
    @ApiMember(Description="Set true when rendering for a preview (relaxes strict validation).")
    open var isForPreview:Boolean? = null

    /**
    * A trigger event to simulate (the dashboard's Test Tokens panel): the trigger type, its action and real test data — a collection and a record, a file, a received payment webhook or a user. Set = the event's tokens (Record.*, File.*, Payment.*, Order.*, User.*) and every New / Old binding in Tokens are filled the way the real trigger fills them when it sends. Nothing is saved.
    */
    @ApiMember(Description="A trigger event to simulate (the dashboard's Test Tokens panel): the trigger type, its action and real test data — a collection and a record, a file, a received payment webhook or a user. Set = the event's tokens (Record.*, File.*, Payment.*, Order.*, User.*) and every New / Old binding in Tokens are filled the way the real trigger fills them when it sends. Nothing is saved.")
    open var triggerEvent:TriggerPreviewEventDto? = null
    companion object { private val responseType = RenderPushResponse::class.java }
    override fun getResponseType(): Any? = RenderPush.responseType
}

/**
* Un-archives push template
*/
@Route(Path="/{version}/notifications/push/templates/{Id}/unarchive", Verbs="PUT")
@Api(Description="Un-archives push template")
open class UnArchivePushTemplateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The push template id to unarchive.
    */
    @ApiMember(Description="The push template id to unarchive.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UnArchivePushTemplateRequest.responseType
}

/**
* Edit push template
*/
@Route(Path="/{version}/notifications/push/templates", Verbs="PUT")
@Api(Description="Edit push template")
open class UpdatePushTemplateRequest : SavePushTemplate(), IReturn<IdResponse>
{
    /**
    * The push template id to update. Get it from get_push_templates.
    */
    @ApiMember(Description="The push template id to update. Get it from get_push_templates.", IsRequired=true)
    open var viewId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = UpdatePushTemplateRequest.responseType
}

/**
* Gets push settings
*/
@Route(Path="/{version}/notifications/push/settings", Verbs="GET")
@Api(Description="Gets push settings")
open class GetPushSettings : CodeMashRequestBase(), IReturn<GetPushSettingsResponse>
{
    /**
    * The push settings id to fetch.
    */
    @ApiMember(Description="The push settings id to fetch.")
    open var id:String? = null
    companion object { private val responseType = GetPushSettingsResponse::class.java }
    override fun getResponseType(): Any? = GetPushSettings.responseType
}

/**
* Confirm human delivery of a test push
*/
@Route(Path="/{version}/notifications/push/integrations/confirm-human-delivery", Verbs="POST")
@Api(Description="Confirm human delivery of a test push")
@DataContract
open class ConfirmPushIntegrationHumanDeliveryRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The push integration id being verified. Get it from get_push_integrations.
    */
    @DataMember
    @ApiMember(Description="The push integration id being verified. Get it from get_push_integrations.", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ConfirmPushIntegrationHumanDeliveryRequest.responseType
}

/**
* Delete push integration
*/
@Route(Path="/{version}/notifications/push/integrations/{Id}", Verbs="DELETE")
@Api(Description="Delete push integration")
open class DeletePushIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The push integration id to delete. Get it from get_push_integrations.
    */
    @ApiMember(Description="The push integration id to delete. Get it from get_push_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeletePushIntegrationRequest.responseType
}

/**
* Disable push integration
*/
@Route(Path="/{version}/notifications/push/integrations/{Id}/disable", Verbs="PUT")
@Api(Description="Disable push integration")
open class DisablePushIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The push integration id to disable. Get it from get_push_integrations.
    */
    @ApiMember(Description="The push integration id to disable. Get it from get_push_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisablePushIntegrationRequest.responseType
}

/**
* Enable push integration
*/
@Route(Path="/{version}/notifications/push/integrations/{Id}/enable", Verbs="PUT")
@Api(Description="Enable push integration")
open class EnablePushIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The push integration id to enable. Get it from get_push_integrations.
    */
    @ApiMember(Description="The push integration id to enable. Get it from get_push_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnablePushIntegrationRequest.responseType
}

/**
* Gets a push integration
*/
@Route(Path="/{version}/notifications/push/integrations/{id}", Verbs="GET")
@Api(Description="Gets a push integration")
open class GetPushIntegration : CodeMashRequestBase(), IReturn<GetPushIntegrationResponse>
{
    /**
    * The push integration id to fetch. Get it from get_push_integrations.
    */
    @ApiMember(Description="The push integration id to fetch. Get it from get_push_integrations.")
    open var id:String? = null
    companion object { private val responseType = GetPushIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetPushIntegration.responseType
}

/**
* Gets push integrations
*/
@Route(Path="/{version}/notifications/push/integrations", Verbs="GET")
@Api(Description="Gets push integrations")
open class GetPushIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetPushIntegrationsResponse>
{
    companion object { private val responseType = GetPushIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetPushIntegrations.responseType
}

@Route(Path="/{version}/notifications/push/integrations", Verbs="POST")
@DataContract
open class SavePushIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:PushIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SavePushIntegration.responseType
}

/**
* Sets push integration as default
*/
@Route(Path="/{version}/notifications/push/integrations/{Id}/default", Verbs="PUT")
@Api(Description="Sets push integration as default")
open class SetPushIntegrationAsDefaultRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The push integration id to set as default. Get it from get_push_integrations.
    */
    @ApiMember(Description="The push integration id to set as default. Get it from get_push_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SetPushIntegrationAsDefaultRequest.responseType
}

/**
* Test push integration
*/
@Route(Path="/{version}/notifications/push/integrations/test", Verbs="POST")
@Api(Description="Test push integration")
open class TestPushIntegration : CodeMashRequestBase(), IReturn<TestEmailIntegrationResponse>
{
    /**
    * The push integration id to test. Get it from get_push_integrations.
    */
    @DataMember
    @ApiMember(Description="The push integration id to test. Get it from get_push_integrations.", IsRequired=true)
    open var integrationId:String? = null

    /**
    * The device token the test is sent to — a device registered for the person receiving the test (get it from get_push_devices). Required for every real provider, except that Firebase without one checks the connection and sends nothing (the Sandbox integration also tests without one). For a web device it is the browser subscription JSON. Requires DeliveryFamily.
    */
    @DataMember
    @ApiMember(Description="The device token the test is sent to — a device registered for the person receiving the test (get it from get_push_devices). Required for every real provider, except that Firebase without one checks the connection and sends nothing (the Sandbox integration also tests without one). For a web device it is the browser subscription JSON. Requires DeliveryFamily.")
    open var testToken:String? = null

    /**
    * The delivery family of TestToken: ios, android, chrome (any browser web push) or safari. Requires TestToken.
    */
    @DataMember
    @ApiMember(Description="The delivery family of TestToken: ios, android, chrome (any browser web push) or safari. Requires TestToken.")
    open var deliveryFamily:String? = null
    companion object { private val responseType = TestEmailIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestPushIntegration.responseType
}

/**
* Registers a device for push notifications
*/
@Route(Path="/{version}/notifications/push/devices", Verbs="POST")
@Api(Description="Registers a device for push notifications")
@DataContract
open class RegisterDevice : RequestBase(), IReturn<IdResponse>, IHasProjectId
{
    /**
    * The device details: OS, token, model, and delivery family.
    */
    @DataMember
    @ApiMember(Description="The device details: OS, token, model, and delivery family.", IsRequired=true)
    open var pushDeviceDto:PushDeviceDto? = null

    /**
    * The id of the user this device belongs to.
    */
    @DataMember
    @ApiMember(Description="The id of the user this device belongs to.", IsRequired=true)
    open var userId:String? = null

    @DataMember
    override var projectId:String? = null

    /**
    * Optional account id to associate with the device.
    */
    @DataMember
    @ApiMember(Description="Optional account id to associate with the device.")
    open var accountId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = RegisterDevice.responseType
}

/**
* Deletes a registered push device
*/
@Route(Path="/{version}/notifications/push/devices/{Id}", Verbs="DELETE")
@Api(Description="Deletes a registered push device")
open class DeletePushDevice : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The device id (pnd_…) to delete. Get it from get_push_devices.
    */
    @ApiMember(Description="The device id (pnd_…) to delete. Get it from get_push_devices.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeletePushDevice.responseType
}

/**
* Gets a registered push device
*/
@Route(Path="/{version}/notifications/push/devices/{id}", Verbs="GET")
@Api(Description="Gets a registered push device")
open class GetPushDevice : CodeMashRequestBase(), IReturn<GetPushDeviceResponse>
{
    /**
    * The device id to fetch. Get it from get_push_devices.
    */
    @ApiMember(Description="The device id to fetch. Get it from get_push_devices.")
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetPushDeviceResponse::class.java }
    override fun getResponseType(): Any? = GetPushDevice.responseType
}

/**
* Gets registered push devices
*/
@Route(Path="/{version}/notifications/push/devices", Verbs="GET")
@Api(Description="Gets registered push devices")
open class GetPushDevices : CodeMashListPaginationRequestBase(), IReturn<GetPushDevicesResponse>
{
    /**
    * Optional: only the devices of this user.
    */
    @ApiMember(Description="Optional: only the devices of this user.")
    open var userId:String? = null

    /**
    * Optional: only the device registered with this provider token.
    */
    @ApiMember(Description="Optional: only the device registered with this provider token.")
    open var deviceKey:String? = null

    /**
    * Optional: only devices of this platform — ios, android, chrome or safari.
    */
    @ApiMember(Description="Optional: only devices of this platform — ios, android, chrome or safari.")
    open var platform:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional push integration id: only the devices this integration can send to — its platform (Apple APNs → iOS, Firebase → Android …) and its kind of token. The Fake integration takes every device.
    */
    @ApiMember(Description="Optional push integration id: only the devices this integration can send to — its platform (Apple APNs → iOS, Firebase → Android …) and its kind of token. The Fake integration takes every device.")
    open var integrationId:String? = null
    companion object { private val responseType = GetPushDevicesResponse::class.java }
    override fun getResponseType(): Any? = GetPushDevices.responseType
}

@Route(Path="/{version}/notifications/inbox", Verbs="GET")
open class GetNotificationInboxRequest : CodeMashListPaginationRequestBase(), IReturn<GetNotificationInboxResponse>
{
    open var unreadOnly:Boolean? = null
    open var channel:String? = null
    companion object { private val responseType = GetNotificationInboxResponse::class.java }
    override fun getResponseType(): Any? = GetNotificationInboxRequest.responseType
}

@Route(Path="/{version}/notifications/inbox/unread-count", Verbs="GET")
open class GetUnreadCountRequest : CodeMashRequestBase(), IReturn<GetUnreadCountResponse>
{
    companion object { private val responseType = GetUnreadCountResponse::class.java }
    override fun getResponseType(): Any? = GetUnreadCountRequest.responseType
}

@Route(Path="/{version}/notifications/inbox/{notificationId}/read", Verbs="POST")
open class MarkNotificationReadRequest : CodeMashRequestBase(), IReturn<MarkNotificationReadResponse>
{
    open var notificationId:String? = null
    companion object { private val responseType = MarkNotificationReadResponse::class.java }
    override fun getResponseType(): Any? = MarkNotificationReadRequest.responseType
}

@Route(Path="/{version}/notifications/inbox/read-all", Verbs="POST")
open class MarkAllNotificationsReadRequest : CodeMashRequestBase(), IReturn<MarkAllNotificationsReadResponse>
{
    companion object { private val responseType = MarkAllNotificationsReadResponse::class.java }
    override fun getResponseType(): Any? = MarkAllNotificationsReadRequest.responseType
}

/**
* Disable payments service
*/
@Route(Path="/{version}/payments/disable", Verbs="PUT")
@Api(Description="Disable payments service")
open class DisablePayments : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisablePayments.responseType
}

/**
* Enable payments service
*/
@Route(Path="/{version}/payments/enable", Verbs="PUT")
@Api(Description="Enable payments service")
open class EnablePayments : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnablePayments.responseType
}

/**
* Gets the received payment webhooks log
*/
@Route(Path="/{version}/payments/webhooks/log", Verbs="GET")
@Api(Description="Gets the received payment webhooks log")
open class GetPaymentsWebhookLog : CodeMashRequestBase(), IReturn<GetPaymentsWebhookLogResponse>
{
    /**
    * Only rows for this payments integration (view id). Omit for the whole project.
    */
    @ApiMember(DataType="string", Description="Only rows for this payments integration (view id). Omit for the whole project.")
    open var integrationId:String? = null

    /**
    * Max rows to return, newest first. Default 50, ceiling 200.
    */
    @ApiMember(DataType="int", Description="Max rows to return, newest first. Default 50, ceiling 200.")
    open var limit:Int? = null
    companion object { private val responseType = GetPaymentsWebhookLogResponse::class.java }
    override fun getResponseType(): Any? = GetPaymentsWebhookLog.responseType
}

/**
* Lists the received payment webhooks of the request's environment, newest first
*/
@Route(Path="/{version}/payments/webhooks/runs", Verbs="GET")
@Api(Description="Lists the received payment webhooks of the request's environment, newest first")
open class GetPaymentsWebhookRuns : CodeMashListPaginationRequestBase(), IReturn<GetPaymentsWebhookRunsResponse>
{
    /**
    * Only events posted to this payments integration (int_…).
    */
    @ApiMember(Description="Only events posted to this payments integration (int_…).")
    open var integrationId:String? = null

    /**
    * Only this provider event name (e.g. payment_intent.succeeded, payment.success).
    */
    @ApiMember(Description="Only this provider event name (e.g. payment_intent.succeeded, payment.success).")
    open var eventName:String? = null

    /**
    * Only events that reached this trigger (trg_…).
    */
    @ApiMember(Description="Only events that reached this trigger (trg_…).")
    open var triggerId:String? = null

    /**
    * applied (processed) · ignored (200, e.g. duplicate) · refused (4xx) · failed (5xx) · all (default).
    */
    @ApiMember(Description="applied (processed) · ignored (200, e.g. duplicate) · refused (4xx) · failed (5xx) · all (default).")
    open var outcome:String? = null

    /**
    * Received at or after this UTC time.
    */
    @ApiMember(DataType="string", Description="Received at or after this UTC time.", Format="date-time")
    open var fromUtc:Date? = null

    /**
    * Received at or before this UTC time.
    */
    @ApiMember(DataType="string", Description="Received at or before this UTC time.", Format="date-time")
    open var toUtc:Date? = null
    companion object { private val responseType = GetPaymentsWebhookRunsResponse::class.java }
    override fun getResponseType(): Any? = GetPaymentsWebhookRuns.responseType
}

/**
* Reads one received payment webhook with its masked raw call
*/
@Route(Path="/{version}/payments/webhooks/runs/{Id}", Verbs="GET")
@Api(Description="Reads one received payment webhook with its masked raw call")
open class GetPaymentsWebhookRun : CodeMashRequestBase(), IReturn<GetPaymentsWebhookRunResponse>
{
    /**
    * The run id (pwr_…).
    */
    @ApiMember(Description="The run id (pwr_…).", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetPaymentsWebhookRunResponse::class.java }
    override fun getResponseType(): Any? = GetPaymentsWebhookRun.responseType
}

/**
* Delete payments trigger
*/
@Route(Path="/{version}/payments/triggers/{triggerId}", Verbs="DELETE")
@Api(Description="Delete payments trigger")
@DataContract
open class DeletePaymentsTrigger : DeleteTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeletePaymentsTrigger.responseType
}

/**
* Disable payments trigger
*/
@Route(Path="/{version}/payments/triggers/{triggerId}/disable", Verbs="PATCH")
@Api(Description="Disable payments trigger")
@DataContract
open class DisablePaymentsTrigger : DisableTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisablePaymentsTrigger.responseType
}

/**
* Enable payments trigger
*/
@Route(Path="/{version}/payments/triggers/{triggerId}/enable", Verbs="PATCH")
@Api(Description="Enable payments trigger")
@DataContract
open class EnablePaymentsTrigger : EnableTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnablePaymentsTrigger.responseType
}

/**
* Gets payments trigger by specified Id
*/
@Route(Path="/{version}/payments/triggers/{id}", Verbs="GET")
@Api(Description="Gets payments trigger by specified Id")
open class GetPaymentsTrigger : GetTrigger(), IReturn<GetPaymentsTriggerResponse>
{
    companion object { private val responseType = GetPaymentsTriggerResponse::class.java }
    override fun getResponseType(): Any? = GetPaymentsTrigger.responseType
}

/**
* Gets payments triggers
*/
@Route(Path="/{version}/payments/triggers", Verbs="GET")
@Api(Description="Gets payments triggers")
open class GetPaymentsTriggers : GetTriggers(), IReturn<GetPaymentsTriggersResponse>
{
    companion object { private val responseType = GetPaymentsTriggersResponse::class.java }
    override fun getResponseType(): Any? = GetPaymentsTriggers.responseType
}

@Route(Path="/{version}/payments/triggers", Verbs="POST")
@DataContract
open class SavePaymentsTrigger : SaveTrigger(), IReturn<IdResponse>
{
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SavePaymentsTrigger.responseType
}

/**
* Confirm that you received or verified the test payment integration outcome.
*/
@Route(Path="/{version}/payments/integrations/confirm-human-delivery", Verbs="POST")
@Api(Description="Confirm that you received or verified the test payment integration outcome.")
@DataContract
open class ConfirmPaymentsIntegrationHumanDeliveryRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The id of the payments integration whose test outcome is being confirmed.
    */
    @DataMember
    @ApiMember(Description="The id of the payments integration whose test outcome is being confirmed.", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ConfirmPaymentsIntegrationHumanDeliveryRequest.responseType
}

/**
* Delete integration for particular project
*/
@Route(Path="/{version}/payments/integrations/{Id}", Verbs="DELETE")
@Api(Description="Delete integration for particular project")
open class DeletePaymentsIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Payments integration id to delete, from get_payments_integrations.
    */
    @ApiMember(Description="Payments integration id to delete, from get_payments_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeletePaymentsIntegrationRequest.responseType
}

/**
* Disable integration for particular project
*/
@Route(Path="/{version}/payments/integrations/{Id}/disable", Verbs="PUT")
@Api(Description="Disable integration for particular project")
open class DisablePaymentsIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Payments integration id to disable, from get_payments_integrations.
    */
    @ApiMember(Description="Payments integration id to disable, from get_payments_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisablePaymentsIntegrationRequest.responseType
}

/**
* Enable integration for particular project
*/
@Route(Path="/{version}/payments/integrations/{Id}/enable", Verbs="PUT")
@Api(Description="Enable integration for particular project")
open class EnablePaymentsIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Payments integration id to enable, from get_payments_integrations.
    */
    @ApiMember(Description="Payments integration id to enable, from get_payments_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnablePaymentsIntegrationRequest.responseType
}

/**
* Gets integration by specified Id
*/
@Route(Path="/{version}/payments/integrations/{id}", Verbs="GET")
@Api(Description="Gets integration by specified Id")
open class GetPaymentsIntegration : CodeMashRequestBase(), IReturn<GetPaymentsIntegrationResponse>
{
    /**
    * Payments integration id to fetch, from get_payments_integrations.
    */
    @ApiMember(Description="Payments integration id to fetch, from get_payments_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetPaymentsIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetPaymentsIntegration.responseType
}

/**
* Gets integrations
*/
@Route(Path="/{version}/payments/integrations", Verbs="GET")
@Api(Description="Gets integrations")
open class GetPaymentsIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetPaymentsIntegrationsResponse>
{
    companion object { private val responseType = GetPaymentsIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetPaymentsIntegrations.responseType
}

/**
* Saves payments integration
*/
@Route(Path="/{version}/payments/integrations", Verbs="POST")
@Api(Description="Saves payments integration")
@DataContract
open class SavePaymentsIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:PaymentIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SavePaymentsIntegration.responseType
}

/**
* Test payments integration
*/
@Route(Path="/{version}/payments/integrations/test", Verbs="POST")
@Api(Description="Test payments integration")
open class TestPaymentsIntegration : CodeMashRequestBase(), IReturn<TestPaymentsIntegrationResponse>
{
    /**
    * The id of the payments integration to test.
    */
    @ApiMember(Description="The id of the payments integration to test.", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = TestPaymentsIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestPaymentsIntegration.responseType
}

/**
* Opens a small test payment at the provider of a payments integration and returns the link to pay it.
*/
@Route(Path="/{version}/payments/integrations/test-payment", Verbs="POST")
@Api(Description="Opens a small test payment at the provider of a payments integration and returns the link to pay it.")
@DataContract
open class StartPaymentsIntegrationTestPaymentRequest : CodeMashRequestBase(), IReturn<StartPaymentsIntegrationTestPaymentResponse>
{
    /**
    * The id of the payments integration to test with a real payment.
    */
    @DataMember
    @ApiMember(Description="The id of the payments integration to test with a real payment.", IsRequired=true)
    open var integrationId:String? = null

    /**
    * Where the provider sends the payer back after paying: an absolute https URL (http only for localhost).
    */
    @DataMember
    @ApiMember(Description="Where the provider sends the payer back after paying: an absolute https URL (http only for localhost).", IsRequired=true)
    open var returnUrl:String? = null
    companion object { private val responseType = StartPaymentsIntegrationTestPaymentResponse::class.java }
    override fun getResponseType(): Any? = StartPaymentsIntegrationTestPaymentRequest.responseType
}

@Route(Path="/{version}/integrations/connect/providers", Verbs="GET")
open class GetQuickConnectProviders : RequestBase(), IReturn<GetQuickConnectProvidersResponse>
{
    open var module:String? = null
    companion object { private val responseType = GetQuickConnectProvidersResponse::class.java }
    override fun getResponseType(): Any? = GetQuickConnectProviders.responseType
}

@Route(Path="/{version}/payments/integrations/connect/start", Verbs="POST")
open class StartPaymentsIntegrationConnect : CodeMashRequestBase(), IReturn<StartIntegrationConnectResponse>
{
    /**
    * Provider key from get_quick_connect_providers, e.g. woocommerce.
    */
    @ApiMember(Description="Provider key from get_quick_connect_providers, e.g. woocommerce.", IsRequired=true)
    open var provider:String? = null

    /**
    * The name the new integration gets.
    */
    @ApiMember(Description="The name the new integration gets.", IsRequired=true)
    open var integrationName:String? = null

    /**
    * The provider's mode (test or live) when the provider has modes.
    */
    @ApiMember(Description="The provider's mode (test or live) when the provider has modes.")
    open var mode:String? = null

    /**
    * The inputs the provider needs before its page opens, e.g. { "storeUrl": "https://shop.example.com" }.
    */
    @ApiMember(Description="The inputs the provider needs before its page opens, e.g. { \"storeUrl\": \"https://shop.example.com\" }.")
    open var input:HashMap<String,String>? = null

    /**
    * Reconnect: the integration view id the new connection replaces.
    */
    @ApiMember(Description="Reconnect: the integration view id the new connection replaces.")
    open var integrationId:String? = null
    companion object { private val responseType = StartIntegrationConnectResponse::class.java }
    override fun getResponseType(): Any? = StartPaymentsIntegrationConnect.responseType
}

@Route(Path="/{version}/integrations/connect/{ConnectId}/targets", Verbs="GET")
open class GetIntegrationConnectTargets : CodeMashRequestBase(), IReturn<GetIntegrationConnectTargetsResponse>
{
    open var connectId:String? = null
    companion object { private val responseType = GetIntegrationConnectTargetsResponse::class.java }
    override fun getResponseType(): Any? = GetIntegrationConnectTargets.responseType
}

@Route(Path="/{version}/payments/integrations/connect/{ConnectId}/complete", Verbs="POST")
open class CompletePaymentsIntegrationConnect : CodeMashRequestBase(), IReturn<IdResponse>
{
    open var connectId:String? = null
    /**
    * The id of the account (profile, shop) from the targets list.
    */
    @ApiMember(Description="The id of the account (profile, shop) from the targets list.", IsRequired=true)
    open var targetId:String? = null

    /**
    * Enable the integration right away.
    */
    @ApiMember(Description="Enable the integration right away.")
    open var isEnabled:Boolean? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CompletePaymentsIntegrationConnect.responseType
}

@Route(Path="/{version}/payments/integrations/{Id}/connect/disconnect", Verbs="POST")
open class DisconnectPaymentsIntegrationConnect : CodeMashRequestBase(), IReturn<DisconnectPaymentsIntegrationConnectResponse>
{
    /**
    * Integration view id.
    */
    @ApiMember(Description="Integration view id.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = DisconnectPaymentsIntegrationConnectResponse::class.java }
    override fun getResponseType(): Any? = DisconnectPaymentsIntegrationConnect.responseType
}

/**
* Disable logging service
*/
@Route(Path="/{version}/logs/disable", Verbs="PUT")
@Api(Description="Disable logging service")
open class DisableLogging : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableLogging.responseType
}

@Route(Path="/{version}/logs/enable", Verbs="PUT")
open class EnableLogging : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * When true, also create a Norbix Logging integration backed by the project's default database.
    */
    @ApiMember(DataType="boolean", Description="When true, also create a Norbix Logging integration backed by the project's default database.", Name="createNorbixLogging", ParameterType="query")
    open var createNorbixLogging:Boolean? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableLogging.responseType
}

/**
* Delete integration for particular project
*/
@Route(Path="/{version}/logs/integrations/{Id}", Verbs="DELETE")
@Api(Description="Delete integration for particular project")
open class DeleteLoggingIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Logging integration id to delete, from get_logging_integrations.
    */
    @ApiMember(Description="Logging integration id to delete, from get_logging_integrations.", IsRequired=true)
    open var id:String? = null

    /**
    * When true and this is a Norbix Logging integration, also permanently wipes the stored log entries in its backing database. Ignored for other providers.
    */
    @ApiMember(Description="When true and this is a Norbix Logging integration, also permanently wipes the stored log entries in its backing database. Ignored for other providers.")
    open var wipeLogs:Boolean? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteLoggingIntegrationRequest.responseType
}

/**
* Disable integration for particular project
*/
@Route(Path="/{version}/logs/integrations/{Id}/disable", Verbs="PUT")
@Api(Description="Disable integration for particular project")
open class DisableLoggingIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Logging integration id to disable, from get_logging_integrations.
    */
    @ApiMember(Description="Logging integration id to disable, from get_logging_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableLoggingIntegrationRequest.responseType
}

/**
* Enable integration for particular project
*/
@Route(Path="/{version}/logs/integrations/{Id}/enable", Verbs="PUT")
@Api(Description="Enable integration for particular project")
open class EnableLoggingIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Logging integration id to enable, from get_logging_integrations.
    */
    @ApiMember(Description="Logging integration id to enable, from get_logging_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableLoggingIntegrationRequest.responseType
}

/**
* Gets integration by specified Id
*/
@Route(Path="/{version}/logs/integrations/{id}", Verbs="GET")
@Api(Description="Gets integration by specified Id")
open class GetLoggingIntegration : CodeMashRequestBase(), IReturn<GetLoggingIntegrationResponse>
{
    /**
    * Logging integration id to fetch, from get_logging_integrations.
    */
    @ApiMember(Description="Logging integration id to fetch, from get_logging_integrations.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetLoggingIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetLoggingIntegration.responseType
}

/**
* Gets integrations
*/
@Route(Path="/{version}/logs/integrations", Verbs="GET")
@Api(Description="Gets integrations")
open class GetLoggingIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetLoggingIntegrationsResponse>
{
    companion object { private val responseType = GetLoggingIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetLoggingIntegrations.responseType
}

/**
* Saves logging integration
*/
@Route(Path="/{version}/logs/integrations", Verbs="POST")
@Api(Description="Saves logging integration")
@DataContract
open class SaveLoggingIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:LoggingIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveLoggingIntegration.responseType
}

/**
* Test logging integration
*/
@Route(Path="/{version}/logs/integrations/test", Verbs="POST")
@Api(Description="Test logging integration")
open class TestLoggingIntegration : CodeMashRequestBase(), IReturn<TestLoggingIntegrationResponse>
{
    /**
    * Logging integration id to test, from get_logging_integrations.
    */
    @ApiMember(Description="Logging integration id to test, from get_logging_integrations.", IsRequired=true)
    open var integrationId:String? = null
    companion object { private val responseType = TestLoggingIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestLoggingIntegration.responseType
}

/**
* Delete every log entry stored in the project's Norbix Logging integration
*/
@Route(Path="/{version}/logs/clean", Verbs="POST")
@Api(Description="Delete every log entry stored in the project's Norbix Logging integration")
open class CleanLogs : CodeMashRequestBase(), IReturn<CleanLogsResponse>
{
    companion object { private val responseType = CleanLogsResponse::class.java }
    override fun getResponseType(): Any? = CleanLogs.responseType
}

/**
* Fetch the audit trail for a correlation id
*/
@Route(Path="/{version}/logs/audit", Verbs="GET")
@Api(Description="Fetch the audit trail for a correlation id")
open class GetLogsByCorrelationId : CodeMashRequestBase(), IReturn<GetLogsByCorrelationIdResponse>
{
    /**
    * The correlation id whose full request trail you want.
    */
    @ApiMember(DataType="string", Description="The correlation id whose full request trail you want.", IsRequired=true, Name="correlationId", ParameterType="query")
    open var targetCorrelationId:String? = null
    companion object { private val responseType = GetLogsByCorrelationIdResponse::class.java }
    override fun getResponseType(): Any? = GetLogsByCorrelationId.responseType
}

/**
* Fetch one tenant log entry by id
*/
@Route(Path="/{version}/logs/{Id}", Verbs="GET")
@Api(Description="Fetch one tenant log entry by id")
open class GetLog : CodeMashRequestBase(), IReturn<GetLogResponse>
{
    /**
    * The log entry id (24 hex characters), from a get_logs row.
    */
    @ApiMember(Description="The log entry id (24 hex characters), from a get_logs row.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetLogResponse::class.java }
    override fun getResponseType(): Any? = GetLog.responseType
}

/**
* Fetch a filtered, cursor-paged list of tenant log entries
*/
@Route(Path="/{version}/logs", Verbs="GET")
@Api(Description="Fetch a filtered, cursor-paged list of tenant log entries")
open class GetLogs : CodeMashListPaginationRequestBase(), IReturn<GetLogsResponse>
{
    /**
    * Severity filter: Information, Warning or Error.
    */
    @ApiMember(DataType="string", Description="Severity filter: Information, Warning or Error.", Name="level", ParameterType="query")
    open var level:String? = null

    /**
    * Module filter: Database, Email, Membership, etc.
    */
    @ApiMember(DataType="string", Description="Module filter: Database, Email, Membership, etc.", Name="module", ParameterType="query")
    open var module:String? = null

    /**
    * Correlation id filter. Empty = no filter (show all).
    */
    @ApiMember(DataType="string", Description="Correlation id filter. Empty = no filter (show all).", Name="logCorrelationId", ParameterType="query")
    open var logCorrelationId:String? = null

    /**
    * Exact event code filter (e.g. db:record:insert).
    */
    @ApiMember(DataType="string", Description="Exact event code filter (e.g. db:record:insert).", Name="eventCode", ParameterType="query")
    open var eventCode:String? = null

    /**
    * Free-text search over title and message.
    */
    @ApiMember(DataType="string", Description="Free-text search over title and message.", Name="search", ParameterType="query")
    open var search:String? = null

    /**
    * Meta key to filter on (e.g. taskId). Letters, digits and _ only. Must come with metaValue.
    */
    @ApiMember(DataType="string", Description="Meta key to filter on (e.g. taskId). Letters, digits and _ only. Must come with metaValue.", Name="metaKey", ParameterType="query")
    open var metaKey:String? = null

    /**
    * Exact Meta value for metaKey (e.g. a task id tsk_...). Must come with metaKey.
    */
    @ApiMember(DataType="string", Description="Exact Meta value for metaKey (e.g. a task id tsk_...). Must come with metaKey.", Name="metaValue", ParameterType="query")
    open var metaValue:String? = null

    /**
    * Start of the timestamp range (inclusive, UTC). Optional.
    */
    @ApiMember(Description="Start of the timestamp range (inclusive, UTC). Optional.")
    open var fromUtc:Date? = null

    /**
    * End of the timestamp range (inclusive, UTC). Optional.
    */
    @ApiMember(Description="End of the timestamp range (inclusive, UTC). Optional.")
    open var toUtc:Date? = null
    companion object { private val responseType = GetLogsResponse::class.java }
    override fun getResponseType(): Any? = GetLogs.responseType
}

/**
* Fetch the per-project log settings (flags)
*/
@Route(Path="/{version}/logs/settings", Verbs="GET")
@Api(Description="Fetch the per-project log settings (flags)")
open class GetLogSettings : CodeMashRequestBase(), IReturn<GetLogSettingsResponse>
{
    companion object { private val responseType = GetLogSettingsResponse::class.java }
    override fun getResponseType(): Any? = GetLogSettings.responseType
}

/**
* Update the per-project log settings (flags)
*/
@Route(Path="/{version}/logs/settings", Verbs="POST")
@Api(Description="Update the per-project log settings (flags)")
open class SaveLogSettings : CodeMashRequestBase(), IReturn<SaveLogSettingsResponse>
{
    /**
    * Drop log entries from requests originating from the Norbix studio (cloud dashboard). Not sent = unchanged.
    */
    @ApiMember(Description="Drop log entries from requests originating from the Norbix studio (cloud dashboard). Not sent = unchanged.")
    open var skipCloudDashboardLogs:Boolean? = null

    /**
    * Strip request/response body meta off http:request / http:response log entries. Not sent = unchanged.
    */
    @ApiMember(Description="Strip request/response body meta off http:request / http:response log entries. Not sent = unchanged.")
    open var skipHttpBodyMeta:Boolean? = null

    /**
    * Turn on tenant-visible log entries for AI chat turns. Default false. Not sent = unchanged.
    */
    @ApiMember(Description="Turn on tenant-visible log entries for AI chat turns. Default false. Not sent = unchanged.")
    open var aiChatLoggingEnabled:Boolean? = null
    companion object { private val responseType = SaveLogSettingsResponse::class.java }
    override fun getResponseType(): Any? = SaveLogSettings.responseType
}

/**
* Paste-ready prompt and client snippets to connect an AI tool to this installation.
*/
@Route(Path="/{version}/account/agent/onboarding", Verbs="GET")
@Api(Description="Paste-ready prompt and client snippets to connect an AI tool to this installation.")
open class GetAgentOnboardingRequest : RequestBase(), IReturn<GetAgentOnboardingResponse>
{
    open var projectId:String? = null
    companion object { private val responseType = GetAgentOnboardingResponse::class.java }
    override fun getResponseType(): Any? = GetAgentOnboardingRequest.responseType
}

/**
* The AI project-context summary: the projects the caller may work on, with their settings — never a secret.
*/
@Route(Path="/{version}/account/ai/context", Verbs="GET")
@Api(Description="The AI project-context summary: the projects the caller may work on, with their settings — never a secret.")
open class GetAiContextRequest : RequestBase(), IReturn<GetAiContextResponse>
{
    open var projectId:String? = null
    open var format:String? = null
    open var knownVersion:String? = null
    companion object { private val responseType = GetAiContextResponse::class.java }
    override fun getResponseType(): Any? = GetAiContextRequest.responseType
}

/**
* Lists the AI tools this host exposes (external-agent bridge).
*/
@Route(Path="/{version}/account/ai/tools", Verbs="GET")
@Api(Description="Lists the AI tools this host exposes (external-agent bridge).")
open class GetAiToolsRequest : RequestBase(), IReturn<GetAiToolsResponse>
{
    open var toolset:String? = null
    companion object { private val responseType = GetAiToolsResponse::class.java }
    override fun getResponseType(): Any? = GetAiToolsRequest.responseType
}

/**
* Invokes one AI tool directly (external-agent bridge).
*/
@Route(Path="/{version}/account/ai/tools/{ToolName}", Verbs="POST")
@Api(Description="Invokes one AI tool directly (external-agent bridge).")
open class InvokeAiToolRequest : RequestBase(), IReturn<InvokeAiToolResponse>
{
    open var toolName:String? = null
    open var argumentsJson:String? = null
    companion object { private val responseType = InvokeAiToolResponse::class.java }
    override fun getResponseType(): Any? = InvokeAiToolRequest.responseType
}

/**
* Plans (preview) or builds (apply) a whole project from one spec.
*/
@Route(Path="/{version}/account/ai/scaffold", Verbs="POST")
@Api(Description="Plans (preview) or builds (apply) a whole project from one spec.")
open class ScaffoldProjectRequest : RequestBase(), IReturn<ScaffoldProjectResponse>
{
    /**
    * The project spec (a JSON object) — see the tool description.
    */
    @ApiMember(Description="The project spec (a JSON object) — see the tool description.", IsRequired=true)
    open var spec:String? = null

    /**
    * 'preview' (writes nothing) or 'apply' (builds the project).
    */
    @ApiMember(Description="'preview' (writes nothing) or 'apply' (builds the project).", IsRequired=true)
    open var mode:String? = null

    open var env:String? = null
    companion object { private val responseType = ScaffoldProjectResponse::class.java }
    override fun getResponseType(): Any? = ScaffoldProjectRequest.responseType
}

/**
* Validates a collection schema without saving it.
*/
@Route(Path="/{version}/account/ai/schemas/validate", Verbs="POST")
@Api(Description="Validates a collection schema without saving it.")
open class ValidateSchemaRequest : RequestBase(), IReturn<ValidateSchemaResponse>
{
    /**
    * The schema as JSON — see the tool description.
    */
    @ApiMember(Description="The schema as JSON — see the tool description.", IsRequired=true)
    open var schemaJson:String? = null
    companion object { private val responseType = ValidateSchemaResponse::class.java }
    override fun getResponseType(): Any? = ValidateSchemaRequest.responseType
}

/**
* Renders an email, push or SMS template with sample data.
*/
@Route(Path="/{version}/account/ai/templates/render-preview", Verbs="POST")
@Api(Description="Renders an email, push or SMS template with sample data.")
open class RenderTemplatePreviewRequest : RequestBase(), IReturn<RenderTemplatePreviewResponse>, IHasEnv
{
    /**
    * The project of templateId. Not needed to render a body.
    */
    @ApiMember(Description="The project of templateId. Not needed to render a body.")
    open var projectId:String? = null

    override var env:String? = null
    /**
    * email | push | sms
    */
    @ApiMember(Description="email | push | sms", IsRequired=true)
    open var channel:String? = null

    /**
    * An existing template id (tmpl_…). Needs projectId. Leave empty to render body instead.
    */
    @ApiMember(Description="An existing template id (tmpl_…). Needs projectId. Leave empty to render body instead.")
    open var templateId:String? = null

    /**
    * Razor template text to render when there is no templateId.
    */
    @ApiMember(Description="Razor template text to render when there is no templateId.")
    open var body:String? = null

    /**
    * Email subject / push title / SMS subject to render with body. Optional.
    */
    @ApiMember(Description="Email subject / push title / SMS subject to render with body. Optional.")
    open var subject:String? = null

    /**
    * Sample data as a JSON object, read by the template as @Model.
    */
    @ApiMember(Description="Sample data as a JSON object, read by the template as @Model.")
    open var sampleData:String? = null
    companion object { private val responseType = RenderTemplatePreviewResponse::class.java }
    override fun getResponseType(): Any? = RenderTemplatePreviewRequest.responseType
}

/**
* MCP server endpoint (Streamable HTTP): JSON-RPC 2.0 over POST, server stream over GET, session end over DELETE.
*/
@Route(Path="/{version}/account/mcp", Verbs="POST")
// @Route(Path="/{version}/account/mcp", Verbs="GET")
// @Route(Path="/{version}/account/mcp", Verbs="DELETE")
@Api(Description="MCP server endpoint (Streamable HTTP): JSON-RPC 2.0 over POST, server stream over GET, session end over DELETE.")
open class McpRequest : IReturn<String>
{
    open var version:String? = null
    open var toolsets:String? = null
    open var requestStream:InputStream? = null
    companion object { private val responseType = String::class.java }
    override fun getResponseType(): Any? = McpRequest.responseType
}

/**
* Reads a project's AI Brief: the requirements, decisions and assumptions the assistant recorded from conversations, each with the chat turn, user and time it came from.
*/
@Route(Path="/{version}/projects/{projectId}/ai/brief", Verbs="GET")
@Api(Description="Reads a project's AI Brief: the requirements, decisions and assumptions the assistant recorded from conversations, each with the chat turn, user and time it came from.")
open class GetProjectBriefRequest : CodeMashRequestBase(), IReturn<GetProjectBriefResponse>
{
    /**
    * Return the Brief events after this sequence number as well (0 = all). Omit for the snapshot only.
    */
    @ApiMember(Description="Return the Brief events after this sequence number as well (0 = all). Omit for the snapshot only.")
    open var sinceSeq:Long? = null
    companion object { private val responseType = GetProjectBriefResponse::class.java }
    override fun getResponseType(): Any? = GetProjectBriefRequest.responseType
}

/**
* The Norbix skill pack: every skill the MCP server serves, with its files.
*/
@Route(Path="/{version}/account/ai/skills", Verbs="GET")
@Api(Description="The Norbix skill pack: every skill the MCP server serves, with its files.")
open class GetAiSkillPackRequest : RequestBase(), IReturn<GetAiSkillPackResponse>
{
    companion object { private val responseType = GetAiSkillPackResponse::class.java }
    override fun getResponseType(): Any? = GetAiSkillPackRequest.responseType
}

/**
* Lists the app templates: reviewed starting points for a whole backend (blog, CRM, HR …).
*/
@Route(Path="/{version}/account/ai/templates/apps", Verbs="GET")
@Api(Description="Lists the app templates: reviewed starting points for a whole backend (blog, CRM, HR …).")
open class GetAppTemplatesRequest : RequestBase(), IReturn<GetAppTemplatesResponse>
{
    /**
    * A few words about the app being built. Templates whose tags match come first. Optional.
    */
    @ApiMember(Description="A few words about the app being built. Templates whose tags match come first. Optional.")
    open var query:String? = null
    companion object { private val responseType = GetAppTemplatesResponse::class.java }
    override fun getResponseType(): Any? = GetAppTemplatesRequest.responseType
}

/**
* Reads one app template: its guide and its collection specs.
*/
@Route(Path="/{version}/account/ai/templates/apps/{Id}", Verbs="GET")
@Api(Description="Reads one app template: its guide and its collection specs.")
open class GetAppTemplateRequest : RequestBase(), IReturn<GetAppTemplateResponse>
{
    /**
    * The template id, e.g. hr.
    */
    @ApiMember(Description="The template id, e.g. hr.", IsRequired=true)
    open var id:String? = null
    companion object { private val responseType = GetAppTemplateResponse::class.java }
    override fun getResponseType(): Any? = GetAppTemplateRequest.responseType
}

/**
* Searches the schema registry: reviewed collection shapes to build from.
*/
@Route(Path="/{version}/account/ai/templates/schemas", Verbs="GET")
@Api(Description="Searches the schema registry: reviewed collection shapes to build from.")
open class SearchSchemaTemplatesRequest : RequestBase(), IReturn<SearchSchemaTemplatesResponse>
{
    /**
    * One or a few words, e.g. employee. Empty lists the first entities by id.
    */
    @ApiMember(Description="One or a few words, e.g. employee. Empty lists the first entities by id.")
    open var query:String? = null

    /**
    * How many hits to return: 10 by default, 25 at most.
    */
    @ApiMember(Description="How many hits to return: 10 by default, 25 at most.")
    open var take:Int? = null
    companion object { private val responseType = SearchSchemaTemplatesResponse::class.java }
    override fun getResponseType(): Any? = SearchSchemaTemplatesRequest.responseType
}

/**
* Reads schema registry entities with their related ones.
*/
@Route(Path="/{version}/account/ai/templates/schemas/graph", Verbs="GET")
@Api(Description="Reads schema registry entities with their related ones.")
open class GetEntityGraphRequest : RequestBase(), IReturn<GetEntityGraphResponse>
{
    /**
    * Comma-separated entity ids, e.g. blog_posts,comments.
    */
    @ApiMember(Description="Comma-separated entity ids, e.g. blog_posts,comments.", IsRequired=true)
    open var names:String? = null

    /**
    * 0 = named only, 1 = with directly related entities (default), 3 at most.
    */
    @ApiMember(Description="0 = named only, 1 = with directly related entities (default), 3 at most.")
    open var depth:Int? = null
    companion object { private val responseType = GetEntityGraphResponse::class.java }
    override fun getResponseType(): Any? = GetEntityGraphRequest.responseType
}

/**
* Save a trigger on an AI project event
*/
@Route(Path="/{version}/ai/triggers", Verbs="POST")
@Api(Description="Save a trigger on an AI project event")
@DataContract
open class SaveAiProjectTrigger : SaveTrigger(), IReturn<IdResponse>
{
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveAiProjectTrigger.responseType
}

/**
* Gets the triggers on AI project events
*/
@Route(Path="/{version}/ai/triggers", Verbs="GET")
@Api(Description="Gets the triggers on AI project events")
open class GetAiProjectTriggers : GetTriggers(), IReturn<GetAiTriggersResponse>
{
    companion object { private val responseType = GetAiTriggersResponse::class.java }
    override fun getResponseType(): Any? = GetAiProjectTriggers.responseType
}

/**
* Gets one trigger on an AI project event
*/
@Route(Path="/{version}/ai/triggers/{id}", Verbs="GET")
@Api(Description="Gets one trigger on an AI project event")
open class GetAiProjectTrigger : GetTrigger(), IReturn<GetAiTriggerResponse>
{
    companion object { private val responseType = GetAiTriggerResponse::class.java }
    override fun getResponseType(): Any? = GetAiProjectTrigger.responseType
}

/**
* Enable a trigger on an AI project event
*/
@Route(Path="/{version}/ai/triggers/{triggerId}/enable", Verbs="PATCH")
@Api(Description="Enable a trigger on an AI project event")
@DataContract
open class EnableAiProjectTrigger : EnableTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableAiProjectTrigger.responseType
}

/**
* Disable a trigger on an AI project event
*/
@Route(Path="/{version}/ai/triggers/{triggerId}/disable", Verbs="PATCH")
@Api(Description="Disable a trigger on an AI project event")
@DataContract
open class DisableAiProjectTrigger : DisableTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableAiProjectTrigger.responseType
}

/**
* Delete a trigger on an AI project event
*/
@Route(Path="/{version}/ai/triggers/{triggerId}", Verbs="DELETE")
@Api(Description="Delete a trigger on an AI project event")
@DataContract
open class DeleteAiProjectTrigger : DeleteTrigger(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteAiProjectTrigger.responseType
}

/**
* Starts a browser sign-in for the Norbix CLI (OAuth device authorization, RFC 8628): a device code for polling and a user code the person confirms on the dashboard.
*/
@Route(Path="/{version}/auth/device/start", Verbs="POST")
@Api(Description="Starts a browser sign-in for the Norbix CLI (OAuth device authorization, RFC 8628): a device code for polling and a user code the person confirms on the dashboard.")
open class AuthDeviceStartRequest : RequestBase(), IReturn<AuthDeviceStartResponse>, INoSessionCookies
{
    /**
    * Who asks, shown on the dashboard, e.g. "norbix-cli". 1–80 printable characters.
    */
    @ApiMember(Description="Who asks, shown on the dashboard, e.g. \"norbix-cli\". 1–80 printable characters.", IsRequired=true)
    open var clientName:String? = null

    /**
    * The computer name, shown on the dashboard and part of the AI service user's name (cleaned, at most 40 characters).
    */
    @ApiMember(Description="The computer name, shown on the dashboard and part of the AI service user's name (cleaned, at most 40 characters).")
    open var deviceName:String? = null

    /**
    * The project the CLI wants to work in. It must be a project of the account of the person who allows the sign-in.
    */
    @ApiMember(Description="The project the CLI wants to work in. It must be a project of the account of the person who allows the sign-in.")
    open var projectId:String? = null
    companion object { private val responseType = AuthDeviceStartResponse::class.java }
    override fun getResponseType(): Any? = AuthDeviceStartRequest.responseType
}

/**
* Polls a CLI browser sign-in (RFC 8628). Always HTTP 200: an error name (authorization_pending, slow_down, access_denied, expired_token, invalid_grant, invalid_request) or the tokens, once.
*/
@Route(Path="/{version}/auth/device/token", Verbs="POST")
@Api(Description="Polls a CLI browser sign-in (RFC 8628). Always HTTP 200: an error name (authorization_pending, slow_down, access_denied, expired_token, invalid_grant, invalid_request) or the tokens, once.")
open class AuthDeviceTokenRequest : RequestBase(), IReturn<AuthDeviceTokenResponse>, INoSessionCookies
{
    /**
    * The deviceCode from POST /auth/device/start.
    */
    @ApiMember(Description="The deviceCode from POST /auth/device/start.", IsRequired=true)
    open var deviceCode:String? = null
    companion object { private val responseType = AuthDeviceTokenResponse::class.java }
    override fun getResponseType(): Any? = AuthDeviceTokenRequest.responseType
}

/**
* The dashboard screen for a CLI browser sign-in: the client and computer that asked, and the roles the signed-in person may give.
*/
@Route(Path="/{version}/auth/device/consent", Verbs="GET")
@Api(Description="The dashboard screen for a CLI browser sign-in: the client and computer that asked, and the roles the signed-in person may give.")
open class AuthDeviceConsentRequest : RequestBase(), IReturn<AuthDeviceConsentResponse>
{
    /**
    * The code the terminal shows, XXXX-XXXX (case, spaces and the dash do not matter).
    */
    @ApiMember(Description="The code the terminal shows, XXXX-XXXX (case, spaces and the dash do not matter).", IsRequired=true)
    open var userCode:String? = null
    companion object { private val responseType = AuthDeviceConsentResponse::class.java }
    override fun getResponseType(): Any? = AuthDeviceConsentRequest.responseType
}

/**
* The signed-in person's decision on a CLI browser sign-in: allow with Membership roles, or deny.
*/
@Route(Path="/{version}/auth/device/consent", Verbs="POST")
@Api(Description="The signed-in person's decision on a CLI browser sign-in: allow with Membership roles, or deny.")
open class AuthDeviceConsentDecisionRequest : RequestBase(), IReturn<AuthDeviceConsentDecisionResponse>
{
    /**
    * The code the terminal shows, XXXX-XXXX.
    */
    @ApiMember(Description="The code the terminal shows, XXXX-XXXX.", IsRequired=true)
    open var userCode:String? = null

    /**
    * allow | deny.
    */
    @ApiMember(Description="allow | deny.", IsRequired=true)
    open var decision:String? = null

    /**
    * For allow: account role ids (acc_…_nr_…) to give.
    */
    @ApiMember(Description="For allow: account role ids (acc_…_nr_…) to give.")
    open var accountRoleIds:ArrayList<String>? = null

    /**
    * For allow: project roles to give, [{ projectId, roleIds: [pr_…_nr_…] }].
    */
    @ApiMember(Description="For allow: project roles to give, [{ projectId, roleIds: [pr_…_nr_…] }].")
    open var projectRoles:ArrayList<AiProjectRoleIdsDto>? = null
    companion object { private val responseType = AuthDeviceConsentDecisionResponse::class.java }
    override fun getResponseType(): Any? = AuthDeviceConsentDecisionRequest.responseType
}

/**
* OAuth protected-resource metadata (RFC 9728) for the Hub MCP endpoint.
*/
@Route(Path="/.well-known/oauth-protected-resource", Verbs="GET")
// @Route(Path="/.well-known/oauth-protected-resource/{Path*}", Verbs="GET")
@Api(Description="OAuth protected-resource metadata (RFC 9728) for the Hub MCP endpoint.")
open class OAuthProtectedResourceMetadataRequest : IReturn<String>, INoSessionCookies
{
    open var path:String? = null
    companion object { private val responseType = String::class.java }
    override fun getResponseType(): Any? = OAuthProtectedResourceMetadataRequest.responseType
}

/**
* OAuth authorization-server metadata (RFC 8414).
*/
@Route(Path="/.well-known/oauth-authorization-server", Verbs="GET")
// @Route(Path="/.well-known/oauth-authorization-server/{Path*}", Verbs="GET")
@Api(Description="OAuth authorization-server metadata (RFC 8414).")
open class OAuthAuthorizationServerMetadataRequest : IReturn<String>, INoSessionCookies
{
    open var path:String? = null
    companion object { private val responseType = String::class.java }
    override fun getResponseType(): Any? = OAuthAuthorizationServerMetadataRequest.responseType
}

/**
* Registers an MCP client for OAuth (RFC 7591). Public clients only: PKCE, no secret.
*/
@Route(Path="/{version}/oauth/register", Verbs="POST")
@Api(Description="Registers an MCP client for OAuth (RFC 7591). Public clients only: PKCE, no secret.")
open class OAuthRegisterRequest : IReturn<String>, INoSessionCookies
{
    open var version:String? = null
    open var requestStream:InputStream? = null
    companion object { private val responseType = String::class.java }
    override fun getResponseType(): Any? = OAuthRegisterRequest.responseType
}

/**
* OAuth authorization endpoint: checks the request and redirects to the dashboard consent screen.
*/
@Route(Path="/{version}/oauth/authorize", Verbs="GET")
@Api(Description="OAuth authorization endpoint: checks the request and redirects to the dashboard consent screen.")
open class OAuthAuthorizeRequest : IReturn<String>, INoSessionCookies
{
    open var version:String? = null
    companion object { private val responseType = String::class.java }
    override fun getResponseType(): Any? = OAuthAuthorizeRequest.responseType
}

/**
* The dashboard consent screen for an AI tool: the client, where it returns to, and the roles the signed-in person may give.
*/
@Route(Path="/{version}/oauth/consent", Verbs="GET")
@Api(Description="The dashboard consent screen for an AI tool: the client, where it returns to, and the roles the signed-in person may give.")
open class OAuthConsentRequest : RequestBase(), IReturn<OAuthConsentResponse>
{
    /**
    * OAuth response_type from the authorize request (must be "code").
    */
    @ApiMember(Description="OAuth response_type from the authorize request (must be \"code\").")
    open var responseType:String? = null

    /**
    * OAuth client_id from the authorize request.
    */
    @ApiMember(Description="OAuth client_id from the authorize request.")
    open var clientId:String? = null

    /**
    * OAuth redirect_uri from the authorize request.
    */
    @ApiMember(Description="OAuth redirect_uri from the authorize request.")
    open var redirectUri:String? = null

    /**
    * PKCE code_challenge from the authorize request.
    */
    @ApiMember(Description="PKCE code_challenge from the authorize request.")
    open var codeChallenge:String? = null

    /**
    * PKCE code_challenge_method from the authorize request (must be "S256").
    */
    @ApiMember(Description="PKCE code_challenge_method from the authorize request (must be \"S256\").")
    open var codeChallengeMethod:String? = null

    /**
    * OAuth state from the authorize request; returned to the client unchanged.
    */
    @ApiMember(Description="OAuth state from the authorize request; returned to the client unchanged.")
    open var state:String? = null

    /**
    * OAuth resource (RFC 8707) from the authorize request.
    */
    @ApiMember(Description="OAuth resource (RFC 8707) from the authorize request.")
    open var resource:String? = null

    /**
    * OAuth scope from the authorize request.
    */
    @ApiMember(Description="OAuth scope from the authorize request.")
    open var scope:String? = null
    companion object { private val responseType = OAuthConsentResponse::class.java }
    override fun getResponseType(): Any? = OAuthConsentRequest.responseType
}

/**
* The signed-in person's decision on the consent screen: allow with roles, or deny. Returns the address to send the browser to.
*/
@Route(Path="/{version}/oauth/consent", Verbs="POST")
@Api(Description="The signed-in person's decision on the consent screen: allow with roles, or deny. Returns the address to send the browser to.")
open class OAuthConsentDecisionRequest : RequestBase(), IReturn<OAuthConsentDecisionResponse>
{
    /**
    * OAuth response_type from the authorize request (must be "code").
    */
    @ApiMember(Description="OAuth response_type from the authorize request (must be \"code\").")
    open var responseType:String? = null

    /**
    * OAuth client_id from the authorize request.
    */
    @ApiMember(Description="OAuth client_id from the authorize request.")
    open var clientId:String? = null

    /**
    * OAuth redirect_uri from the authorize request.
    */
    @ApiMember(Description="OAuth redirect_uri from the authorize request.")
    open var redirectUri:String? = null

    /**
    * PKCE code_challenge from the authorize request.
    */
    @ApiMember(Description="PKCE code_challenge from the authorize request.")
    open var codeChallenge:String? = null

    /**
    * PKCE code_challenge_method from the authorize request (must be "S256").
    */
    @ApiMember(Description="PKCE code_challenge_method from the authorize request (must be \"S256\").")
    open var codeChallengeMethod:String? = null

    /**
    * OAuth state from the authorize request; returned to the client unchanged.
    */
    @ApiMember(Description="OAuth state from the authorize request; returned to the client unchanged.")
    open var state:String? = null

    /**
    * OAuth resource (RFC 8707) from the authorize request.
    */
    @ApiMember(Description="OAuth resource (RFC 8707) from the authorize request.")
    open var resource:String? = null

    /**
    * OAuth scope from the authorize request.
    */
    @ApiMember(Description="OAuth scope from the authorize request.")
    open var scope:String? = null

    /**
    * The consentTicket from GET /oauth/consent.
    */
    @ApiMember(Description="The consentTicket from GET /oauth/consent.", IsRequired=true)
    open var consentTicket:String? = null

    /**
    * allow | deny.
    */
    @ApiMember(Description="allow | deny.", IsRequired=true)
    open var decision:String? = null

    /**
    * For allow: account role ids (acc_…_nr_…) to give.
    */
    @ApiMember(Description="For allow: account role ids (acc_…_nr_…) to give.")
    open var accountRoleIds:ArrayList<String>? = null

    /**
    * For allow: project roles to give, [{ projectId, roleIds: [pr_…_nr_…] }].
    */
    @ApiMember(Description="For allow: project roles to give, [{ projectId, roleIds: [pr_…_nr_…] }].")
    open var projectRoles:ArrayList<AiProjectRoleIdsDto>? = null
    companion object { private val responseType = OAuthConsentDecisionResponse::class.java }
    override fun getResponseType(): Any? = OAuthConsentDecisionRequest.responseType
}

/**
* OAuth token endpoint: authorization code (PKCE S256) or refresh token → access token.
*/
@Route(Path="/{version}/oauth/token", Verbs="POST")
@Api(Description="OAuth token endpoint: authorization code (PKCE S256) or refresh token → access token.")
open class OAuthTokenRequest : IReturn<String>, INoSessionCookies
{
    open var version:String? = null
    companion object { private val responseType = String::class.java }
    override fun getResponseType(): Any? = OAuthTokenRequest.responseType
}

/**
* OAuth token revocation (RFC 7009): revokes the grant behind a refresh or access token.
*/
@Route(Path="/{version}/oauth/revoke", Verbs="POST")
@Api(Description="OAuth token revocation (RFC 7009): revokes the grant behind a refresh or access token.")
open class OAuthRevokeRequest : IReturn<String>, INoSessionCookies
{
    open var version:String? = null
    companion object { private val responseType = String::class.java }
    override fun getResponseType(): Any? = OAuthRevokeRequest.responseType
}

@Route(Path="/{version}/ai/integrations/embeddings/{Id}", Verbs="DELETE")
open class DeleteEmbeddingIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the embedding integration to delete.
    */
    @ApiMember(Description="Id of the embedding integration to delete.")
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteEmbeddingIntegrationRequest.responseType
}

@Route(Path="/{version}/ai/integrations/embeddings/{Id}", Verbs="GET")
open class GetEmbeddingIntegration : CodeMashRequestBase(), IReturn<GetEmbeddingIntegrationResponse>
{
    /**
    * Id of the embedding integration to fetch.
    */
    @ApiMember(Description="Id of the embedding integration to fetch.")
    open var id:String? = null
    companion object { private val responseType = GetEmbeddingIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetEmbeddingIntegration.responseType
}

@Route(Path="/{version}/ai/integrations/embeddings", Verbs="GET")
open class GetEmbeddingIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetEmbeddingIntegrationsResponse>
{
    companion object { private val responseType = GetEmbeddingIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetEmbeddingIntegrations.responseType
}

@Route(Path="/{version}/ai/integrations/embeddings", Verbs="POST")
@DataContract
open class SaveEmbeddingIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:EmbeddingIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveEmbeddingIntegration.responseType
}

@Route(Path="/{version}/ai/integrations/embeddings/{Id}/test", Verbs="POST")
open class TestEmbeddingIntegration : CodeMashRequestBase(), IReturn<TestEmbeddingIntegrationResponse>
{
    /**
    * Id of the embedding integration to test.
    */
    @ApiMember(Description="Id of the embedding integration to test.")
    open var id:String? = null
    companion object { private val responseType = TestEmbeddingIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestEmbeddingIntegration.responseType
}

@Route(Path="/{version}/ai/integrations/llms/{Id}", Verbs="DELETE")
open class DeleteLlmIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the LLM integration to delete.
    */
    @ApiMember(Description="Id of the LLM integration to delete.")
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteLlmIntegrationRequest.responseType
}

@Route(Path="/{version}/ai/integrations/llms/{Id}/disable", Verbs="PUT")
open class DisableLlmIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the LLM integration to disable.
    */
    @ApiMember(Description="Id of the LLM integration to disable.")
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableLlmIntegrationRequest.responseType
}

@Route(Path="/{version}/ai/integrations/llms/{Id}/enable", Verbs="PUT")
open class EnableLlmIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the LLM integration to enable.
    */
    @ApiMember(Description="Id of the LLM integration to enable.")
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableLlmIntegrationRequest.responseType
}

@Route(Path="/{version}/ai/integrations/llms/{id}", Verbs="GET")
open class GetLlmIntegration : CodeMashRequestBase(), IReturn<GetLlmIntegrationResponse>
{
    /**
    * Id of the LLM integration to fetch.
    */
    @ApiMember(Description="Id of the LLM integration to fetch.")
    open var id:String? = null
    companion object { private val responseType = GetLlmIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetLlmIntegration.responseType
}

@Route(Path="/{version}/ai/integrations/llms/integrations", Verbs="GET")
open class GetLlmIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetLlmIntegrationsResponse>
{
    companion object { private val responseType = GetLlmIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetLlmIntegrations.responseType
}

@Route(Path="/{version}/ai/integrations/llms/model-suggestions", Verbs="GET")
open class GetLlmModelSuggestions : CodeMashRequestBase(), IReturn<GetLlmModelSuggestionsResponse>
{
    open var provider:String? = null
    companion object { private val responseType = GetLlmModelSuggestionsResponse::class.java }
    override fun getResponseType(): Any? = GetLlmModelSuggestions.responseType
}

@Route(Path="/{version}/ai/integrations/llms/", Verbs="POST")
@DataContract
open class SaveLlmIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:LlmIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveLlmIntegration.responseType
}

@Route(Path="/{version}/ai/integrations/llms/{Id}/default", Verbs="PUT")
open class SetLlmIntegrationAsDefaultRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the LLM integration to make the default.
    */
    @ApiMember(Description="Id of the LLM integration to make the default.")
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SetLlmIntegrationAsDefaultRequest.responseType
}

@Route(Path="/{version}/ai/integrations/llms/test", Verbs="POST")
open class TestLlmIntegration : CodeMashRequestBase(), IReturn<TestLlmIntegrationResponse>
{
    /**
    * Id of the LLM integration to test.
    */
    @ApiMember(Description="Id of the LLM integration to test.")
    open var integrationId:String? = null
    companion object { private val responseType = TestLlmIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestLlmIntegration.responseType
}

@Route(Path="/{version}/ai/integrations/mcp/{Id}", Verbs="DELETE")
open class DeleteMcpIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the MCP integration to delete.
    */
    @ApiMember(Description="Id of the MCP integration to delete.")
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteMcpIntegrationRequest.responseType
}

@Route(Path="/{version}/ai/integrations/mcp/{Id}/disable", Verbs="PUT")
open class DisableMcpIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the MCP integration to disable.
    */
    @ApiMember(Description="Id of the MCP integration to disable.")
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableMcpIntegrationRequest.responseType
}

@Route(Path="/{version}/ai/integrations/mcp/{Id}/enable", Verbs="PUT")
open class EnableMcpIntegrationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Id of the MCP integration to enable.
    */
    @ApiMember(Description="Id of the MCP integration to enable.")
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableMcpIntegrationRequest.responseType
}

@Route(Path="/{version}/ai/integrations/mcp/{id}", Verbs="GET")
open class GetMcpIntegration : CodeMashRequestBase(), IReturn<GetMcpIntegrationResponse>
{
    /**
    * Id of the MCP integration to fetch.
    */
    @ApiMember(Description="Id of the MCP integration to fetch.")
    open var id:String? = null
    companion object { private val responseType = GetMcpIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetMcpIntegration.responseType
}

@Route(Path="/{version}/ai/integrations/mcp/integrations", Verbs="GET")
open class GetMcpIntegrations : CodeMashListPaginationRequestBase(), IReturn<GetMcpIntegrationsResponse>
{
    companion object { private val responseType = GetMcpIntegrationsResponse::class.java }
    override fun getResponseType(): Any? = GetMcpIntegrations.responseType
}

@Route(Path="/{version}/ai/integrations/mcp/", Verbs="POST")
@DataContract
open class SaveMcpIntegration : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember(Name="integration")
    @SerializedName("integration")
    open var integration:McpIntegrationRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveMcpIntegration.responseType
}

@Route(Path="/{version}/ai/integrations/mcp/test", Verbs="POST")
open class TestMcpIntegration : CodeMashRequestBase(), IReturn<TestLlmIntegrationResponse>
{
    /**
    * Id of the MCP integration to test.
    */
    @ApiMember(Description="Id of the MCP integration to test.")
    open var integrationId:String? = null
    companion object { private val responseType = TestLlmIntegrationResponse::class.java }
    override fun getResponseType(): Any? = TestMcpIntegration.responseType
}

/**
* Gets the project's webhook integration
*/
@Route(Path="/{version}/webhooks/integration", Verbs="GET")
@Api(Description="Gets the project's webhook integration")
open class GetWebhookIntegration : CodeMashRequestBase(), IReturn<GetWebhookIntegrationResponse>
{
    companion object { private val responseType = GetWebhookIntegrationResponse::class.java }
    override fun getResponseType(): Any? = GetWebhookIntegration.responseType
}

@Route(Path="/{version}/webhooks/integration/secret", Verbs="GET")
open class RevealWebhookIntegrationSecretRequest : CodeMashRequestBase(), IReturn<RevealWebhookIntegrationSecretResponse>
{
    companion object { private val responseType = RevealWebhookIntegrationSecretResponse::class.java }
    override fun getResponseType(): Any? = RevealWebhookIntegrationSecretRequest.responseType
}

@Route(Path="/{version}/webhooks/integration/secret/rotate", Verbs="POST")
open class RotateWebhookIntegrationSecretRequest : CodeMashRequestBase(), IReturn<RotateWebhookIntegrationSecretResponse>
{
    companion object { private val responseType = RotateWebhookIntegrationSecretResponse::class.java }
    override fun getResponseType(): Any? = RotateWebhookIntegrationSecretRequest.responseType
}

@Route(Path="/{version}/webhooks/integration/extra-headers", Verbs="PUT")
open class UpdateWebhookIntegrationExtraHeadersRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The integration-wide static headers to send with every delivery. Pass an empty dictionary to clear all extra headers.
    */
    @ApiMember(Description="The integration-wide static headers to send with every delivery. Pass an empty dictionary to clear all extra headers.")
    open var extraHeaders:HashMap<String,String>? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateWebhookIntegrationExtraHeadersRequest.responseType
}

@Route(Path="/{version}/webhooks/{source}/{integrationInstanceId}", Verbs="POST")
open class ReceiveWebhook : IReturnVoid
{
    open var version:String? = null
    open var source:String? = null
    open var integrationInstanceId:String? = null
    open var requestStream:InputStream? = null
}

@Route(Path="/{version}/webhooks/destinations/{DestinationId}/disable", Verbs="PUT")
open class DisableWebhookDestinationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The webhook destination id to disable, from get_webhook_integration.
    */
    @ApiMember(Description="The webhook destination id to disable, from get_webhook_integration.", IsRequired=true)
    open var destinationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableWebhookDestinationRequest.responseType
}

@Route(Path="/{version}/webhooks/destinations/{DestinationId}/enable", Verbs="PUT")
open class EnableWebhookDestinationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The webhook destination id to enable, from get_webhook_integration.
    */
    @ApiMember(Description="The webhook destination id to enable, from get_webhook_integration.", IsRequired=true)
    open var destinationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableWebhookDestinationRequest.responseType
}

@Route(Path="/{version}/webhooks/destinations/{DestinationId}", Verbs="DELETE")
open class RemoveWebhookDestinationRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The webhook destination id to remove, from get_webhook_integration.
    */
    @ApiMember(Description="The webhook destination id to remove, from get_webhook_integration.", IsRequired=true)
    open var destinationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = RemoveWebhookDestinationRequest.responseType
}

@Route(Path="/{version}/webhooks/destinations", Verbs="POST")
open class SaveWebhookDestinationRequest : CodeMashRequestBase(), IReturn<SaveWebhookDestinationResponse>
{
    /**
    * Existing destination id to overwrite, from get_webhook_integration. Omit to create a new destination.
    */
    @ApiMember(Description="Existing destination id to overwrite, from get_webhook_integration. Omit to create a new destination.")
    open var destinationId:String? = null

    /**
    * Display name for the destination.
    */
    @ApiMember(Description="Display name for the destination.", IsRequired=true)
    open var destinationName:String? = null

    /**
    * The HTTPS endpoint URL that will receive the webhook deliveries.
    */
    @ApiMember(Description="The HTTPS endpoint URL that will receive the webhook deliveries.", IsRequired=true)
    open var endpointUrl:String? = null

    /**
    * The event names this destination subscribes to. Empty subscribes to none.
    */
    @ApiMember(Description="The event names this destination subscribes to. Empty subscribes to none.")
    open var selectedEvents:ArrayList<String> = ArrayList<String>()

    /**
    * Destination-specific static headers sent with every delivery to this destination. These win over the integration-wide extra headers on duplicate keys.
    */
    @ApiMember(Description="Destination-specific static headers sent with every delivery to this destination. These win over the integration-wide extra headers on duplicate keys.")
    open var extraHeaders:HashMap<String,String>? = null

    /**
    * Whether this destination is enabled for delivery. Empty = true (enabled).
    */
    @ApiMember(Description="Whether this destination is enabled for delivery. Empty = true (enabled).")
    open var isEnabled:Boolean? = null
    companion object { private val responseType = SaveWebhookDestinationResponse::class.java }
    override fun getResponseType(): Any? = SaveWebhookDestinationRequest.responseType
}

@Route(Path="/{version}/scheduler/disable", Verbs="PUT")
open class DisableScheduler : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableScheduler.responseType
}

@Route(Path="/{version}/scheduler/enable", Verbs="PUT")
open class EnableScheduler : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableScheduler.responseType
}

@Route(Path="/{version}/scheduler/tasks/{Id}", Verbs="DELETE")
open class DeleteSchedulerTask : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteSchedulerTask.responseType
}

@Route(Path="/{version}/scheduler/tasks/{Id}/disable", Verbs="PUT")
open class DisableSchedulerTask : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DisableSchedulerTask.responseType
}

@Route(Path="/{version}/scheduler/tasks/{Id}/enable", Verbs="PUT")
open class EnableSchedulerTask : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var id:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = EnableSchedulerTask.responseType
}

/**
* Gets a scheduled task by id
*/
@Route(Path="/{version}/scheduler/tasks/{id}", Verbs="GET")
@Api(Description="Gets a scheduled task by id")
open class GetSchedulerTask : CodeMashRequestBase(), IReturn<GetSchedulerTaskResponse>
{
    open var id:String? = null
    companion object { private val responseType = GetSchedulerTaskResponse::class.java }
    override fun getResponseType(): Any? = GetSchedulerTask.responseType
}

/**
* Gets scheduled tasks
*/
@Route(Path="/{version}/scheduler/tasks", Verbs="GET")
@Api(Description="Gets scheduled tasks")
open class GetSchedulerTasks : CodeMashListPaginationRequestBase(), IReturn<GetSchedulerTasksResponse>
{
    /**
    * Optional filter — only return tasks of this type.
    */
    @ApiMember(Description="Optional filter — only return tasks of this type.")
    @SerializedName("type") open var Type:SchedulerTaskType? = null

    /**
    * Optional filter — only return tasks whose enabled state matches this value.
    */
    @ApiMember(Description="Optional filter — only return tasks whose enabled state matches this value.")
    open var enabled:Boolean? = null
    companion object { private val responseType = GetSchedulerTasksResponse::class.java }
    override fun getResponseType(): Any? = GetSchedulerTasks.responseType
}

/**
* Gets the latest runs of a scheduled task
*/
@Route(Path="/{version}/scheduler/tasks/{id}/runs", Verbs="GET")
@Api(Description="Gets the latest runs of a scheduled task")
open class GetSchedulerTaskRuns : CodeMashRequestBase(), IReturn<GetSchedulerTaskRunsResponse>
{
    open var id:String? = null
    /**
    * How many runs to return, newest first: 1-50. Default 10.
    */
    @ApiMember(DataType="integer", Description="How many runs to return, newest first: 1-50. Default 10.", Name="take", ParameterType="query")
    open var take:Int? = null
    companion object { private val responseType = GetSchedulerTaskRunsResponse::class.java }
    override fun getResponseType(): Any? = GetSchedulerTaskRuns.responseType
}

/**
* Save scheduled task
*/
@Route(Path="/{version}/scheduler/tasks", Verbs="POST")
@Api(Description="Save scheduled task")
@DataContract
open class SaveSchedulerTaskRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember
    open var taskId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var cron:String? = null

    @DataMember
    open var initiatorUserId:String? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var stopOnError:Boolean? = null

    @DataMember
    open var endsAtUnix:Long? = null

    @DataMember
    open var task:SchedulerTaskRequest? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = SaveSchedulerTaskRequest.responseType
}

@Route(Path="/{version}/resources/resolve", Verbs="POST")
open class ResolveResources : CodeMashRequestBase(), IReturn<ResolveResourcesResponse>
{
    open var refs:IReadOnlyList<ResourceRefDto>? = null
    companion object { private val responseType = ResolveResourcesResponse::class.java }
    override fun getResponseType(): Any? = ResolveResources.responseType
}

/**
* Reads which end-user AI plan one user gets and why
*/
@Route(Path="/{version}/membership/users/{userId}/ai-plan", Verbs="GET")
@Api(Description="Reads which end-user AI plan one user gets and why")
open class GetUserAiPlan : CodeMashRequestBase(), IReturn<GetUserAiPlanResponse>
{
    /**
    * The human user id (ct_…).
    */
    @ApiMember(Description="The human user id (ct_…).", IsRequired=true)
    open var userId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetUserAiPlanResponse::class.java }
    override fun getResponseType(): Any? = GetUserAiPlan.responseType
}

/**
* Clear a contact's hard bounce
*/
@Route(Path="/{version}/membership/users/{contactId}/marketing-state/{channel}/clear-bounce", Verbs="POST")
@Api(Description="Clear a contact's hard bounce")
open class ClearContactBounceRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The contact id (ct_…) whose hard bounce is cleared.
    */
    @ApiMember(Description="The contact id (ct_…) whose hard bounce is cleared.", IsRequired=true)
    open var contactId:String? = null

    /**
    * Delivery channel: Email, Sms, or Push.
    */
    @ApiMember(Description="Delivery channel: Email, Sms, or Push.", IsRequired=true)
    open var channel:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ClearContactBounceRequest.responseType
}

/**
* Create a contact
*/
@Route(Path="/{version}/membership/users", Verbs="POST")
@Api(Description="Create a contact")
open class CreateContactRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * Primary email address of the contact (optional if a phone is given).
    */
    @ApiMember(Description="Primary email address of the contact (optional if a phone is given).")
    open var primaryEmail:String? = null

    /**
    * Primary phone number in international format, e.g. +14155550123 (optional if an email is given).
    */
    @ApiMember(Description="Primary phone number in international format, e.g. +14155550123 (optional if an email is given).")
    open var primaryPhone:String? = null

    /**
    * Display name shown in the dashboard (optional).
    */
    @ApiMember(Description="Display name shown in the dashboard (optional).")
    open var displayName:String? = null

    /**
    * Contact's first name (optional).
    */
    @ApiMember(Description="Contact's first name (optional).")
    open var firstName:String? = null

    /**
    * Contact's last name (optional).
    */
    @ApiMember(Description="Contact's last name (optional).")
    open var lastName:String? = null

    /**
    * Tags to put on the new contact — free labels campaigns and segments select by, normalised like any tag.
    */
    @ApiMember(Description="Tags to put on the new contact — free labels campaigns and segments select by, normalised like any tag.")
    open var tags:ArrayList<String>? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = CreateContactRequest.responseType
}

/**
* Archive a contact
*/
@Route(Path="/{version}/membership/users/{contactId}", Verbs="DELETE")
@Api(Description="Archive a contact")
open class DeleteContact : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The contact id (ct_…) to archive. Get it from get_all_contacts.
    */
    @ApiMember(Description="The contact id (ct_…) to archive. Get it from get_all_contacts.", IsRequired=true)
    open var contactId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteContact.responseType
}

/**
* Get a contact
*/
@Route(Path="/{version}/membership/users/{contactId}", Verbs="GET")
@Api(Description="Get a contact")
open class GetContact : CodeMashRequestBase(), IReturn<GetContactResponse>
{
    /**
    * The contact id (ct_…) to fetch, or a login id (usr_…) — then the contact that owns that login is returned. Get it from get_all_contacts.
    */
    @ApiMember(Description="The contact id (ct_…) to fetch, or a login id (usr_…) — then the contact that owns that login is returned. Get it from get_all_contacts.", IsRequired=true)
    open var contactId:String? = null
    companion object { private val responseType = GetContactResponse::class.java }
    override fun getResponseType(): Any? = GetContact.responseType
}

/**
* List contacts
*/
@Route(Path="/{version}/membership/users", Verbs="GET")
@Api(Description="List contacts")
open class GetAllContacts : CodeMashRequestBase(), IReturn<GetAllContactsResponse>
{
    /**
    * Cursor for the next page: pass the nextCursor from the previous call. Omit for the first page.
    */
    @ApiMember(Description="Cursor for the next page: pass the nextCursor from the previous call. Omit for the first page.")
    open var startingAfter:String? = null

    /**
    * How many contacts to return per page (default 50).
    */
    @ApiMember(Description="How many contacts to return per page (default 50).")
    open var pageSize:Int? = null

    /**
    * Free text, case-insensitive: matches the email, phone, display / first / last / full name, or any login's user name or email; an exact contact id (ct_…) or login id (usr_…) finds that contact.
    */
    @ApiMember(Description="Free text, case-insensitive: matches the email, phone, display / first / last / full name, or any login's user name or email; an exact contact id (ct_…) or login id (usr_…) finds that contact.")
    open var search:String? = null

    /**
    * Case-insensitive part of the email (primary email or any login's email).
    */
    @ApiMember(Description="Case-insensitive part of the email (primary email or any login's email).")
    open var email:String? = null

    /**
    * Case-insensitive part of any login's user name.
    */
    @ApiMember(Description="Case-insensitive part of any login's user name.")
    open var userName:String? = null

    /**
    * Login status names, any of: Registered, PendingValidation, Active, Unregistered, Suspended, InActive, Blocked.
    */
    @ApiMember(Description="Login status names, any of: Registered, PendingValidation, Active, Unregistered, Suspended, InActive, Blocked.")
    open var statuses:ArrayList<String>? = null

    /**
    * Login type names, any of: Service, Email, UserName, Phone, Guest, Social.
    */
    @ApiMember(Description="Login type names, any of: Service, Email, UserName, Phone, Guest, Social.")
    open var types:ArrayList<String>? = null

    /**
    * Composite project-role ids (pr_{project}_nr_{role}); the contact holds any of them.
    */
    @ApiMember(Description="Composite project-role ids (pr_{project}_nr_{role}); the contact holds any of them.")
    open var roleNames:ArrayList<String>? = null

    /**
    * Contact tags; the contact carries any of them.
    */
    @ApiMember(Description="Contact tags; the contact carries any of them.")
    open var tags:ArrayList<String>? = null

    /**
    * Exact contact ids (ct_…) or login ids (usr_…), at most 200: the contacts with any of them, with their names. Use it to show a name next to the usr_… ids of runs or per-user folders in one call; set pageSize to the number of ids.
    */
    @ApiMember(Description="Exact contact ids (ct_…) or login ids (usr_…), at most 200: the contacts with any of them, with their names. Use it to show a name next to the usr_… ids of runs or per-user folders in one call; set pageSize to the number of ids.")
    open var ids:ArrayList<String>? = null
    companion object { private val responseType = GetAllContactsResponse::class.java }
    override fun getResponseType(): Any? = GetAllContacts.responseType
}

/**
* Merge contacts
*/
@Route(Path="/{version}/membership/users/merge", Verbs="POST")
@Api(Description="Merge contacts")
open class MergeContactsRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The contact id (ct_…) that will remain after the merge (the survivor).
    */
    @ApiMember(Description="The contact id (ct_…) that will remain after the merge (the survivor).", IsRequired=true)
    open var survivorId:String? = null

    /**
    * The contact ids (ct_…) to merge into the survivor and archive. At least one.
    */
    @ApiMember(Description="The contact ids (ct_…) to merge into the survivor and archive. At least one.", IsRequired=true)
    open var mergedIds:ArrayList<String> = ArrayList<String>()
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = MergeContactsRequest.responseType
}

/**
* Repair contact roles from their logins
*/
@Route(Path="/{version}/membership/users/repair-roles", Verbs="POST")
@Api(Description="Repair contact roles from their logins")
open class RepairContactRolesRequest : CodeMashRequestBase(), IReturn<RepairContactRolesResponse>
{
    /**
    * True = only count what would change. False = write. Empty = true (only count).
    */
    @ApiMember(Description="True = only count what would change. False = write. Empty = true (only count).")
    open var dryRun:Boolean? = null
    companion object { private val responseType = RepairContactRolesResponse::class.java }
    override fun getResponseType(): Any? = RepairContactRolesRequest.responseType
}

/**
* Update a contact
*/
@Route(Path="/{version}/membership/users/{contactId}", Verbs="PATCH")
@Api(Description="Update a contact")
open class UpdateContactRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The contact id (ct_…) to update. Get it from get_all_contacts.
    */
    @ApiMember(Description="The contact id (ct_…) to update. Get it from get_all_contacts.", IsRequired=true)
    open var contactId:String? = null

    /**
    * Display name shown in the dashboard.
    */
    @ApiMember(Description="Display name shown in the dashboard.")
    open var displayName:String? = null

    /**
    * First name.
    */
    @ApiMember(Description="First name.")
    open var firstName:String? = null

    /**
    * Last name.
    */
    @ApiMember(Description="Last name.")
    open var lastName:String? = null

    /**
    * Full name (overrides first/last when set).
    */
    @ApiMember(Description="Full name (overrides first/last when set).")
    open var fullName:String? = null

    /**
    * Company or organisation name.
    */
    @ApiMember(Description="Company or organisation name.")
    open var company:String? = null

    /**
    * Free-text internal notes about the contact.
    */
    @ApiMember(Description="Free-text internal notes about the contact.")
    open var notes:String? = null

    /**
    * Gender: Male, Female or Other.
    */
    @ApiMember(Description="Gender: Male, Female or Other.")
    open var gender:String? = null

    /**
    * Birth date as a unix timestamp in MILLISECONDS (UTC).
    */
    @ApiMember(Description="Birth date as a unix timestamp in MILLISECONDS (UTC).")
    open var birthDate:Long? = null

    /**
    * IANA time zone id, e.g. Europe/Vilnius.
    */
    @ApiMember(Description="IANA time zone id, e.g. Europe/Vilnius.")
    open var timeZone:String? = null

    /**
    * Preferred language/locale code, e.g. en or en-US.
    */
    @ApiMember(Description="Preferred language/locale code, e.g. en or en-US.")
    open var language:String? = null

    /**
    * Address line 1 (street).
    */
    @ApiMember(Description="Address line 1 (street).")
    open var addressLine1:String? = null

    /**
    * Address line 2 (apartment, suite, etc.).
    */
    @ApiMember(Description="Address line 2 (apartment, suite, etc.).")
    open var addressLine2:String? = null

    /**
    * Country name or code.
    */
    @ApiMember(Description="Country name or code.")
    open var country:String? = null

    /**
    * City.
    */
    @ApiMember(Description="City.")
    open var city:String? = null

    /**
    * State, region or province.
    */
    @ApiMember(Description="State, region or province.")
    open var state:String? = null

    /**
    * Postal or ZIP code.
    */
    @ApiMember(Description="Postal or ZIP code.")
    open var postalCode:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = UpdateContactRequest.responseType
}

/**
* Link a login to a contact
*/
@Route(Path="/{version}/membership/users/{contactId}/identities", Verbs="POST")
@Api(Description="Link a login to a contact")
open class AddContactIdentityRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The contact id (ct_…) to link the login to.
    */
    @ApiMember(Description="The contact id (ct_…) to link the login to.", IsRequired=true)
    open var contactId:String? = null

    /**
    * The login (identity) id (usr_…) to link to the contact.
    */
    @ApiMember(Description="The login (identity) id (usr_…) to link to the contact.", IsRequired=true)
    open var authId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = AddContactIdentityRequest.responseType
}

/**
* Make a login the contact's primary
*/
@Route(Path="/{version}/membership/users/{contactId}/identities/{authId}/promote", Verbs="POST")
@Api(Description="Make a login the contact's primary")
open class PromoteContactIdentityRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The contact id (ct_…) whose login is being promoted.
    */
    @ApiMember(Description="The contact id (ct_…) whose login is being promoted.", IsRequired=true)
    open var contactId:String? = null

    /**
    * The linked login (identity) id (usr_…) to make primary.
    */
    @ApiMember(Description="The linked login (identity) id (usr_…) to make primary.", IsRequired=true)
    open var authId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = PromoteContactIdentityRequest.responseType
}

/**
* Unlink a login from a contact
*/
@Route(Path="/{version}/membership/users/{contactId}/identities/{authId}", Verbs="DELETE")
@Api(Description="Unlink a login from a contact")
open class RemoveContactIdentityRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The contact id (ct_…) to unlink the login from.
    */
    @ApiMember(Description="The contact id (ct_…) to unlink the login from.", IsRequired=true)
    open var contactId:String? = null

    /**
    * The login (identity) id (usr_…) to unlink from the contact.
    */
    @ApiMember(Description="The login (identity) id (usr_…) to unlink from the contact.", IsRequired=true)
    open var authId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = RemoveContactIdentityRequest.responseType
}

@Route(Path="/{version}/files/item/private", Verbs="POST")
open class MakeFilePrivateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The files integration the file lives on.
    */
    @ApiMember(Description="The files integration the file lives on.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * Path of the file, relative to the integration.
    */
    @ApiMember(Description="Path of the file, relative to the integration.", IsRequired=true)
    open var path:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = MakeFilePrivateRequest.responseType
}

@Route(Path="/{version}/files/item/public", Verbs="POST")
open class MakeFilePublicRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The files integration the file lives on.
    */
    @ApiMember(Description="The files integration the file lives on.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * Path of the file to publish, relative to the integration.
    */
    @ApiMember(Description="Path of the file to publish, relative to the integration.", IsRequired=true)
    open var path:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = MakeFilePublicRequest.responseType
}

@Route(Path="/{version}/files/folder/private", Verbs="POST")
open class MakeFolderPrivateRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The files integration the folder lives on.
    */
    @ApiMember(Description="The files integration the folder lives on.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * Folder prefix, relative to the integration.
    */
    @ApiMember(Description="Folder prefix, relative to the integration.", IsRequired=true)
    open var path:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = MakeFolderPrivateRequest.responseType
}

@Route(Path="/{version}/files/folder/public", Verbs="POST")
open class MakeFolderPublicRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The files integration the folder lives on.
    */
    @ApiMember(Description="The files integration the folder lives on.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * Folder prefix to publish, relative to the integration.
    */
    @ApiMember(Description="Folder prefix to publish, relative to the integration.", IsRequired=true)
    open var path:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = MakeFolderPublicRequest.responseType
}

@Route(Path="/{version}/files/upload-link/commit", Verbs="POST")
open class CommitFileUploadLink : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The files integration id, as given to request_file_upload_link.
    */
    @ApiMember(Description="The files integration id, as given to request_file_upload_link.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * The same Path as given to request_file_upload_link.
    */
    @ApiMember(Description="The same Path as given to request_file_upload_link.", IsRequired=true)
    open var path:String? = null

    /**
    * Optional. The name people see; the last part of Path when absent.
    */
    @ApiMember(Description="Optional. The name people see; the last part of Path when absent.")
    open var fileName:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = CommitFileUploadLink.responseType
}

@Route(Path="/{version}/files/item", Verbs="GET")
open class GetFile : CodeMashRequestBase(), IReturn<GetFileResponse>
{
    /**
    * The files integration id to read from, from get_files_integrations.
    */
    @ApiMember(Description="The files integration id to read from, from get_files_integrations.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * The path of the file to fetch metadata for.
    */
    @ApiMember(Description="The path of the file to fetch metadata for.", IsRequired=true)
    open var path:String? = null
    companion object { private val responseType = GetFileResponse::class.java }
    override fun getResponseType(): Any? = GetFile.responseType
}

@Route(Path="/{version}/files/folder", Verbs="GET")
open class GetFolderFiles : CodeMashListPaginationRequestBase(), IReturn<GetFolderFilesResponse>
{
    /**
    * The files integration id to list from, from get_files_integrations.
    */
    @ApiMember(Description="The files integration id to list from, from get_files_integrations.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * Path prefix to list. Empty / null lists the root.
    */
    @ApiMember(Description="Path prefix to list. Empty / null lists the root.")
    open var path:String? = null
    companion object { private val responseType = GetFolderFilesResponse::class.java }
    override fun getResponseType(): Any? = GetFolderFiles.responseType
}

@Route(Path="/{version}/files/import", Verbs="POST")
open class ImportFileFromLink : CodeMashRequestBase(), IReturn<ImportFileFromLinkResponse>
{
    /**
    * The files integration id to store into, from get_files_integrations.
    */
    @ApiMember(Description="The files integration id to store into, from get_files_integrations.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * The public https link of the file. Signed links are fine; their query is never shown or logged.
    */
    @ApiMember(Description="The public https link of the file. Signed links are fine; their query is never shown or logged.", IsRequired=true)
    open var url:String? = null

    /**
    * Where the file goes, folders included, e.g. marketing/launch/scene-1.mp4.
    */
    @ApiMember(Description="Where the file goes, folders included, e.g. marketing/launch/scene-1.mp4.", IsRequired=true)
    open var path:String? = null

    /**
    * Optional. The name people see; the last part of Path when absent.
    */
    @ApiMember(Description="Optional. The name people see; the last part of Path when absent.")
    open var fileName:String? = null
    companion object { private val responseType = ImportFileFromLinkResponse::class.java }
    override fun getResponseType(): Any? = ImportFileFromLink.responseType
}

@Route(Path="/{version}/files/upload-link", Verbs="POST")
open class RequestFileUploadLink : CodeMashRequestBase(), IReturn<RequestFileUploadLinkResponse>
{
    /**
    * The files integration id to store into, from get_files_integrations.
    */
    @ApiMember(Description="The files integration id to store into, from get_files_integrations.", IsRequired=true)
    open var filesIntegrationId:String? = null

    /**
    * Where the file goes, folders included, e.g. marketing/launch/cover.png.
    */
    @ApiMember(Description="Where the file goes, folders included, e.g. marketing/launch/cover.png.", IsRequired=true)
    open var path:String? = null

    /**
    * The file's media type, e.g. image/png or video/mp4. Send the same value as the PUT's Content-Type header.
    */
    @ApiMember(Description="The file's media type, e.g. image/png or video/mp4. Send the same value as the PUT's Content-Type header.", IsRequired=true)
    open var fileContentType:String? = null

    /**
    * Optional. How long the link works, in seconds (default 15 minutes, 3600 at most).
    */
    @ApiMember(Description="Optional. How long the link works, in seconds (default 15 minutes, 3600 at most).")
    open var expirationSeconds:Int? = null
    companion object { private val responseType = RequestFileUploadLinkResponse::class.java }
    override fun getResponseType(): Any? = RequestFileUploadLink.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/imports", Verbs="POST")
@Api(Description="Database")
open class CreateCollectionImport : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * The uploaded CSV's file ref, from the upload call.
    */
    @ApiMember(Description="The uploaded CSV's file ref, from the upload call.", IsRequired=true)
    open var file:FileResourceRefDto? = null

    /**
    * The target schema id.
    */
    @ApiMember(Description="The target schema id.", IsRequired=true)
    open var schemaId:String? = null

    /**
    * The target collection (schema) name.
    */
    @ApiMember(Description="The target collection (schema) name.", IsRequired=true)
    open var collectionName:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * The CSV delimiter used at upload time.
    */
    @ApiMember(Description="The CSV delimiter used at upload time.", IsRequired=true)
    open var delimiter:String? = null

    open var hasHeader:Boolean? = null
    /**
    * Column → property mapping, frozen for this import.
    */
    @ApiMember(Description="Column → property mapping, frozen for this import.", IsRequired=true)
    open var mapping:ArrayList<ImportColumnMappingDto> = ArrayList<ImportColumnMappingDto>()
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateCollectionImport.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/imports/{Id}", Verbs="DELETE")
@Api(Description="Database")
open class DeleteCollectionImportRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The import id (imp_…).
    */
    @ApiMember(Description="The import id (imp_…).", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteCollectionImportRequest.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/imports/{Id}", Verbs="GET")
@Api(Description="Database")
open class GetCollectionImport : CodeMashRequestBase(), IReturn<GetCollectionImportResponse>
{
    /**
    * The import id (imp_…).
    */
    @ApiMember(Description="The import id (imp_…).", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetCollectionImportResponse::class.java }
    override fun getResponseType(): Any? = GetCollectionImport.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/imports", Verbs="GET")
@Api(Description="Database")
open class GetCollectionImports : CodeMashListPaginationRequestBase(), IReturn<GetCollectionImportsResponse>
{
    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetCollectionImportsResponse::class.java }
    override fun getResponseType(): Any? = GetCollectionImports.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/imports/upload-url", Verbs="POST")
@Api(Description="Database")
open class RequestImportUploadUrlRequest : CodeMashRequestBase(), IReturn<RequestImportUploadUrlResponse>
{
    open var fileAccountId:String? = null
    /**
    * The original CSV file name, e.g. people.csv.
    */
    @ApiMember(Description="The original CSV file name, e.g. people.csv.", IsRequired=true)
    open var fileName:String? = null
    companion object { private val responseType = RequestImportUploadUrlResponse::class.java }
    override fun getResponseType(): Any? = RequestImportUploadUrlRequest.responseType
}

/**
* Database
*/
@Route(Path="/{version}/database/imports/analyze", Verbs="POST")
@Api(Description="Database")
open class AnalyzeImportFileRequest : CodeMashRequestBase(), IReturn<AnalyzeImportFileResponse>
{
    /**
    * The uploaded CSV's file ref, from the upload-url call.
    */
    @ApiMember(Description="The uploaded CSV's file ref, from the upload-url call.", IsRequired=true)
    open var file:FileResourceRefDto? = null

    /**
    * The CSV delimiter, e.g. "," or ";".
    */
    @ApiMember(Description="The CSV delimiter, e.g. \",\" or \";\".", IsRequired=true)
    open var delimiter:String? = null

    /**
    * Whether the first row is a header row.
    */
    @ApiMember(Description="Whether the first row is a header row.")
    open var hasHeader:Boolean? = null
    companion object { private val responseType = AnalyzeImportFileResponse::class.java }
    override fun getResponseType(): Any? = AnalyzeImportFileRequest.responseType
}

/**
* Create email campaign
*/
@Route(Path="/{version}/notifications/email/campaigns", Verbs="POST")
@Api(Description="Create email campaign")
@DataContract
open class CreateEmailCampaignRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember
    open var campaign:EmailCampaignRequest? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional. true sends the campaign now (or at a campaignTime sooner than the review window). Without it, a campaign created by an AI tool must be scheduled at least 24 hours ahead for role-based / all-users / collection audiences and at least 1 hour ahead for direct recipient lists, or it is rejected with CM-ERRORS-CAMPAIGNS-017. Set it only when the user explicitly asked to send now.
    */
    @DataMember
    @ApiMember(Description="Optional. true sends the campaign now (or at a campaignTime sooner than the review window). Without it, a campaign created by an AI tool must be scheduled at least 24 hours ahead for role-based / all-users / collection audiences and at least 1 hour ahead for direct recipient lists, or it is rejected with CM-ERRORS-CAMPAIGNS-017. Set it only when the user explicitly asked to send now.")
    open var sendNow:Boolean? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateEmailCampaignRequest.responseType
}

/**
* Deletes emails campaign from queue
*/
@Route(Path="/{version}/notifications/email/campaigns/{Id}", Verbs="DELETE")
@Api(Description="Deletes emails campaign from queue")
@DataContract
open class DeleteEmailCampaignRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    @DataMember
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteEmailCampaignRequest.responseType
}

/**
* Gets email campaign by id
*/
@Route(Path="/{version}/notifications/email/campaigns/{id}", Verbs="GET")
@Api(Description="Gets email campaign by id")
open class GetEmailCampaign : CodeMashRequestBase(), IReturn<GetEmailCampaignResponse>
{
    /**
    * The campaign id.
    */
    @ApiMember(Description="The campaign id.")
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetEmailCampaignResponse::class.java }
    override fun getResponseType(): Any? = GetEmailCampaign.responseType
}

/**
* Gets email campaigns
*/
@Route(Path="/{version}/notifications/email/campaigns", Verbs="GET")
@Api(Description="Gets email campaigns")
open class GetEmailCampaigns : CodeMashListPaginationRequestBase(), IReturn<GetEmailCampaignsResponse>
{
    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional: return only the campaign with this id.
    */
    @ApiMember(Description="Optional: return only the campaign with this id.")
    open var campaignId:String? = null

    /**
    * Optional: only campaigns that targeted this email address.
    */
    @ApiMember(Description="Optional: only campaigns that targeted this email address.")
    open var emailAddress:String? = null

    /**
    * Optional: only campaigns built on this email template id.
    */
    @ApiMember(Description="Optional: only campaigns built on this email template id.")
    open var templateId:String? = null

    /**
    * Optional lower bound for the campaign time, unix timestamp in seconds (UTC).
    */
    @ApiMember(Description="Optional lower bound for the campaign time, unix timestamp in seconds (UTC).")
    open var from:Long? = null

    /**
    * Optional upper bound for the campaign time, unix timestamp in seconds (UTC).
    */
    @ApiMember(Description="Optional upper bound for the campaign time, unix timestamp in seconds (UTC).")
    open var to:Long? = null
    companion object { private val responseType = GetEmailCampaignsResponse::class.java }
    override fun getResponseType(): Any? = GetEmailCampaigns.responseType
}

/**
* Get email campaign batches
*/
@Route(Path="/{version}/notifications/email/campaigns/{id}/batches", Verbs="GET")
@Api(Description="Get email campaign batches")
open class GetEmailCampaignBatches : CodeMashListPaginationRequestBase(), IReturn<GetEmailCampaignBatchesResponse>
{
    /**
    * The email campaign id to list batches for. Get it from get_email_campaigns.
    */
    @ApiMember(Description="The email campaign id to list batches for. Get it from get_email_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional batch id to filter to a single batch. Get it from a prior call to this tool.
    */
    @ApiMember(Description="Optional batch id to filter to a single batch. Get it from a prior call to this tool.")
    open var batchId:String? = null

    /**
    * Optional recipient email address to filter batches by.
    */
    @ApiMember(Description="Optional recipient email address to filter batches by.")
    open var emailAddress:String? = null
    companion object { private val responseType = GetEmailCampaignBatchesResponse::class.java }
    override fun getResponseType(): Any? = GetEmailCampaignBatches.responseType
}

/**
* Get an email campaign batch notification
*/
@Route(Path="/{version}/notifications/email/campaigns/{id}/batches/{batchId}/{notificationId}", Verbs="GET")
@Api(Description="Get an email campaign batch notification")
open class GetEmailCampaignBatchNotification : CodeMashListPaginationRequestBase(), IReturn<GetEmailCampaignBatchNotificationResponse>
{
    /**
    * The email campaign id. Get it from get_email_campaigns.
    */
    @ApiMember(Description="The email campaign id. Get it from get_email_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * The campaign batch id. Get it from get_email_campaign_batches.
    */
    @ApiMember(Description="The campaign batch id. Get it from get_email_campaign_batches.", IsRequired=true)
    open var batchId:String? = null

    /**
    * The notification id within the batch. Get it from get_email_campaign_batch_notifications.
    */
    @ApiMember(Description="The notification id within the batch. Get it from get_email_campaign_batch_notifications.", IsRequired=true)
    open var notificationId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetEmailCampaignBatchNotificationResponse::class.java }
    override fun getResponseType(): Any? = GetEmailCampaignBatchNotification.responseType
}

/**
* Get email campaign batch notifications
*/
@Route(Path="/{version}/notifications/email/campaigns/{id}/batches/{batchId}", Verbs="GET")
@Api(Description="Get email campaign batch notifications")
open class GetEmailCampaignBatchNotifications : CodeMashListPaginationRequestBase(), IReturn<GetEmailCampaignBatchNotificationsResponse>
{
    /**
    * The email campaign id. Get it from get_email_campaigns.
    */
    @ApiMember(Description="The email campaign id. Get it from get_email_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * The campaign batch id to list notifications for. Get it from get_email_campaign_batches.
    */
    @ApiMember(Description="The campaign batch id to list notifications for. Get it from get_email_campaign_batches.", IsRequired=true)
    open var batchId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetEmailCampaignBatchNotificationsResponse::class.java }
    override fun getResponseType(): Any? = GetEmailCampaignBatchNotifications.responseType
}

/**
* Get email campaign statistics
*/
@Route(Path="/{version}/notifications/email/campaigns/{id}/stats", Verbs="GET")
@Api(Description="Get email campaign statistics")
open class GetEmailCampaignStatistics : CodeMashRequestBase(), IReturn<GetEmailCampaignStatisticsResponse>
{
    /**
    * The email campaign id to get statistics for. Get it from get_email_campaigns.
    */
    @ApiMember(Description="The email campaign id to get statistics for. Get it from get_email_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetEmailCampaignStatisticsResponse::class.java }
    override fun getResponseType(): Any? = GetEmailCampaignStatistics.responseType
}

/**
* Preview an email notification
*/
@Route(Path="/{version}/notifications/email/preview", Verbs="GET")
@Api(Description="Preview an email notification")
open class PreviewEmailNotification : RequestBase(), IReturn<PreviewEmailNotificationResponse>
{
    /**
    * The signed preview link hash. With it the preview opens without sign-in: exactly one notification, until the link expires (30 days after sending).
    */
    @ApiMember(Description="The signed preview link hash. With it the preview opens without sign-in: exactly one notification, until the link expires (30 days after sending).")
    open var hash:String? = null

    /**
    * Signed-in preview by id: the project id. With a hash it must match the hash.
    */
    @ApiMember(Description="Signed-in preview by id: the project id. With a hash it must match the hash.")
    open var projectId:String? = null

    /**
    * Signed-in preview by id: the notification id (needs email:read). With a hash it must match the hash.
    */
    @ApiMember(Description="Signed-in preview by id: the notification id (needs email:read). With a hash it must match the hash.")
    open var notificationId:String? = null
    companion object { private val responseType = PreviewEmailNotificationResponse::class.java }
    override fun getResponseType(): Any? = PreviewEmailNotification.responseType
}

/**
* Retries the failed recipients of an email campaign
*/
@Route(Path="/{version}/notifications/email/campaigns/{Id}/retry-failed", Verbs="POST")
@Api(Description="Retries the failed recipients of an email campaign")
@DataContract
open class RetryFailedEmailNotificationsRequest : CodeMashRequestBase(), IReturn<RetryFailedEmailNotificationsResponse>
{
    /**
    * The campaign id. Get it from get_email_campaigns.
    */
    @DataMember
    @ApiMember(Description="The campaign id. Get it from get_email_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Your key for this request, at most 64 characters. The same key again returns the first answer and sends nothing; the same key with another body is refused (409).
    */
    @DataMember
    @ApiMember(Description="Your key for this request, at most 64 characters. The same key again returns the first answer and sends nothing; the same key with another body is refused (409).", IsRequired=true)
    open var idempotencyKey:String? = null

    /**
    * Optional. Only these notification ids. Default: every failed recipient of the campaign.
    */
    @DataMember
    @ApiMember(Description="Optional. Only these notification ids. Default: every failed recipient of the campaign.")
    open var notificationIds:ArrayList<String>? = null

    /**
    * Optional, default false. Also retry recipients whose failure is Ambiguous (a timeout after the request was sent) — this MAY SEND A DUPLICATE.
    */
    @DataMember
    @ApiMember(Description="Optional, default false. Also retry recipients whose failure is Ambiguous (a timeout after the request was sent) — this MAY SEND A DUPLICATE.")
    open var includeAmbiguous:Boolean? = null

    /**
    * Optional. Only these failure classes: Transient, Permanent, Unknown. Default: all three (Ambiguous only through includeAmbiguous).
    */
    @DataMember
    @ApiMember(Description="Optional. Only these failure classes: Transient, Permanent, Unknown. Default: all three (Ambiguous only through includeAmbiguous).")
    open var categories:ArrayList<String>? = null
    companion object { private val responseType = RetryFailedEmailNotificationsResponse::class.java }
    override fun getResponseType(): Any? = RetryFailedEmailNotificationsRequest.responseType
}

/**
* Stops a running email campaign
*/
@Route(Path="/{version}/notifications/email/campaigns/{Id}/stop", Verbs="POST")
@Api(Description="Stops a running email campaign")
@DataContract
open class StopEmailCampaignRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The campaign id to stop.
    */
    @DataMember
    @ApiMember(Description="The campaign id to stop.")
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = StopEmailCampaignRequest.responseType
}

/**
* Get email campaign messages
*/
@Route(Path="/{version}/notifications/emails/campaigns/{campaignId}/messages", Verbs="GET")
@Api(Description="Get email campaign messages")
open class GetEmailCampaignMessagesRequest : CodeMashListPaginationRequestBase(), IReturn<GetEmailCampaignMessagesResponse>
{
    /**
    * The email campaign id. Get it from get_email_campaigns.
    */
    @ApiMember(Description="The email campaign id. Get it from get_email_campaigns.", IsRequired=true)
    open var campaignId:String? = null

    /**
    * The campaign batch id to list messages for. Get it from get_email_campaign_batches.
    */
    @ApiMember(Description="The campaign batch id to list messages for. Get it from get_email_campaign_batches.", IsRequired=true)
    open var campaignBatchId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetEmailCampaignMessagesResponse::class.java }
    override fun getResponseType(): Any? = GetEmailCampaignMessagesRequest.responseType
}

/**
* Create SMS campaign
*/
@Route(Path="/{version}/notifications/sms/campaigns", Verbs="POST")
@Api(Description="Create SMS campaign")
@DataContract
open class CreateSmsCampaignRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    /**
    * SMS template id to send — pick one with get_sms_templates. Never invent it.
    */
    @DataMember
    @ApiMember(Description="SMS template id to send — pick one with get_sms_templates. Never invent it.")
    open var templateId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * SMS provider integration id the campaign sends through — pick one with get_sms_integrations (the project default unless the user named another). Required; never invent it.
    */
    @DataMember
    @ApiMember(Description="SMS provider integration id the campaign sends through — pick one with get_sms_integrations (the project default unless the user named another). Required; never invent it.", IsRequired=true)
    open var integrationId:String? = null

    /**
    * Optional language code forcing one template translation for every recipient.
    */
    @DataMember
    @ApiMember(Description="Optional language code forcing one template translation for every recipient.")
    open var language:String? = null

    @DataMember
    open var initiatorId:String? = null

    /**
    * Audience type: 'AllUsers' (every project member subscribed to the SMS channel — role-based delivery can address MILLIONS of contacts), 'SpecifiedUsers' (exact member ids), or 'PhoneNumbers' (raw phone numbers). Fill EXACTLY the settings object matching this value. 'Collection' delivery is not available from chat.
    */
    @DataMember
    @ApiMember(Description="Audience type: 'AllUsers' (every project member subscribed to the SMS channel — role-based delivery can address MILLIONS of contacts), 'SpecifiedUsers' (exact member ids), or 'PhoneNumbers' (raw phone numbers). Fill EXACTLY the settings object matching this value. 'Collection' delivery is not available from chat.")
    open var deliveryType:SmsCampaignRecipientsSourceTypes? = null

    /**
    * For deliveryType 'AllUsers'. JSON object: {"recipientsSourceType":"AllUsers","rolesNames":["authenticated"],"userTags":[],"campaignTime":<unix seconds UTC>}. rolesNames/userTags are optional narrowing filters — verify exact role names with get_roles.
    */
    @DataMember
    @ApiMember(Description="For deliveryType 'AllUsers'. JSON object: {\"recipientsSourceType\":\"AllUsers\",\"rolesNames\":[\"authenticated\"],\"userTags\":[],\"campaignTime\":<unix seconds UTC>}. rolesNames/userTags are optional narrowing filters — verify exact role names with get_roles.")
    open var allUsers:SmsToAllUsersDeliverySettingsDto? = null

    /**
    * For deliveryType 'SpecifiedUsers'. JSON object: {"recipientsSourceType":"SpecifiedUsers","recipients":[<member ids>],"campaignTime":<unix seconds UTC>}.
    */
    @DataMember
    @ApiMember(Description="For deliveryType 'SpecifiedUsers'. JSON object: {\"recipientsSourceType\":\"SpecifiedUsers\",\"recipients\":[<member ids>],\"campaignTime\":<unix seconds UTC>}.")
    open var specifiedUsers:SmsToUsersDeliverySettingsDto? = null

    /**
    * For deliveryType 'AccountUsers'. JSON object: {"recipientsSourceType":"AccountUsers","recipients":[<account owner / team member ids>],"campaignTime":<unix seconds UTC>}. Members without a phone number are skipped.
    */
    @DataMember
    @ApiMember(Description="For deliveryType 'AccountUsers'. JSON object: {\"recipientsSourceType\":\"AccountUsers\",\"recipients\":[<account owner / team member ids>],\"campaignTime\":<unix seconds UTC>}. Members without a phone number are skipped.")
    open var accountUsers:SmsToAccountUsersDeliverySettingsDto? = null

    @DataMember
    open var collection:SmsToCollectionRecordsDeliverySettingsDto? = null

    /**
    * For deliveryType 'PhoneNumbers'. JSON object: {"recipientsSourceType":"PhoneNumbers","phoneNumbers":["+37060000000"],"campaignTime":<unix seconds UTC>}. Numbers in international format.
    */
    @DataMember
    @ApiMember(Description="For deliveryType 'PhoneNumbers'. JSON object: {\"recipientsSourceType\":\"PhoneNumbers\",\"phoneNumbers\":[\"+37060000000\"],\"campaignTime\":<unix seconds UTC>}. Numbers in international format.")
    open var phoneNumbers:SmsToPhoneNumbersDeliverySettingsDto? = null

    /**
    * Optional. true sends the campaign now (or at a campaignTime sooner than the review window). Without it, a campaign created by an AI tool must be scheduled at least 24 hours ahead for role-based / all-users / collection audiences and at least 1 hour ahead for direct recipient lists, or it is rejected with CM-ERRORS-CAMPAIGNS-017. Set it only when the user explicitly asked to send now.
    */
    @DataMember
    @ApiMember(Description="Optional. true sends the campaign now (or at a campaignTime sooner than the review window). Without it, a campaign created by an AI tool must be scheduled at least 24 hours ahead for role-based / all-users / collection audiences and at least 1 hour ahead for direct recipient lists, or it is rejected with CM-ERRORS-CAMPAIGNS-017. Set it only when the user explicitly asked to send now.")
    open var sendNow:Boolean? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreateSmsCampaignRequest.responseType
}

/**
* Deletes sms campaign from queue
*/
@Route(Path="/{version}/notifications/sms/campaigns/{id}", Verbs="DELETE")
@Api(Description="Deletes sms campaign from queue")
open class DeleteSmsCampaign : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The campaign id to delete. Get it from get_sms_campaigns.
    */
    @ApiMember(Description="The campaign id to delete. Get it from get_sms_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeleteSmsCampaign.responseType
}

/**
* Get sms campaign by id
*/
@Route(Path="/{version}/notifications/sms/campaigns/{id}", Verbs="GET")
@Api(Description="Get sms campaign by id")
open class GetSmsCampaign : CodeMashRequestBase(), IReturn<GetSmsCampaignResponse>
{
    /**
    * The campaign id.
    */
    @ApiMember(Description="The campaign id.")
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetSmsCampaignResponse::class.java }
    override fun getResponseType(): Any? = GetSmsCampaign.responseType
}

/**
* Gets sms campaigns
*/
@Route(Path="/{version}/notifications/sms/campaigns", Verbs="GET")
@Api(Description="Gets sms campaigns")
open class GetSmsCampaigns : CodeMashListPaginationRequestBase(), IReturn<GetSmsCampaignsResponse>
{
    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional: return only the campaign with this id.
    */
    @ApiMember(Description="Optional: return only the campaign with this id.")
    open var campaignId:String? = null

    /**
    * Optional: only campaigns built on this SMS template id.
    */
    @ApiMember(Description="Optional: only campaigns built on this SMS template id.")
    open var templateId:String? = null

    /**
    * Optional lower bound for the campaign time, unix timestamp in seconds (UTC).
    */
    @ApiMember(Description="Optional lower bound for the campaign time, unix timestamp in seconds (UTC).")
    open var from:Long? = null

    /**
    * Optional upper bound for the campaign time, unix timestamp in seconds (UTC).
    */
    @ApiMember(Description="Optional upper bound for the campaign time, unix timestamp in seconds (UTC).")
    open var to:Long? = null
    companion object { private val responseType = GetSmsCampaignsResponse::class.java }
    override fun getResponseType(): Any? = GetSmsCampaigns.responseType
}

/**
* Gets sms campaign batches
*/
@Route(Path="/{version}/notifications/sms/campaigns/{id}/batches", Verbs="GET")
@Api(Description="Gets sms campaign batches")
open class GetSmsCampaignBatches : CodeMashListPaginationRequestBase(), IReturn<GetSmsCampaignBatchesResponse>
{
    /**
    * The campaign id. Get it from get_sms_campaigns.
    */
    @ApiMember(Description="The campaign id. Get it from get_sms_campaigns.")
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetSmsCampaignBatchesResponse::class.java }
    override fun getResponseType(): Any? = GetSmsCampaignBatches.responseType
}

/**
* Gets sms campaign batch notification
*/
@Route(Path="/{version}/notifications/sms/campaigns/{id}/batches/{batchId}/{notificationId}", Verbs="GET")
@Api(Description="Gets sms campaign batch notification")
open class GetSmsCampaignBatchNotification : CodeMashListPaginationRequestBase(), IReturn<GetSmsCampaignBatchNotificationResponse>
{
    /**
    * The campaign id. Get it from get_sms_campaigns.
    */
    @ApiMember(Description="The campaign id. Get it from get_sms_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * The campaign batch id. Get it from get_sms_campaign_batches.
    */
    @ApiMember(Description="The campaign batch id. Get it from get_sms_campaign_batches.", IsRequired=true)
    open var batchId:String? = null

    /**
    * The notification id. Get it from get_sms_campaign_batch_notifications.
    */
    @ApiMember(Description="The notification id. Get it from get_sms_campaign_batch_notifications.", IsRequired=true)
    open var notificationId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetSmsCampaignBatchNotificationResponse::class.java }
    override fun getResponseType(): Any? = GetSmsCampaignBatchNotification.responseType
}

/**
* Gets sms campaign batch notifications
*/
@Route(Path="/{version}/notifications/sms/campaigns/{id}/batches/{batchId}", Verbs="GET")
@Api(Description="Gets sms campaign batch notifications")
open class GetSmsCampaignBatchNotifications : CodeMashListPaginationRequestBase(), IReturn<GetSmsCampaignBatchNotificationsResponse>
{
    /**
    * The campaign id. Get it from get_sms_campaigns.
    */
    @ApiMember(Description="The campaign id. Get it from get_sms_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * The campaign batch id. Get it from get_sms_campaign_batches.
    */
    @ApiMember(Description="The campaign batch id. Get it from get_sms_campaign_batches.", IsRequired=true)
    open var batchId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetSmsCampaignBatchNotificationsResponse::class.java }
    override fun getResponseType(): Any? = GetSmsCampaignBatchNotifications.responseType
}

/**
* Get sms campaign statistics
*/
@Route(Path="/{version}/notifications/sms/campaigns/{id}/stats", Verbs="GET")
@Api(Description="Get sms campaign statistics")
open class GetSmsCampaignStatistics : CodeMashRequestBase(), IReturn<GetSmsCampaignStatisticsResponse>
{
    /**
    * The campaign id. Get it from get_sms_campaigns.
    */
    @ApiMember(Description="The campaign id. Get it from get_sms_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetSmsCampaignStatisticsResponse::class.java }
    override fun getResponseType(): Any? = GetSmsCampaignStatistics.responseType
}

/**
* Returns SMS preview notification body
*/
@Route(Path="/{version}/notifications/sms/preview", Verbs="GET")
@Api(Description="Returns SMS preview notification body")
open class PreviewSmsNotification : RequestBase(), IReturn<PreviewSmsNotificationResponse>
{
    /**
    * The signed preview link hash. With it the preview opens without sign-in: exactly one notification, until the link expires (30 days after sending).
    */
    @ApiMember(Description="The signed preview link hash. With it the preview opens without sign-in: exactly one notification, until the link expires (30 days after sending).")
    open var hash:String? = null

    /**
    * Signed-in preview by id: the project id. With a hash it must match the hash.
    */
    @ApiMember(Description="Signed-in preview by id: the project id. With a hash it must match the hash.")
    open var projectId:String? = null

    /**
    * Signed-in preview by id: the notification id (needs sms:read). With a hash it must match the hash.
    */
    @ApiMember(Description="Signed-in preview by id: the notification id (needs sms:read). With a hash it must match the hash.")
    open var notificationId:String? = null
    companion object { private val responseType = PreviewSmsNotificationResponse::class.java }
    override fun getResponseType(): Any? = PreviewSmsNotification.responseType
}

/**
* Retries the failed recipients of an SMS campaign
*/
@Route(Path="/{version}/notifications/sms/campaigns/{Id}/retry-failed", Verbs="POST")
@Api(Description="Retries the failed recipients of an SMS campaign")
@DataContract
open class RetryFailedSmsNotificationsRequest : CodeMashRequestBase(), IReturn<RetryFailedSmsNotificationsResponse>
{
    /**
    * The campaign id. Get it from get_sms_campaigns.
    */
    @DataMember
    @ApiMember(Description="The campaign id. Get it from get_sms_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Your key for this request, at most 64 characters. The same key again returns the first answer and sends nothing; the same key with another body is refused (409).
    */
    @DataMember
    @ApiMember(Description="Your key for this request, at most 64 characters. The same key again returns the first answer and sends nothing; the same key with another body is refused (409).", IsRequired=true)
    open var idempotencyKey:String? = null

    /**
    * Optional. Only these notification ids. Default: every failed recipient of the campaign.
    */
    @DataMember
    @ApiMember(Description="Optional. Only these notification ids. Default: every failed recipient of the campaign.")
    open var notificationIds:ArrayList<String>? = null

    /**
    * Optional, default false. Also retry recipients whose failure is Ambiguous (a timeout after the request was sent) — this MAY SEND A DUPLICATE.
    */
    @DataMember
    @ApiMember(Description="Optional, default false. Also retry recipients whose failure is Ambiguous (a timeout after the request was sent) — this MAY SEND A DUPLICATE.")
    open var includeAmbiguous:Boolean? = null

    /**
    * Optional. Only these failure classes: Transient, Permanent, Unknown. Default: all three (Ambiguous only through includeAmbiguous).
    */
    @DataMember
    @ApiMember(Description="Optional. Only these failure classes: Transient, Permanent, Unknown. Default: all three (Ambiguous only through includeAmbiguous).")
    open var categories:ArrayList<String>? = null
    companion object { private val responseType = RetryFailedSmsNotificationsResponse::class.java }
    override fun getResponseType(): Any? = RetryFailedSmsNotificationsRequest.responseType
}

/**
* Stops a running SMS campaign
*/
@Route(Path="/{version}/notifications/sms/campaigns/{Id}/stop", Verbs="POST")
@Api(Description="Stops a running SMS campaign")
open class StopSmsCampaignRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The campaign id to stop.
    */
    @ApiMember(Description="The campaign id to stop.")
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = StopSmsCampaignRequest.responseType
}

/**
* Gets the sms notifications
*/
@Route(Path="/{version}/notifications/sms/campaigns/{campaignId}/messages", Verbs="GET")
@Api(Description="Gets the sms notifications")
open class GetSmsCampaignMessagesRequest : CodeMashListPaginationRequestBase(), IReturn<GetSmsCampaignMessagesResponse>
{
    /**
    * The campaign id. Get it from get_sms_campaigns.
    */
    @ApiMember(Description="The campaign id. Get it from get_sms_campaigns.", IsRequired=true)
    open var campaignId:String? = null

    /**
    * The campaign batch id. Get it from get_sms_campaign_batches.
    */
    @ApiMember(Description="The campaign batch id. Get it from get_sms_campaign_batches.", IsRequired=true)
    open var campaignBatchId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetSmsCampaignMessagesResponse::class.java }
    override fun getResponseType(): Any? = GetSmsCampaignMessagesRequest.responseType
}

/**
* Count the devices a push campaign audience would reach
*/
@Route(Path="/{version}/notifications/push/campaigns/audience-count", Verbs="POST")
@Api(Description="Count the devices a push campaign audience would reach")
@DataContract
open class GetPushCampaignAudienceCountRequest : CodeMashRequestBase(), IReturn<GetPushCampaignAudienceCountResponse>
{
    /**
    * The audience, in the same shape as CreatePushCampaignRequest.campaign. Template and send options are ignored.
    */
    @DataMember
    @ApiMember(Description="The audience, in the same shape as CreatePushCampaignRequest.campaign. Template and send options are ignored.")
    open var campaign:PushCampaignRequest? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetPushCampaignAudienceCountResponse::class.java }
    override fun getResponseType(): Any? = GetPushCampaignAudienceCountRequest.responseType
}

/**
* Create push campaign
*/
@Route(Path="/{version}/notifications/push/campaigns", Verbs="POST")
@Api(Description="Create push campaign")
@DataContract
open class CreatePushCampaignRequest : CodeMashRequestBase(), IReturn<IdResponse>
{
    @DataMember
    open var campaign:PushCampaignRequest? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional. true sends the campaign now (or at a campaignTime sooner than the review window). Without it, a campaign created by an AI tool must be scheduled at least 24 hours ahead for role-based / all-users / collection audiences and at least 1 hour ahead for direct recipient lists, or it is rejected with CM-ERRORS-CAMPAIGNS-017. Set it only when the user explicitly asked to send now.
    */
    @DataMember
    @ApiMember(Description="Optional. true sends the campaign now (or at a campaignTime sooner than the review window). Without it, a campaign created by an AI tool must be scheduled at least 24 hours ahead for role-based / all-users / collection audiences and at least 1 hour ahead for direct recipient lists, or it is rejected with CM-ERRORS-CAMPAIGNS-017. Set it only when the user explicitly asked to send now.")
    open var sendNow:Boolean? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = CreatePushCampaignRequest.responseType
}

/**
* Deletes push campaign from queue
*/
@Route(Path="/{version}/notifications/push/campaigns/{Id}", Verbs="DELETE")
@Api(Description="Deletes push campaign from queue")
@DataContract
open class DeletePushCampaignRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The push campaign id to delete. Get it from get_push_campaigns.
    */
    @DataMember
    @ApiMember(Description="The push campaign id to delete. Get it from get_push_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeletePushCampaignRequest.responseType
}

/**
* Gets push campaign by id
*/
@Route(Path="/{version}/notifications/push/campaigns/{id}", Verbs="GET")
@Api(Description="Gets push campaign by id")
open class GetPushCampaign : CodeMashRequestBase(), IReturn<GetPushCampaignResponse>
{
    /**
    * The campaign id.
    */
    @ApiMember(Description="The campaign id.")
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetPushCampaignResponse::class.java }
    override fun getResponseType(): Any? = GetPushCampaign.responseType
}

/**
* Gets push campaigns
*/
@Route(Path="/{version}/notifications/push/campaigns", Verbs="GET")
@Api(Description="Gets push campaigns")
open class GetPushCampaigns : CodeMashListPaginationRequestBase(), IReturn<GetPushCampaignsResponse>
{
    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional: only campaigns built on this push template id.
    */
    @ApiMember(Description="Optional: only campaigns built on this push template id.")
    open var templateId:String? = null

    /**
    * Optional lower bound for the campaign time, unix timestamp in seconds (UTC).
    */
    @ApiMember(Description="Optional lower bound for the campaign time, unix timestamp in seconds (UTC).")
    open var from:Long? = null

    /**
    * Optional upper bound for the campaign time, unix timestamp in seconds (UTC).
    */
    @ApiMember(Description="Optional upper bound for the campaign time, unix timestamp in seconds (UTC).")
    open var to:Long? = null
    companion object { private val responseType = GetPushCampaignsResponse::class.java }
    override fun getResponseType(): Any? = GetPushCampaigns.responseType
}

/**
* Gets push campaign batches
*/
@Route(Path="/{version}/notifications/push/campaigns/{id}/batches", Verbs="GET")
@Api(Description="Gets push campaign batches")
open class GetPushCampaignBatches : CodeMashListPaginationRequestBase(), IReturn<GetPushCampaignBatchesResponse>
{
    /**
    * The push campaign id to list batches for. Get it from get_push_campaigns.
    */
    @ApiMember(Description="The push campaign id to list batches for. Get it from get_push_campaigns.")
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Optional: only return the batch with this id.
    */
    @ApiMember(Description="Optional: only return the batch with this id.")
    open var batchId:String? = null
    companion object { private val responseType = GetPushCampaignBatchesResponse::class.java }
    override fun getResponseType(): Any? = GetPushCampaignBatches.responseType
}

/**
* Gets a push campaign batch notification
*/
@Route(Path="/{version}/notifications/push/campaigns/{id}/batches/{batchId}/{notificationId}", Verbs="GET")
@Api(Description="Gets a push campaign batch notification")
open class GetPushCampaignBatchNotification : CodeMashListPaginationRequestBase(), IReturn<GetPushCampaignBatchNotificationResponse>
{
    /**
    * The push campaign id. Get it from get_push_campaigns.
    */
    @ApiMember(Description="The push campaign id. Get it from get_push_campaigns.")
    open var id:String? = null

    /**
    * The batch id. Get it from get_push_campaign_batches.
    */
    @ApiMember(Description="The batch id. Get it from get_push_campaign_batches.")
    open var batchId:String? = null

    /**
    * The notification id within the batch.
    */
    @ApiMember(Description="The notification id within the batch.")
    open var notificationId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetPushCampaignBatchNotificationResponse::class.java }
    override fun getResponseType(): Any? = GetPushCampaignBatchNotification.responseType
}

/**
* Gets push campaign batch notifications
*/
@Route(Path="/{version}/notifications/push/campaigns/{id}/batches/{batchId}", Verbs="GET")
@Api(Description="Gets push campaign batch notifications")
open class GetPushCampaignBatchNotifications : CodeMashListPaginationRequestBase(), IReturn<GetPushCampaignBatchNotificationsResponse>
{
    /**
    * The push campaign id. Get it from get_push_campaigns.
    */
    @ApiMember(Description="The push campaign id. Get it from get_push_campaigns.")
    open var id:String? = null

    /**
    * The batch id to list notifications for. Get it from get_push_campaign_batches.
    */
    @ApiMember(Description="The batch id to list notifications for. Get it from get_push_campaign_batches.")
    open var batchId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetPushCampaignBatchNotificationsResponse::class.java }
    override fun getResponseType(): Any? = GetPushCampaignBatchNotifications.responseType
}

/**
* Get push campaign statistics
*/
@Route(Path="/{version}/notifications/push/campaigns/{id}/stats", Verbs="GET")
@Api(Description="Get push campaign statistics")
open class GetPushCampaignStatistics : CodeMashRequestBase(), IReturn<GetPushCampaignStatisticsResponse>
{
    /**
    * The push campaign id to get statistics for. Get it from get_push_campaigns.
    */
    @ApiMember(Description="The push campaign id to get statistics for. Get it from get_push_campaigns.")
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetPushCampaignStatisticsResponse::class.java }
    override fun getResponseType(): Any? = GetPushCampaignStatistics.responseType
}

/**
* Returns push preview notification
*/
@Route(Path="/{version}/notifications/push/preview", Verbs="GET")
@Api(Description="Returns push preview notification")
open class PreviewPushNotification : RequestBase(), IReturn<PreviewPushNotificationResponse>
{
    /**
    * The signed preview link hash. With it the preview opens without sign-in: exactly one notification, until the link expires (30 days after sending).
    */
    @ApiMember(Description="The signed preview link hash. With it the preview opens without sign-in: exactly one notification, until the link expires (30 days after sending).")
    open var hash:String? = null

    /**
    * Signed-in preview by id: the project id. With a hash it must match the hash.
    */
    @ApiMember(Description="Signed-in preview by id: the project id. With a hash it must match the hash.")
    open var projectId:String? = null

    /**
    * Signed-in preview by id: the notification id (needs push:read). With a hash it must match the hash.
    */
    @ApiMember(Description="Signed-in preview by id: the notification id (needs push:read). With a hash it must match the hash.")
    open var notificationId:String? = null
    companion object { private val responseType = PreviewPushNotificationResponse::class.java }
    override fun getResponseType(): Any? = PreviewPushNotification.responseType
}

/**
* Retries the failed recipients of a push campaign
*/
@Route(Path="/{version}/notifications/push/campaigns/{Id}/retry-failed", Verbs="POST")
@Api(Description="Retries the failed recipients of a push campaign")
@DataContract
open class RetryFailedPushNotificationsRequest : CodeMashRequestBase(), IReturn<RetryFailedPushNotificationsResponse>
{
    /**
    * The campaign id. Get it from get_push_campaigns.
    */
    @DataMember
    @ApiMember(Description="The campaign id. Get it from get_push_campaigns.", IsRequired=true)
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null

    /**
    * Your key for this request, at most 64 characters. The same key again returns the first answer and sends nothing; the same key with another body is refused (409).
    */
    @DataMember
    @ApiMember(Description="Your key for this request, at most 64 characters. The same key again returns the first answer and sends nothing; the same key with another body is refused (409).", IsRequired=true)
    open var idempotencyKey:String? = null

    /**
    * Optional. Only these notification ids. Default: every failed recipient of the campaign.
    */
    @DataMember
    @ApiMember(Description="Optional. Only these notification ids. Default: every failed recipient of the campaign.")
    open var notificationIds:ArrayList<String>? = null

    /**
    * Optional, default false. Also retry recipients whose failure is Ambiguous (a timeout after the request was sent) — this MAY SEND A DUPLICATE.
    */
    @DataMember
    @ApiMember(Description="Optional, default false. Also retry recipients whose failure is Ambiguous (a timeout after the request was sent) — this MAY SEND A DUPLICATE.")
    open var includeAmbiguous:Boolean? = null

    /**
    * Optional. Only these failure classes: Transient, Permanent, Unknown. Default: all three (Ambiguous only through includeAmbiguous).
    */
    @DataMember
    @ApiMember(Description="Optional. Only these failure classes: Transient, Permanent, Unknown. Default: all three (Ambiguous only through includeAmbiguous).")
    open var categories:ArrayList<String>? = null
    companion object { private val responseType = RetryFailedPushNotificationsResponse::class.java }
    override fun getResponseType(): Any? = RetryFailedPushNotificationsRequest.responseType
}

/**
* Stops a running push campaign
*/
@Route(Path="/{version}/notifications/push/campaigns/{Id}/stop", Verbs="POST")
@Api(Description="Stops a running push campaign")
@DataContract
open class StopPushCampaignRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    /**
    * The campaign id to stop.
    */
    @DataMember
    @ApiMember(Description="The campaign id to stop.")
    open var id:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @DataMember
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = StopPushCampaignRequest.responseType
}

/**
* Gets push campaign messages
*/
@Route(Path="/{version}/notifications/push/campaigns/{campaignId}/messages", Verbs="GET")
@Api(Description="Gets push campaign messages")
open class GetPushCampaignMessagesRequest : CodeMashListPaginationRequestBase(), IReturn<GetPushCampaignMessagesResponse>
{
    /**
    * The push campaign id. Get it from get_push_campaigns.
    */
    @ApiMember(Description="The push campaign id. Get it from get_push_campaigns.")
    open var campaignId:String? = null

    /**
    * Optional: restrict results to this batch id. Get it from get_push_campaign_batches.
    */
    @ApiMember(Description="Optional: restrict results to this batch id. Get it from get_push_campaign_batches.")
    open var campaignBatchId:String? = null

    /**
    * Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.
    */
    @ApiMember(Description="Optional. Leave it out to use the default database integration of the request's environment. Send an id (`int_…`) only to use another one.")
    open var databaseIntegrationId:String? = null
    companion object { private val responseType = GetPushCampaignMessagesResponse::class.java }
    override fun getResponseType(): Any? = GetPushCampaignMessagesRequest.responseType
}

@Route(Path="/{version}/compliance/settings", Verbs="GET")
open class GetComplianceSettings : CodeMashRequestBase(), IReturn<GetComplianceSettingsResponse>
{
    companion object { private val responseType = GetComplianceSettingsResponse::class.java }
    override fun getResponseType(): Any? = GetComplianceSettings.responseType
}

@Route(Path="/{version}/compliance/retention", Verbs="DELETE")
open class RemoveRetentionWindowRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var dataKind:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = RemoveRetentionWindowRequest.responseType
}

@Route(Path="/{version}/compliance/retention", Verbs="POST")
open class SaveRetentionWindowRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var dataKind:String? = null
    open var days:Int? = null
    open var action:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SaveRetentionWindowRequest.responseType
}

@Route(Path="/{version}/compliance/regimes", Verbs="POST")
open class AssignRegimeRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var regime:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = AssignRegimeRequest.responseType
}

@Route(Path="/{version}/compliance/regimes", Verbs="DELETE")
open class ClearRegimeRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var regime:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ClearRegimeRequest.responseType
}

@Route(Path="/{version}/compliance/purposes", Verbs="POST")
open class DefineConsentPurposeRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var key:String? = null
    open var name:String? = null
    open var channel:String? = null
    open var mappedTags:ArrayList<String> = ArrayList<String>()
    open var regulatoryBasis:ArrayList<String> = ArrayList<String>()
    open var description:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DefineConsentPurposeRequest.responseType
}

@Route(Path="/{version}/compliance/purposes/deprecate", Verbs="POST")
open class DeprecateConsentPurposeRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var key:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = DeprecateConsentPurposeRequest.responseType
}

@Route(Path="/{version}/compliance/holds", Verbs="GET")
open class GetLegalHolds : CodeMashRequestBase(), IReturn<GetLegalHoldsResponse>
{
    companion object { private val responseType = GetLegalHoldsResponse::class.java }
    override fun getResponseType(): Any? = GetLegalHolds.responseType
}

@Route(Path="/{version}/compliance/holds", Verbs="POST")
open class PlaceLegalHoldRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var subjectKind:String? = null
    open var subjectId:String? = null
    open var reason:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = PlaceLegalHoldRequest.responseType
}

@Route(Path="/{version}/compliance/holds/release", Verbs="POST")
open class ReleaseLegalHoldRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var holdId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ReleaseLegalHoldRequest.responseType
}

@Route(Path="/{version}/compliance/dsar/approve", Verbs="POST")
open class ApproveDsarRequestRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var requestId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ApproveDsarRequestRequest.responseType
}

@Route(Path="/{version}/compliance/dsar/reject", Verbs="POST")
open class RejectDsarRequestRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var requestId:String? = null
    open var reason:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = RejectDsarRequestRequest.responseType
}

@Route(Path="/{version}/compliance/dsar", Verbs="GET")
open class GetDsarRequests : CodeMashRequestBase(), IReturn<GetDsarRequestsResponse>
{
    companion object { private val responseType = GetDsarRequestsResponse::class.java }
    override fun getResponseType(): Any? = GetDsarRequests.responseType
}

@Route(Path="/{version}/compliance/dsar", Verbs="POST")
open class OpenDsarRequestRequest : CodeMashRequestBase(), IReturn<EmptyResponse>
{
    open var subjectKind:String? = null
    open var subjectId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = OpenDsarRequestRequest.responseType
}

@Route(Path="/{version}/compliance/audit", Verbs="GET")
open class GetComplianceAuditLog : CodeMashRequestBase(), IReturn<GetComplianceAuditLogResponse>
{
    open var from:Date? = null
    open var to:Date? = null
    open var subjectKind:String? = null
    open var subjectId:String? = null
    open var limit:Int? = null
    companion object { private val responseType = GetComplianceAuditLogResponse::class.java }
    override fun getResponseType(): Any? = GetComplianceAuditLog.responseType
}

@Route(Path="/{version}/compliance/account", Verbs="GET")
open class GetAccountCompliance : RequestBase(), IReturn<GetAccountComplianceResponse>
{
    companion object { private val responseType = GetAccountComplianceResponse::class.java }
    override fun getResponseType(): Any? = GetAccountCompliance.responseType
}

@Route(Path="/{version}/compliance/account/dsar-policy", Verbs="POST")
open class SaveDsarPolicyRequest : RequestBase(), IReturn<EmptyResponse>
{
    open var mode:String? = null
    open var delayDays:Int? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SaveDsarPolicyRequest.responseType
}

@Route(Path="/{version}/compliance/account/incident-routing", Verbs="POST")
open class SaveIncidentRoutingRequest : RequestBase(), IReturn<EmptyResponse>
{
    open var autoForwardAdvisories:Boolean? = null
    open var securityContact:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = SaveIncidentRoutingRequest.responseType
}

@Route(Path="/{version}/support/cases/{CaseId}/close", Verbs="POST")
open class CloseSupportCaseRequest : RequestBase(), IReturn<EmptyResponse>
{
    open var caseId:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = CloseSupportCaseRequest.responseType
}

@Route(Path="/{version}/support/cases/{CaseId}/reopen", Verbs="POST")
open class ReopenSupportCaseRequest : RequestBase(), IReturn<EmptyResponse>
{
    open var caseId:String? = null
    open var reason:String? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ReopenSupportCaseRequest.responseType
}

@Route(Path="/{version}/support/cases/{CaseId}/resolve", Verbs="POST")
open class ResolveSupportCaseRequest : RequestBase(), IReturn<EmptyResponse>
{
    open var caseId:String? = null
    open var resolution:CaseResolutionDto? = null
    companion object { private val responseType = EmptyResponse::class.java }
    override fun getResponseType(): Any? = ResolveSupportCaseRequest.responseType
}

@Route(Path="/{version}/support/cases/{CaseId}/messages", Verbs="POST")
open class AppendSupportCaseMessageRequest : RequestBase(), IReturn<IdResponse>
{
    open var caseId:String? = null
    open var message:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = AppendSupportCaseMessageRequest.responseType
}

@Route(Path="/{version}/support/cases/{CaseId}", Verbs="GET")
open class GetSupportCase : RequestBase(), IReturn<GetSupportCaseResponse>
{
    open var caseId:String? = null
    companion object { private val responseType = GetSupportCaseResponse::class.java }
    override fun getResponseType(): Any? = GetSupportCase.responseType
}

@Route(Path="/{version}/support/cases", Verbs="GET")
open class GetSupportCases : RequestBase(), IReturn<GetSupportCasesResponse>
{
    open var pagingArgs:PagingArgs? = null
    /**
    * Only the cases of this project; empty = every case of the account
    */
    @ApiMember(Description="Only the cases of this project; empty = every case of the account")
    open var projectId:String? = null

    /**
    * Only the cases that wait for you: a question or reply from Norbix, or a solved case to confirm and close
    */
    @ApiMember(Description="Only the cases that wait for you: a question or reply from Norbix, or a solved case to confirm and close")
    open var needsCustomer:Boolean? = null
    companion object { private val responseType = GetSupportCasesResponse::class.java }
    override fun getResponseType(): Any? = GetSupportCases.responseType
}

@Route(Path="/{version}/support/cases", Verbs="POST")
open class OpenSupportCaseRequest : RequestBase(), IReturn<IdResponse>
{
    open var kind:String? = null
    open var severity:String? = null
    open var subject:String? = null
    open var message:String? = null
    open var projectId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = OpenSupportCaseRequest.responseType
}

/**
* Report a problem in Norbix itself to Norbix support.
*/
@Route(Path="/{version}/support/issues", Verbs="POST")
@Api(Description="Report a problem in Norbix itself to Norbix support.")
@DataContract
open class ReportNorbixIssueRequest : RequestBase(), IReturn<ReportNorbixIssueResponse>
{
    @DataMember
    open var subject:String? = null

    @DataMember
    open var message:String? = null

    @DataMember
    open var kind:String? = null

    @DataMember
    open var severity:String? = null

    @DataMember
    open var projectId:String? = null

    @DataMember
    open var source:String? = null

    @DataMember
    open var automatic:Boolean? = null

    @DataMember
    open var reportedBy:String? = null

    @DataMember
    open var evidence:HashMap<String,String>? = null
    companion object { private val responseType = ReportNorbixIssueResponse::class.java }
    override fun getResponseType(): Any? = ReportNorbixIssueRequest.responseType
}

@Route(Path="/{version}/support/cases/{CaseId}/attachments", Verbs="POST")
open class AddSupportCaseAttachmentRequest : RequestBase(), IReturn<IdResponse>
{
    open var caseId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = AddSupportCaseAttachmentRequest.responseType
}

@Route(Path="/{version}/support/cases/{CaseId}/attachments", Verbs="GET")
open class GetSupportCaseAttachmentsRequest : RequestBase(), IReturn<GetSupportCaseAttachmentsResponse>
{
    open var caseId:String? = null
    companion object { private val responseType = GetSupportCaseAttachmentsResponse::class.java }
    override fun getResponseType(): Any? = GetSupportCaseAttachmentsRequest.responseType
}

@Route(Path="/{version}/support/cases/{CaseId}/attachments/{AttachmentId}/download", Verbs="GET")
open class DownloadSupportCaseAttachmentRequest : RequestBase(), IReturn<ByteArray>
{
    open var caseId:String? = null
    open var attachmentId:String? = null
    companion object { private val responseType = ByteArray::class.java }
    override fun getResponseType(): Any? = DownloadSupportCaseAttachmentRequest.responseType
}

@Route(Path="/{version}/support/cases/{CaseId}/attachments/{AttachmentId}", Verbs="DELETE")
open class DeleteSupportCaseAttachmentRequest : RequestBase(), IReturn<IdResponse>
{
    open var caseId:String? = null
    open var attachmentId:String? = null
    companion object { private val responseType = IdResponse::class.java }
    override fun getResponseType(): Any? = DeleteSupportCaseAttachmentRequest.responseType
}

@Route(Path="/{version}/diagnostics/packs", Verbs="GET")
open class GetDiagnosticPacks : CodeMashRequestBase(), IReturn<GetDiagnosticPacksResponse>
{
    companion object { private val responseType = GetDiagnosticPacksResponse::class.java }
    override fun getResponseType(): Any? = GetDiagnosticPacks.responseType
}

@Route(Path="/{version}/diagnostics/packs/{PackName}/run", Verbs="POST")
open class RunDiagnosticPackRequest : CodeMashRequestBase(), IReturn<RunDiagnosticPackResponse>
{
    open var packName:String? = null
    open var packVersion:Int? = null
    open var caseId:String? = null
    companion object { private val responseType = RunDiagnosticPackResponse::class.java }
    override fun getResponseType(): Any? = RunDiagnosticPackRequest.responseType
}

@Route(Path="/{version}/diagnostics/echo", Verbs="GET")
open class GetDiagnosticEcho : CodeMashRequestBase(), IReturn<GetDiagnosticEchoResponse>
{
    open var caseId:String? = null
    companion object { private val responseType = GetDiagnosticEchoResponse::class.java }
    override fun getResponseType(): Any? = GetDiagnosticEcho.responseType
}

@Route(Path="/{version}/diagnostics/events", Verbs="GET")
open class ReadDiagnosticEventsRequest : CodeMashRequestBase(), IReturn<ReadDiagnosticEventsResponse>
{
    open var stream:String? = null
    open var from:Long? = null
    open var count:Int? = null
    open var caseId:String? = null
    companion object { private val responseType = ReadDiagnosticEventsResponse::class.java }
    override fun getResponseType(): Any? = ReadDiagnosticEventsRequest.responseType
}

@Route(Path="/{version}/diagnostics/logs", Verbs="GET")
open class QueryDiagnosticLogsRequest : CodeMashListPaginationRequestBase(), IReturn<QueryDiagnosticLogsResponse>
{
    open var level:String? = null
    open var module:String? = null
    open var logCorrelationId:String? = null
    open var eventCode:String? = null
    open var search:String? = null
    open var fromUtc:Date? = null
    open var toUtc:Date? = null
    open var caseId:String? = null
    companion object { private val responseType = QueryDiagnosticLogsResponse::class.java }
    override fun getResponseType(): Any? = QueryDiagnosticLogsRequest.responseType
}

@Route(Path="/{version}/diagnostics/redis", Verbs="GET")
open class InspectDiagnosticRedisRequest : CodeMashRequestBase(), IReturn<InspectDiagnosticRedisResponse>
{
    open var keyPattern:String? = null
    open var caseId:String? = null
    companion object { private val responseType = InspectDiagnosticRedisResponse::class.java }
    override fun getResponseType(): Any? = InspectDiagnosticRedisRequest.responseType
}

@Route(Path="/{version}/diagnostics/health/{CheckId}", Verbs="POST")
open class RunDiagnosticHealthCheckRequest : CodeMashRequestBase(), IReturn<RunDiagnosticHealthCheckResponse>
{
    open var checkId:String? = null
    open var caseId:String? = null
    companion object { private val responseType = RunDiagnosticHealthCheckResponse::class.java }
    override fun getResponseType(): Any? = RunDiagnosticHealthCheckRequest.responseType
}

/**
* Sign In
*/
@Route(Path="/auth", Verbs="GET,POST")
// @Route(Path="/auth/{provider}", Verbs="GET,POST")
// @Route(Path="/v3/auth", Verbs="POST,GET,OPTIONS")
// @Route(Path="/v3/auth/{provider}", Verbs="POST,GET,OPTIONS")
// @Route(Path="/v3/staff/auth", Verbs="POST,GET,OPTIONS")
// @Route(Path="/v3/staff/auth/{provider}", Verbs="POST,GET,OPTIONS")
@Api(Description="Sign In")
@DataContract
open class Authenticate : IReturn<AuthenticateResponse>, IPost
{
    /**
    * AuthProvider, e.g. credentials
    */
    @DataMember(Order=1)
    open var provider:String? = null

    @DataMember(Order=2)
    open var userName:String? = null

    @DataMember(Order=3)
    open var password:String? = null

    @DataMember(Order=4)
    open var rememberMe:Boolean? = null

    @DataMember(Order=5)
    open var accessToken:String? = null

    @DataMember(Order=6)
    open var accessTokenSecret:String? = null

    @DataMember(Order=7)
    open var returnUrl:String? = null

    @DataMember(Order=8)
    open var errorView:String? = null

    @DataMember(Order=9)
    open var meta:HashMap<String,String>? = null
    companion object { private val responseType = AuthenticateResponse::class.java }
    override fun getResponseType(): Any? = Authenticate.responseType
}

@Route(Path="/access-token")
@DataContract
open class GetAccessToken : IReturn<GetAccessTokenResponse>, IPost
{
    @DataMember(Order=1)
    open var refreshToken:String? = null

    @DataMember(Order=2)
    open var meta:HashMap<String,String>? = null
    companion object { private val responseType = GetAccessTokenResponse::class.java }
    override fun getResponseType(): Any? = GetAccessToken.responseType
}

open class EchoResponse
{
    open var release:CodeMashRelease? = null
    open var runtime:CodeMashRuntime? = null
    open var managedServiceHubUrl:String? = null
    open var managedServiceApiUrl:String? = null
    open var hubUrl:String? = null
    open var apiUrl:String? = null
    open var apiVersion:String? = null
    open var hubVersion:String? = null
    open var apiUrlTemplate:String? = null
    open var emailServiceConfigured:Boolean? = null
    open var rootBootstrapPasswordSource:String? = null
    open var regions:ArrayList<EchoRegionDto>? = null
    open var agent:EchoAgentDto? = null
    open var hostingPlatform:EchoHostingPlatformDto? = null
    open var connect:EchoConnectDto? = null
    open var keyless:EchoKeylessDto? = null
}

open class PublicProjectConfigDto
{
    open var displayName:String? = null
    open var websiteUrl:String? = null
    open var branding:PublicBrandDto? = null
    open var auth:PublicAuthDto? = null
    open var aiChat:PublicAiChatDto? = null
}

open class PublicLegalDocumentDto
{
    open var kind:String? = null
    open var title:String? = null
    open var body:String? = null
    open var available:Boolean? = null
}

@DataContract
open class CheckTriggerExecutionIdentityResponse : ResponseBase()
{
    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var isDefault:Boolean? = null

    @DataMember
    open var canAssign:Boolean? = null

    @DataMember
    open var missingPermissions:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var callerMissingPermissions:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var refusals:ArrayList<ExecutionIdentityRefusalDto> = ArrayList<ExecutionIdentityRefusalDto>()
}

@DataContract
open class GetTriggerDefinitionResponse : ResponseBase()
{
    @DataMember
    open var trigger:SaveTriggerRequest? = null
}

@DataContract
open class GetTriggersNeedingAttentionResponse : ResponseBase()
{
    @DataMember
    open var items:ArrayList<TriggerAttentionDto> = ArrayList<TriggerAttentionDto>()
}

open class GetTriggerRunsResponse : ResponseBase()
{
    open var list:PaginatedResponse<TriggerRunListProjection>? = null
}

open class GetTriggerRunResponse : ResponseBase()
{
    open var item:TriggerRunDto? = null
}

@DataContract
open class TestTriggerPreExecuteCodeResponse : ResponseBase()
{
    @DataMember
    open var outcome:String? = null

    @DataMember
    open var triggerRuns:Boolean? = null

    @DataMember
    open var problems:ArrayList<TriggerActivationTestProblem> = ArrayList<TriggerActivationTestProblem>()
}

@DataContract
open class GetFlexClustersResponse : ResponseBase()
{
    @DataMember
    open var clusters:IReadOnlyList<FlexClusterDto>? = null

    @DataMember
    open var canCreateNew:Boolean? = null

    @DataMember
    open var cannotCreateReason:String? = null
}

open class EmptyResponse : ResponseBase()
{
}

open class GetAccountProfileResponse : ResponseBase()
{
    open var item:AccountOwnerDto? = null
}

open class GetAccountStatusResponse : ResponseBase()
{
    open var item:AccountStatusDto? = null
}

@DataContract
open class CheckBundleDiscountResponse : ResponseBase()
{
    @DataMember
    open var discount:BundleDiscountDto? = null
}

@DataContract
open class CreateStripeCheckoutSessionResponse : IdResponse()
{
    @DataMember
    open var trialIncluded:Boolean? = null

    @DataMember
    open var noTrialReason:String? = null

    @DataMember
    open var clientSecret:String? = null

    @DataMember
    open var publishableKey:String? = null
}

@DataContract
open class GetStripeBillingPortalUrlResponse : IdResponse()
{
}

@DataContract
open class GetManagedServiceBundlesResponse : ResponseBase()
{
    @DataMember
    open var bundles:IReadOnlyList<ManagedServiceBundleDto>? = null
}

@DataContract
open class CreateTeamMemberFromInvitationResponse : IdResponse()
{
    @DataMember
    open var token:String? = null
}

@DataContract
open class TrialWaitlistResponse : ResponseBase()
{
    @DataMember
    open var status:String? = null

    @DataMember
    open var message:String? = null
}

@DataContract
open class TrialAvailabilityResponse : ResponseBase()
{
    @DataMember
    open var limitsOn:Boolean? = null

    @DataMember
    open var region:String? = null

    @DataMember
    open var trialsOpen:Boolean? = null

    @DataMember
    open var waitlistOpen:Boolean? = null

    @DataMember
    open var onWaitlist:Boolean? = null

    @DataMember
    open var refusal:String? = null
}

open class GetAccountUsageBillingResponse : ResponseBase()
{
    open var item:UsageBillingDto? = null
}

open class GetAccountCurrentMonthCostsResponse : ResponseBase()
{
    open var item:CurrentMonthCostsDto? = null
}

@DataContract
open class IdResponse : ResponseBase()
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var warnings:ArrayList<String>? = null
}

open class PromoteEnvironmentResponse : ResponseBase()
{
    open var item:PromotionResultDto? = null
}

open class RepairEnvironmentBuiltInsResponse : ResponseBase()
{
    open var items:ArrayList<BuiltInRepairDto> = ArrayList<BuiltInRepairDto>()
}

open class GetProjectEnvironmentsResponse : ResponseBase()
{
    open var item:ProjectEnvironmentsDto? = null
}

open class GetEnvironmentAdminUrlResponse : ResponseBase()
{
    open var item:EnvironmentAdminUrlDto? = null
}

open class GetProjectResponse : ResponseBase()
{
    open var item:ProjectDto? = null
}

open class GetProjectsResponse : ResponseBase()
{
    open var list:ArrayList<ProjectListItemDto>? = null
}

open class GetAccountRegionsResponse : ResponseBase()
{
    open var items:ArrayList<ProjectRegionDto>? = null
}

@DataContract
open class GetProjectHealthResponse : ResponseBase()
{
    @DataMember
    open var item:ProjectHealthDto? = null
}

open class WaitForProjectActiveResponse : ResponseBase()
{
    open var status:String? = null
    open var isActive:Boolean? = null
    open var waitedSeconds:Int? = null
    open var message:String? = null
}

open class GetProjectTokensResponse : ResponseBase()
{
    open var tokens:ArrayList<TokenMappingDto>? = null
}

open class AdminPortalStructureDto
{
    open var projectId:String? = null
    open var displayName:String? = null
    open var modules:ArrayList<AdminPortalModuleDto> = ArrayList<AdminPortalModuleDto>()
}

open class CreateAiCreditPackCheckoutResponse : ResponseBase()
{
    open var result:AiCreditPackCheckoutDto? = null
}

open class GetProjectAiPlansResponse : ResponseBase()
{
    open var result:ProjectAiPlansDto? = null
}

open class UpdateProjectAiPlansResponse : ResponseBase()
{
    open var planIds:ArrayList<String> = ArrayList<String>()
}

open class GetProjectAiSettingsResponse : ResponseBase()
{
    open var result:ProjectAiSettingsDto? = null
}

open class GetProjectAiUsageResponse : ResponseBase()
{
    open var result:ProjectAiUsageDto? = null
}

@DataContract
open class CheckProjectLanguagesResponse : ResponseBase()
{
    @DataMember
    open var templates:ArrayList<TemplateLanguageGapDto> = ArrayList<TemplateLanguageGapDto>()
}

@DataContract
open class CreateAccountResponse : IdResponse()
{
    @DataMember
    open var token:String? = null

    @DataMember
    open var auth:AuthenticateResponse? = null

    @DataMember
    open var meta:HashMap<String,String>? = null
}

open class AccountTrustedDevicesResponse : ResponseBase()
{
    open var devices:ArrayList<AccountTrustedDeviceDto> = ArrayList<AccountTrustedDeviceDto>()
}

open class AccountTwoFactorResponse : ResponseBase()
{
    open var setupAvailable:Boolean? = null
    open var authenticatorEnabled:Boolean? = null
    open var authenticatorEnabledAtUtc:Date? = null
    open var teamRequiresAuthenticatorApp:Boolean? = null
}

open class AccountAuthenticatorSetupResponse : ResponseBase()
{
    open var secret:String? = null
    open var setupLink:String? = null
    open var expiresAtUtc:Date? = null
}

open class AccountTeamTwoFactorResponse : ResponseBase()
{
    open var requireAuthenticatorApp:Boolean? = null
    open var setupAvailable:Boolean? = null
    open var members:ArrayList<AccountTeamTwoFactorMemberDto> = ArrayList<AccountTeamTwoFactorMemberDto>()
}

open class GetAccountCollaboratorsResponse : ResponseBase()
{
    open var list:PaginatedResponse<AuthDto>? = null
}

open class GetTeamMemberResponse : ResponseBase()
{
    open var item:TeamMemberDetailsDto? = null
}

open class GetAccountPasswordPolicyResponse : ResponseBase()
{
    open var policy:AccountPasswordPolicyDto? = null
}

open class GetAccountTeamPoliciesResponse : ResponseBase()
{
    open var policies:ArrayList<PolicyItemDto>? = null
}

open class GetAccountTeamRolesResponse : ResponseBase()
{
    open var roles:ArrayList<AccountTeamRoleDto>? = null
}

open class GetAccountTeamInvitationsResponse : ResponseBase()
{
    open var items:ArrayList<TeamInvitationDto> = ArrayList<TeamInvitationDto>()
}

@DataContract
open class CreateDashboardApiTokenResponse : ResponseBase()
{
    @DataMember
    open var accessToken:String? = null

    @DataMember
    open var expiresAt:Date? = null
}

open class AccountPasskeyOkResponse : ResponseBase()
{
}

open class AccountPasskeyVerificationTokenResponse : ResponseBase()
{
    open var verificationToken:String? = null
}

open class AccountPasskeyCeremonyOptionsResponse : ResponseBase()
{
    open var ceremonyId:String? = null
    open var optionsJson:String? = null
}

open class AccountPasskeyAuthTokensResponse : ResponseBase()
{
    open var accessToken:String? = null
    open var refreshToken:String? = null
    open var expiresInSeconds:Int? = null
    open var recoveryCodes:ArrayList<String>? = null
}

open class AccountPasskeyListResponse : ResponseBase()
{
    open var passkeys:ArrayList<AccountPasskeyListItemDto> = ArrayList<AccountPasskeyListItemDto>()
}

open class AccountPasskeyEnrollmentResponse : ResponseBase()
{
    open var recoveryCodes:ArrayList<String>? = null
}

@DataContract
open class OnboardingEmailsResponse : ResponseBase()
{
    @DataMember
    open var stopped:Boolean? = null
}

open class MyEmailPreferencesResponse : ResponseBase()
{
    open var item:AccountEmailPreferencesDto? = null
}

open class GetMyAccountUserProfileResponse : ResponseBase()
{
    open var item:AuthDto? = null
}

@DataContract
open class CreateAiServiceUserResponse : ResponseBase()
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var keyId:String? = null

    @DataMember
    open var key:String? = null
}

@DataContract
open class ListAiServiceUsersResponse : ResponseBase()
{
    @DataMember
    open var items:ArrayList<AiServiceUserDto> = ArrayList<AiServiceUserDto>()
}

@DataContract
open class RotateAiServiceUserKeyResponse : ResponseBase()
{
    @DataMember
    open var keyId:String? = null

    @DataMember
    open var key:String? = null
}

open class ImportUsersResponse : ResponseBase()
{
    open var result:UsersImportDto? = null
}

open class RepairLoginProjectIdsResponse : ResponseBase()
{
    open var result:LoginProjectRepairDto? = null
}

open class IssueServiceUserApiKeyResponse
{
    open var id:Int? = null
    open var name:String? = null
    open var key:String? = null
    open var environment:String? = null
    open var responseStatus:CodeMashResponseStatus? = null
}

open class ListServiceUserApiKeysResponse
{
    open var keys:ArrayList<ServiceUserApiKeyDto> = ArrayList<ServiceUserApiKeyDto>()
    open var responseStatus:CodeMashResponseStatus? = null
}

open class GetMembershipTriggerResponse : GetTriggerResponse()
{
    open var trigger:MembershipTriggerDto? = null
}

@DataContract
open class GetMembershipTriggersResponse : GetTriggersResponse()
{
    @DataMember
    open var list:PaginatedResponse<MembershipTriggerProjectionList>? = null
}

open class GetMembershipTriggerEventValuesResponse : ResponseBase()
{
    open var result:MembershipTriggerEventsDto? = null
}

open class GetRoleResponse : ResponseBase()
{
    open var role:RoleItemDto? = null
}

open class GetRolesResponse : ResponseBase()
{
    open var roles:ArrayList<RoleListProjectionDto> = ArrayList<RoleListProjectionDto>()
}

open class GetPolicyResponse : ResponseBase()
{
    open var policy:PolicyItemDto? = null
}

open class GetPoliciesResponse : ResponseBase()
{
    open var policies:ArrayList<PolicyItemDto> = ArrayList<PolicyItemDto>()
}

open class GetPasskeySettingsResponse : ResponseBase()
{
    open var result:PasskeySettingsDto? = null
}

open class GetMembershipIntegrationResponse : ResponseBase()
{
    open var item:MembershipIntegrationDto? = null
}

open class GetMembershipIntegrationsResponse : ResponseBase()
{
    open var list:PaginatedResponse<MembershipIntegrationListProjection>? = null
}

open class GetExecutionIdentitiesResponse : ResponseBase()
{
    open var identities:ArrayList<ExecutionIdentityDto> = ArrayList<ExecutionIdentityDto>()
}

open class GetAuthorizationSettingsResponse : ResponseBase()
{
    open var result:MembershipAuthorizationViewDto? = null
}

open class GetMembershipEmailBindingsResponse : ResponseBase()
{
    open var result:MembershipEmailBindingsDto? = null
}

open class UpdatePasswordComplexityResponse : ResponseBase()
{
    open var result:Boolean? = null
}

open class GetAuthenticationSettingsResponse : ResponseBase()
{
    open var result:MembershipAuthenticationViewDto? = null
}

open class GetSchemaTriggerResponse : GetTriggerResponse()
{
    open var trigger:SchemaTriggerDto? = null
}

open class GetSchemaTriggersResponse : GetTriggersResponse()
{
    open var list:PaginatedResponse<SchemaTriggerProjectionList>? = null
}

open class GetDatabaseTaxonomyResponse : ResponseBase()
{
    open var item:TaxonomyDto? = null
}

open class GetDatabaseTaxonomiesResponse : ResponseBase()
{
    open var list:PaginatedResponse<TaxonomyListProjection>? = null
}

open class GetDatabaseTaxonomyTreeResponse : ResponseBase()
{
    open var tree:ArrayList<TaxonomyTreeDto>? = null
}

open class GetDatabaseTaxonomyTermResponse : ResponseBase()
{
    open var item:TermDto? = null
}

open class GetDatabaseMergedTermTreeResponse : ResponseBase()
{
    open var tree:ArrayList<TermTreeDto>? = null
}

open class GetDatabaseTaxonomyTermTreeResponse : ResponseBase()
{
    open var tree:ArrayList<TermTreeDto>? = null
}

@DataContract
open class ApplyDatabaseSchemaBundleResponse : ResponseBase(), IAiPartialResult
{
    @DataMember
    open var tier:String? = null

    @DataMember
    open var taxonomies:ArrayList<AppliedTaxonomyDto> = ArrayList<AppliedTaxonomyDto>()

    @DataMember
    open var collections:ArrayList<AppliedCollectionDto> = ArrayList<AppliedCollectionDto>()

    @DataMember
    open var decisions:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var errors:ArrayList<String> = ArrayList<String>()
}

open class EndUserOwnRecordsReportResponse : ResponseBase()
{
    open var result:EndUserOwnRecordsReportDto? = null
}

open class GetDatabaseSchemaResponse : ResponseBase()
{
    open var item:SchemaDto? = null
}

open class GetDatabaseSchemasResponse : ResponseBase()
{
    open var list:PaginatedResponse<SchemaListProjection>? = null
}

open class GetDatabaseSchemaDraftResponse : ResponseBase()
{
    open var item:SchemaDraftDto? = null
}

open class GetDatabaseSchemaIndexStatusResponse : ResponseBase()
{
    open var status:SchemaIndexStatusDto? = null
}

open class GetDatabaseSchemaListSettingsResponse : ResponseBase()
{
    open var settings:SchemaListSettingsDto? = null
}

open class GetDatabaseSchemaVersionDiffResponse : ResponseBase()
{
    open var item:SchemaDiffDto? = null
}

open class GetDatabaseSchemaVersionsResponse : ResponseBase()
{
    open var items:ArrayList<SchemaVersionSummaryDto>? = null
}

open class AggregateRecordsResponse : ResponseBase()
{
    open var result:ArrayList<Object>? = null
}

open class CountRecordsResponse : ResponseBase()
{
    open var count:Long? = null
}

open class DistinctRecordValuesResponse : ResponseBase()
{
    open var values:ArrayList<Object>? = null
}

open class ExecuteRecordsAggregateResponse : ResponseBase()
{
    open var result:ArrayList<Object>? = null
}

open class FindRecordsResponse : ResponseBase()
{
    open var list:PaginatedResponse<Object>? = null
}

open class FindOneRecordResponse : ResponseBase()
{
    open var result:Object? = null
}

open class GetCollectionIndexesResponse : ResponseBase()
{
    open var indexes:ArrayList<CollectionIndexDto>? = null
}

@DataContract
open class SeedCollectionRecordsResponse : ResponseBase()
{
    @DataMember
    open var result:SeedCollectionRecordsResultDto? = null
}

open class GetDatabaseIntegrationResponse : ResponseBase()
{
    open var item:DatabaseIntegrationDto? = null
}

open class GetDatabaseIntegrationsResponse : ResponseBase()
{
    open var defaultIntegrationId:String? = null
    open var list:PaginatedResponse<DatabaseIntegrationListProjection>? = null
}

open class GetAllowedFlexTiersResponse : ResponseBase()
{
    open var tiers:ArrayList<FlexTierDto>? = null
}

open class GetNetworkAddressesResponse : ResponseBase()
{
    open var regions:ArrayList<NetworkAddressesDto>? = null
}

@DataContract
open class TestDatabaseIntegrationResponse : ResponseBase()
{
    @DataMember
    open var items:IReadOnlyList<IntegrationTestResultItemDto>? = null
}

open class GetDatabaseAggregateResponse : ResponseBase()
{
    open var item:MongoDbAggregateDto? = null
}

open class GetDatabaseAggregatesResponse : ResponseBase()
{
    open var list:PaginatedResponse<MongoDbAggregateListProjection>? = null
}

open class TestDatabaseAggregateResponse : ResponseBase()
{
    open var result:ArrayList<Object>? = null
}

open class GetFilesTriggerResponse : GetTriggerResponse()
{
    open var trigger:FilesTriggerDto? = null
}

open class GetFilesTriggersResponse : GetTriggersResponse()
{
    open var list:PaginatedResponse<FilesTriggerProjectionList>? = null
}

open class GetFilesIntegrationResponse : ResponseBase()
{
    open var item:FilesIntegrationDto? = null
}

open class GetFilesIntegrationsResponse : ResponseBase()
{
    open var defaultIntegrationId:String? = null
    open var list:PaginatedResponse<FilesIntegrationListProjection>? = null
    open var availableProviders:ArrayList<FileProvider> = ArrayList<FileProvider>()
}

open class GetIntegrationSecretsResponse : ResponseBase()
{
    open var result:ArrayList<IntegrationSecretDto> = ArrayList<IntegrationSecretDto>()
}

open class GetKeylessIntegrationSetupResponse : ResponseBase()
{
    open var integrationId:String? = null
    open var env:String? = null
    open var module:String? = null
    open var cloud:String? = null
    open var issuer:String? = null
    open var available:Boolean? = null
    open var unavailableReason:String? = null
    open var subject:String? = null
    open var audience:String? = null
    open var script:String? = null
    open var templates:ArrayList<KeylessIntegrationSetupTemplate>? = null
}

@DataContract
open class TestFilesIntegrationResponse : ResponseBase()
{
    @DataMember
    open var items:IReadOnlyList<IntegrationTestResultItemDto>? = null
}

open class GetFileByIdResponse : ResponseBase()
{
    open var file:FileResourceRefDto? = null
    open var isPublic:Boolean? = null
    open var publicUrl:String? = null
}

open class GetFileCopiesResponse : ResponseBase()
{
    open var copies:ArrayList<FileCopyDto> = ArrayList<FileCopyDto>()
}

open class GetNotificationModuleDisableDependenciesResponse : ResponseBase()
{
    open var dependencies:NotificationModuleDisableDependenciesDto? = null
}

@DataContract
open class TestEmailValidationIntegrationResponse : ResponseBase()
{
    @DataMember
    open var items:ArrayList<TestEmailValidationItemDto> = ArrayList<TestEmailValidationItemDto>()
}

open class GetEmailTemplateResponse : ResponseBase()
{
    open var item:EmailTemplateDto? = null
}

open class GetEmailTemplatesResponse : ResponseBase()
{
    open var list:PaginatedResponse<EmailTemplateListProjection>? = null
}

open class GetHtmlFromMjmlResponse : ResponseBase()
{
    open var variables:ArrayList<String>? = null
    open var htmlFromMjmlResponse:HtmlFromMjmlResponse? = null
}

open class GetSystemEmailTemplateResponse : ResponseBase()
{
    open var item:SystemEmailTemplateDto? = null
}

open class GetSystemEmailTemplatesResponse : ResponseBase()
{
    open var list:PaginatedResponse<SystemEmailTemplateListProjection>? = null
}

open class GetEmailTemplateAvailableTokensResponse : ResponseBase()
{
    open var tokens:HashMap<String,ArrayList<String>>? = null
}

open class GetEmailSignatureResponse : ResponseBase()
{
    open var item:EmailSignatureDto? = null
}

open class GetEmailSignaturesResponse : ResponseBase()
{
    open var list:PaginatedResponse<ListItemWithTranslationsProjection>? = null
}

open class GetEmailSettingsResponse : ResponseBase()
{
    open var settings:EmailSettings? = null
    open var systemTags:ArrayList<GroupDefinitionDto>? = null
}

@DataContract
open class CheckEmailIntegrationDomainHealthResponse : ResponseBase()
{
    @DataMember
    open var domain:String? = null

    @DataMember
    open var items:IReadOnlyList<DomainHealthRecordItemDto>? = null
}

open class GetEmailIntegrationResponse : ResponseBase()
{
    open var item:EmailIntegrationDto? = null
}

open class GetEmailIntegrationsResponse : ResponseBase()
{
    open var defaultIntegrationId:String? = null
    open var list:PaginatedResponse<EmailIntegrationListProjection>? = null
}

@DataContract
open class TestEmailIntegrationResponse : ResponseBase()
{
    @DataMember
    open var items:IReadOnlyList<IntegrationTestResultItemDto>? = null

    @DataMember
    open var campaignId:String? = null
}

open class GetEmailFooterResponse : ResponseBase()
{
    open var item:EmailFooterDto? = null
}

open class GetEmailFootersResponse : ResponseBase()
{
    open var list:PaginatedResponse<ListItemWithTranslationsProjection>? = null
}

open class GetEmailPreferencesByLinkResponse : ResponseBase()
{
    open var item:EmailLinkPreferencesDto? = null
}

@DataContract
open class RecordEmailClicksResponse : ResponseBase()
{
    @DataMember
    open var recorded:Int? = null

    @DataMember
    open var duplicates:Int? = null

    @DataMember
    open var flagged:Int? = null

    @DataMember
    open var rejected:Int? = null

    @DataMember
    open var clicks:ArrayList<EmailClickResultDto>? = null
}

open class GetSmsTemplateResponse : ResponseBase()
{
    open var item:SmsTemplateDto? = null
}

open class GetSmsTemplatesResponse : ResponseBase()
{
    open var list:PaginatedResponse<SmsTemplateListProjection>? = null
}

open class GetSmsMessageContentTokensResponse : ResponseBase()
{
    open var tokens:HashMap<String,ArrayList<String>>? = null
}

open class RenderSmsTextResponse : ResponseBase()
{
    open var variables:ArrayList<String>? = null
    open var text:String? = null
}

open class GetSmsSettingsResponse : ResponseBase()
{
    open var settings:SmsSettings? = null
}

open class GetSmsIntegrationResponse : ResponseBase()
{
    open var item:SmsIntegrationDto? = null
}

open class GetSmsIntegrationsResponse : ResponseBase()
{
    open var defaultIntegrationId:String? = null
    open var list:PaginatedResponse<SmsIntegrationListProjection>? = null
}

@DataContract
open class TestSmsIntegrationResponse : ResponseBase()
{
    @DataMember
    open var items:IReadOnlyList<IntegrationTestResultItemDto>? = null
}

@DataContract
open class WorkflowResponse : ResponseBase()
{
    @DataMember
    open var workflow:WorkflowDto? = null
}

@DataContract
open class WorkflowVersionsResponse : ResponseBase()
{
    @DataMember
    open var items:ArrayList<WorkflowVersionSummaryDto>? = null
}

@DataContract
open class WorkflowVersionDiffResponse : ResponseBase()
{
    @DataMember
    open var diff:WorkflowVersionDiffDto? = null
}

@DataContract
open class ValidateCodeWorkflowResponse : ResponseBase()
{
    @DataMember
    open var isValid:Boolean? = null

    @DataMember
    open var errors:ArrayList<WorkflowValidationIssueDto> = ArrayList<WorkflowValidationIssueDto>()

    @DataMember
    open var warnings:ArrayList<WorkflowValidationIssueDto> = ArrayList<WorkflowValidationIssueDto>()

    @DataMember
    open var ports:WorkflowPortsDto? = null
}

@DataContract
open class WorkflowsResponse : ResponseBase()
{
    @DataMember
    open var list:PaginatedResponse<WorkflowListProjection>? = null
}

@DataContract
open class WorkflowSchemaResponse : ResponseBase()
{
    @DataMember
    open var schema:WorkflowSchemaDto? = null
}

open class GetMarketplaceListingResponse : ResponseBase()
{
    open var listing:MarketplaceListingDto? = null
}

open class GetMarketplaceTokensResponse : ResponseBase()
{
    open var tokens:ArrayList<String>? = null
}

open class GetMarketplaceListingsResponse : ResponseBase()
{
    open var list:PaginatedResponse<MarketplaceListingProjection>? = null
}

@DataContract
open class GetMarketplaceListingToolsResponse : ResponseBase()
{
    @DataMember
    open var tools:IReadOnlyList<MarketplaceDiscoveryToolDto>? = null

    @DataMember
    open var total:Int? = null

    @DataMember
    open var hasMore:Boolean? = null
}

@DataContract
open class GetMarketplaceIntegrationAccessResponse : ResponseBase()
{
    @DataMember
    open var roles:IReadOnlyList<MarketplaceAccessRoleDto>? = null

    @DataMember
    open var packages:IReadOnlyList<MarketplaceAccessPackageDto>? = null

    @DataMember
    open var tools:IReadOnlyList<MarketplaceAccessToolDto>? = null

    @DataMember
    open var functions:IReadOnlyList<MarketplaceAccessFunctionDto>? = null

    @DataMember
    open var canManage:Boolean? = null
}

@DataContract
open class SaveMarketplaceIntegrationCustomAccessResponse : ResponseBase()
{
    @DataMember
    open var policyId:String? = null

    @DataMember
    open var created:Boolean? = null

    @DataMember
    open var usedByRoles:Int? = null
}

open class GetMarketplaceIntegrationResponse : ResponseBase()
{
    open var integration:MarketplaceIntegrationDto? = null
}

open class GetMarketplaceIntegrationsResponse : ResponseBase()
{
    open var list:PaginatedResponse<MarketplaceIntegrationListProjection>? = null
}

open class GetMarketplaceIntegrationToolsResponse : ResponseBase()
{
    open var tools:IReadOnlyList<MarketplaceMcpToolDto>? = null
    open var listedAt:Date? = null
    open var catalogHash:String? = null
    open var truncated:Boolean? = null
}

open class StartMarketplaceIntegrationSignInResponse : ResponseBase()
{
    open var authorizeUrl:String? = null
    open var redirectUrl:String? = null
    open var expiresAt:Date? = null
}

open class SignOutMarketplaceIntegrationResponse : ResponseBase()
{
    open var wasSignedIn:Boolean? = null
    open var revoke:String? = null
}

open class EmptyMarketplaceSecretsResponse : ResponseBase()
{
}

open class RevealMarketplaceIntegrationSecretsResponse : ResponseBase()
{
    open var secrets:IReadOnlyDictionary<String, String>? = null
}

@DataContract
open class TestMarketplaceIntegrationResponse : ResponseBase()
{
    @DataMember
    open var items:IReadOnlyList<IntegrationTestResultItemDto>? = null

    @DataMember
    open var steps:IReadOnlyList<MarketplaceValidationStepResultDto>? = null

    @DataMember
    open var accessChanges:MarketplaceAccessChangesDto? = null
}

open class SetMarketplaceIntegrationTokenMappingsResponse : ResponseBase()
{
}

open class GetMarketplaceFunctionResponse : ResponseBase()
{
    open var function:MarketplaceFunctionDto? = null
}

open class GetMarketplaceFunctionsResponse : ResponseBase()
{
    open var list:PaginatedResponse<MarketplaceFunctionProjection>? = null
}

@DataContract
open class GetMarketplaceFunctionCatalogResponse : ResponseBase()
{
    @DataMember
    open var functions:IReadOnlyList<MarketplaceFunctionDefinitionDto>? = null

    @DataMember
    open var hasMore:Boolean? = null
}

open class GetMarketplaceFunctionRunsResponse : ResponseBase()
{
    open var runs:ArrayList<MarketplaceFunctionRunDto> = ArrayList<MarketplaceFunctionRunDto>()
}

open class PreviewMarketplaceFunctionDocumentResponse : ResponseBase()
{
    open var pdf:String? = null
    open var pages:Int? = null
    open var fileName:String? = null
    open var folder:String? = null
    open var notSavedBecause:String? = null
}

@DataContract
open class GetMarketplaceCategoriesResponse : ResponseBase()
{
    @DataMember
    open var totalListings:Int? = null

    @DataMember
    open var categories:IReadOnlyList<MarketplaceDiscoveryCategoryDto>? = null
}

@DataContract
open class DiscoverMarketplaceResponse : ResponseBase()
{
    @DataMember
    open var ready:IReadOnlyList<MarketplaceDiscoveryItemDto>? = null

    @DataMember
    open var onConnection:IReadOnlyList<MarketplaceDiscoveryItemDto>? = null

    @DataMember
    open var notConnected:IReadOnlyList<MarketplaceDiscoveryItemDto>? = null

    @DataMember
    open var hasMore:Boolean? = null

    @DataMember
    open var startingAfter:String? = null
}

open class GetCodeIntegrationResponse : ResponseBase()
{
    open var item:CodeIntegrationDto? = null
}

open class GetCodeIntegrationsResponse : ResponseBase()
{
    open var list:PaginatedResponse<CodeIntegrationListProjection>? = null
}

@DataContract
open class TestCodeIntegrationResponse : ResponseBase()
{
    @DataMember
    open var items:IReadOnlyList<IntegrationTestResultItemDto>? = null
}

open class GetCodeFunctionsResponse : ResponseBase()
{
    open var list:PaginatedResponse<CodeFunctionDescriptorDto>? = null
}

open class GetCodeFunctionEventSampleResponse : ResponseBase()
{
    open var sample:CodeFunctionEventDto? = null
}

open class GetCodeFunctionQualifiersResponse : ResponseBase()
{
    open var qualifiers:IReadOnlyList<CodeFunctionQualifierDto>? = null
}

open class GetCodeFunctionRunsResponse : ResponseBase()
{
    open var runs:ArrayList<CodeFunctionRunDto> = ArrayList<CodeFunctionRunDto>()
}

open class InvokeCodeFunctionResponse : ResponseBase()
{
    open var statusCode:Int? = null
    open var output:Object? = null
    open var durationMs:Long? = null
    open var requestId:String? = null
    open var logs:String? = null
}

open class InvokeMarketplaceFunctionResponse : ResponseBase()
{
    open var isSuccess:Boolean? = null
    open var output:Object? = null
    open var vendorRequestId:String? = null
}

@DataContract
open class InvokeCodeWorkflowResponse : ResponseBase()
{
    @DataMember
    open var runId:String? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var output:Object? = null

    @DataMember
    open var durationMs:Long? = null

    @DataMember
    open var error:WorkflowRunErrorDto? = null

    @DataMember
    open var run:WorkflowRunDto? = null
}

@DataContract
open class WorkflowRunsResponse : ResponseBase()
{
    @DataMember
    open var list:PaginatedResponse<WorkflowRunListProjection>? = null
}

@DataContract
open class WorkflowRunResponse : ResponseBase()
{
    @DataMember
    open var run:WorkflowRunDto? = null
}

@DataContract
open class CodeWorkflowResumeLinkResponse : ResponseBase()
{
    @DataMember
    open var runId:String? = null

    @DataMember
    open var workflowId:String? = null

    @DataMember
    open var workflowName:String? = null

    @DataMember
    open var stepId:String? = null

    @DataMember
    open var stepName:String? = null

    @DataMember
    open var mode:String? = null

    @DataMember
    open var decision:String? = null

    @DataMember
    open var key:String? = null

    @DataMember
    open var assigneeUserId:String? = null

    @DataMember
    open var expiresAt:Date? = null
}

@DataContract
open class WorkflowRunLogsResponse : ResponseBase()
{
    @DataMember
    open var list:PaginatedResponse<TenantLogEntryDto>? = null
}

open class GetPushTemplateResponse : ResponseBase()
{
    open var item:PushTemplateDto? = null
}

open class GetPushTemplatesResponse : ResponseBase()
{
    open var list:PaginatedResponse<PushTemplateListProjection>? = null
}

open class GetPushMessageContentTokensResponse : ResponseBase()
{
    open var tokens:HashMap<String,ArrayList<String>>? = null
}

open class RenderPushResponse : ResponseBase()
{
    open var variables:ArrayList<String>? = null
    open var title:String? = null
    open var body:String? = null
    open var subtitle:String? = null
}

open class GetPushSettingsResponse : ResponseBase()
{
    open var settings:PushSettings? = null
}

open class GetPushIntegrationResponse : ResponseBase()
{
    open var item:PushIntegrationDto? = null
}

open class GetPushIntegrationsResponse : ResponseBase()
{
    open var defaultIntegrationId:String? = null
    open var list:PaginatedResponse<PushIntegrationListProjection>? = null
}

open class GetPushDeviceResponse : ResponseBase()
{
    open var item:PushDeviceDto? = null
    open var userId:String? = null
}

open class GetPushDevicesResponse : ResponseBase()
{
    open var list:PaginatedResponse<PushDeviceListProjection>? = null
    open var teamDevices:ArrayList<TeamPushDeviceListProjection> = ArrayList<TeamPushDeviceListProjection>()
}

open class GetNotificationInboxResponse : ResponseBase()
{
    open var list:PaginatedResponse<InAppNotificationDto>? = null
}

open class GetUnreadCountResponse : ResponseBase()
{
    open var count:Long? = null
}

open class MarkNotificationReadResponse : ResponseBase()
{
}

open class MarkAllNotificationsReadResponse : ResponseBase()
{
}

open class GetPaymentsWebhookLogResponse : ResponseBase()
{
    open var list:IReadOnlyList<PaymentsWebhookLogEntry>? = null
}

open class GetPaymentsWebhookRunsResponse : ResponseBase()
{
    open var list:PaginatedResponse<PaymentsWebhookRunDto>? = null
}

open class GetPaymentsWebhookRunResponse : ResponseBase()
{
    open var item:PaymentsWebhookRunDetailsDto? = null
}

open class GetPaymentsTriggerResponse : GetTriggerResponse()
{
    open var trigger:PaymentTriggerDto? = null
}

open class GetPaymentsTriggersResponse : GetTriggersResponse()
{
    open var list:PaginatedResponse<PaymentTriggerProjectionList>? = null
}

open class GetPaymentsIntegrationResponse : ResponseBase()
{
    open var item:PaymentsIntegrationDto? = null
}

open class GetPaymentsIntegrationsResponse : ResponseBase()
{
    open var list:PaginatedResponse<PaymentsIntegrationListProjection>? = null
}

@DataContract
open class TestPaymentsIntegrationResponse : ResponseBase()
{
    @DataMember
    open var items:IReadOnlyList<IntegrationTestResultItemDto>? = null
}

@DataContract
open class StartPaymentsIntegrationTestPaymentResponse : ResponseBase()
{
    @DataMember
    open var payUrl:String? = null

    @DataMember
    open var reference:String? = null

    @DataMember
    open var amountMinor:Long? = null

    @DataMember
    open var currency:String? = null
}

open class GetQuickConnectProvidersResponse : ResponseBase()
{
    open var providers:ArrayList<QuickConnectProviderDto> = ArrayList<QuickConnectProviderDto>()
}

open class StartIntegrationConnectResponse : ResponseBase()
{
    open var authorizeUrl:String? = null
    open var connectId:String? = null
    open var redirectUrl:String? = null
    open var expiresAt:Date? = null
}

open class GetIntegrationConnectTargetsResponse : ResponseBase()
{
    open var connectId:String? = null
    open var module:String? = null
    open var provider:String? = null
    open var integrationName:String? = null
    open var accountName:String? = null
    open var targets:ArrayList<QuickConnectTargetDto> = ArrayList<QuickConnectTargetDto>()
}

open class DisconnectPaymentsIntegrationConnectResponse : ResponseBase()
{
    open var wasConnected:Boolean? = null
    open var providerAnswered:Boolean? = null
}

open class GetLoggingIntegrationResponse : ResponseBase()
{
    open var item:LoggingIntegrationDto? = null
}

open class GetLoggingIntegrationsResponse : ResponseBase()
{
    open var list:PaginatedResponse<LoggingIntegrationListProjection>? = null
}

@DataContract
open class TestLoggingIntegrationResponse : ResponseBase()
{
    @DataMember
    open var items:IReadOnlyList<IntegrationTestResultItemDto>? = null
}

open class CleanLogsResponse : ResponseBase()
{
}

open class GetLogsByCorrelationIdResponse : ResponseBase()
{
    open var items:IReadOnlyList<TenantLogEntryDto>? = null
}

open class GetLogResponse : ResponseBase()
{
    open var item:TenantLogEntryDto? = null
}

open class GetLogsResponse : ResponseBase()
{
    open var list:PaginatedResponse<TenantLogEntryDto>? = null
}

open class GetLogSettingsResponse : ResponseBase()
{
    open var skipCloudDashboardLogs:Boolean? = null
    open var skipHttpBodyMeta:Boolean? = null
    open var aiChatLoggingEnabled:Boolean? = null
    open var hasNorbixLogging:Boolean? = null
    open var env:String? = null
    open var lastEntryAtUtc:Date? = null
    open var lastStoredAtUtc:Date? = null
    open var storageWarning:String? = null
}

open class SaveLogSettingsResponse : ResponseBase()
{
}

open class GetAgentOnboardingResponse : ResponseBase()
{
    open var prompt:String? = null
    open var hubUrl:String? = null
    open var apiUrl:String? = null
    open var mcpUrl:String? = null
    open var docsUrl:String? = null
    open var installationType:String? = null
    open var snippets:ArrayList<AgentOnboardingSnippet>? = null
}

open class GetAiContextResponse : ResponseBase()
{
    open var version:String? = null
    open var unchanged:Boolean? = null
    open var context:AiProjectContextWireDto? = null
    open var markdown:String? = null
}

open class GetAiToolsResponse : ResponseBase()
{
    open var tools:ArrayList<AiToolManifestItem>? = null
}

open class InvokeAiToolResponse : ResponseBase()
{
    open var result:String? = null
}

open class ScaffoldProjectResponse : ResponseBase()
{
    open var mode:String? = null
    open var env:String? = null
    open var valid:Boolean? = null
    open var plan:ArrayList<ScaffoldStep>? = null
    open var defaults:ArrayList<String>? = null
    open var issues:ArrayList<ScaffoldIssue>? = null
    open var report:ScaffoldApplyReport? = null
}

open class ValidateSchemaResponse : ResponseBase()
{
    open var valid:Boolean? = null
    open var issues:ArrayList<ScaffoldIssue>? = null
    open var collections:ArrayList<String>? = null
    open var warnings:ArrayList<ScaffoldIssue>? = null
}

open class RenderTemplatePreviewResponse : ResponseBase()
{
    open var preview:TemplatePreview? = null
}

open class GetProjectBriefResponse : ResponseBase()
{
    open var projectId:String? = null
    open var snapshot:ProjectBriefSnapshotWireDto? = null
    open var events:ArrayList<ProjectBriefEventWireDto>? = null
    open var lastSeq:Long? = null
}

open class GetAiSkillPackResponse : ResponseBase()
{
    open var version:String? = null
    open var skills:ArrayList<AiSkillDto> = ArrayList<AiSkillDto>()
    open var namingRule:String? = null
    open var reportIssueRule:String? = null
}

open class GetAppTemplatesResponse : ResponseBase()
{
    open var templates:ArrayList<AppTemplateCardDto> = ArrayList<AppTemplateCardDto>()
}

open class GetAppTemplateResponse : ResponseBase()
{
    open var template:AppTemplateCardDto? = null
    open var guide:String? = null
    open var collectionSpecs:ArrayList<AppTemplateCollectionSpecDto> = ArrayList<AppTemplateCollectionSpecDto>()
}

open class SearchSchemaTemplatesResponse : ResponseBase()
{
    open var total:Int? = null
    open var templates:ArrayList<SchemaTemplateCardDto> = ArrayList<SchemaTemplateCardDto>()
}

open class GetEntityGraphResponse : ResponseBase()
{
    open var capped:Boolean? = null
    open var unknown:ArrayList<String> = ArrayList<String>()
    open var entities:ArrayList<EntityGraphEntityDto> = ArrayList<EntityGraphEntityDto>()
}

open class GetAiTriggersResponse : GetTriggersResponse()
{
    open var list:PaginatedResponse<AiTriggerProjectionList>? = null
}

open class GetAiTriggerResponse : GetTriggerResponse()
{
    open var trigger:AiTriggerDto? = null
}

open class AuthDeviceStartResponse : ResponseBase()
{
    open var deviceCode:String? = null
    open var userCode:String? = null
    open var verificationUri:String? = null
    open var verificationUriComplete:String? = null
    open var signInText:String? = null
    open var expiresIn:Int? = null
    open var interval:Int? = null
}

open class AuthDeviceTokenResponse : ResponseBase()
{
    open var error:String? = null
    open var errorDescription:String? = null
    open var errorCode:String? = null
    open var reason:String? = null
    open var bearerToken:String? = null
    open var refreshToken:String? = null
    open var expiresIn:Int? = null
    open var clientId:String? = null
    open var userId:String? = null
    open var userName:String? = null
    open var displayName:String? = null
    open var accountId:String? = null
    open var projectId:String? = null
}

open class AuthDeviceConsentResponse : ResponseBase()
{
    open var clientName:String? = null
    open var deviceName:String? = null
    open var userCode:String? = null
    open var projectId:String? = null
    open var accountRoles:ArrayList<AiRoleDto> = ArrayList<AiRoleDto>()
    open var projects:ArrayList<AiProjectRolesDto> = ArrayList<AiProjectRolesDto>()
}

open class AuthDeviceConsentDecisionResponse : ResponseBase()
{
}

open class OAuthConsentResponse : ResponseBase()
{
    open var clientName:String? = null
    open var redirectHost:String? = null
    open var clientHost:String? = null
    open var redirectIsLoopback:Boolean? = null
    open var consentTicket:String? = null
    open var accountRoles:ArrayList<AiRoleDto> = ArrayList<AiRoleDto>()
    open var projects:ArrayList<AiProjectRolesDto> = ArrayList<AiProjectRolesDto>()
}

open class OAuthConsentDecisionResponse : ResponseBase()
{
    open var redirectUrl:String? = null
}

open class GetEmbeddingIntegrationResponse : ResponseBase()
{
    open var item:EmbeddingIntegrationDto? = null
}

open class GetEmbeddingIntegrationsResponse : ResponseBase()
{
    open var list:PaginatedResponse<EmbeddingIntegrationListProjection>? = null
}

@DataContract
open class TestEmbeddingIntegrationResponse : ResponseBase()
{
    @DataMember
    open var dimension:Int? = null

    @DataMember
    open var latencyMs:Long? = null

    @DataMember
    open var totalTokens:Int? = null
}

open class GetLlmIntegrationResponse : ResponseBase()
{
    open var item:LlmIntegrationDto? = null
}

open class GetLlmIntegrationsResponse : ResponseBase()
{
    open var defaultIntegrationId:String? = null
    open var list:PaginatedResponse<LlmIntegrationListProjection>? = null
}

open class GetLlmModelSuggestionsResponse : ResponseBase()
{
    open var items:ArrayList<LlmModelSuggestionDto> = ArrayList<LlmModelSuggestionDto>()
}

@DataContract
open class TestLlmIntegrationResponse : ResponseBase()
{
    @DataMember
    open var items:IReadOnlyList<IntegrationTestResultItemDto>? = null
}

open class GetMcpIntegrationResponse : ResponseBase()
{
    open var item:McpIntegrationDto? = null
}

open class GetMcpIntegrationsResponse : ResponseBase()
{
    open var defaultIntegrationId:String? = null
    open var list:PaginatedResponse<McpIntegrationListProjection>? = null
}

open class GetWebhookIntegrationResponse : ResponseBase()
{
    open var item:WebhookIntegrationDto? = null
}

open class RevealWebhookIntegrationSecretResponse : ResponseBase()
{
    open var signingSecret:String? = null
}

open class RotateWebhookIntegrationSecretResponse : ResponseBase()
{
    open var signingSecret:String? = null
}

open class HttpResult
{
    open var responseText:String? = null
    open var responseStream:InputStream? = null
    open var fileInfo:FileInfo? = null
    open var virtualFile:IVirtualFile? = null
    open var contentType:String? = null
    open var headers:HashMap<String,String>? = null
    open var cookies:ArrayList<Cookie>? = null
    open var eTag:String? = null
    open var age:TimeSpan? = null
    open var maxAge:TimeSpan? = null
    open var expires:Date? = null
    open var lastModified:Date? = null
    open var cacheControl:CacheControl? = null
    open var resultScope:Func<IDisposable>? = null
    open var allowsPartialResponse:Boolean? = null
    open var options:HashMap<String,String>? = null
    open var status:Int? = null
    open var statusCode:HttpStatusCode? = null
    open var statusDescription:String? = null
    open var response:Object? = null
    open var responseFilter:IContentTypeWriter? = null
    open var requestContext:IRequest? = null
    open var view:String? = null
    open var template:String? = null
    open var paddingLength:Int? = null
    open var isPartialRequest:Boolean? = null
}

open class SaveWebhookDestinationResponse : ResponseBase()
{
    open var destinationId:String? = null
}

open class GetSchedulerTaskResponse : ResponseBase()
{
    open var item:SchedulerTaskDto? = null
}

open class GetSchedulerTasksResponse : ResponseBase()
{
    open var list:PaginatedResponse<SchedulerTaskListProjection>? = null
}

open class GetSchedulerTaskRunsResponse : ResponseBase()
{
    open var logsEnabled:Boolean? = null
    open var storageWarning:String? = null
    open var runs:ArrayList<SchedulerTaskRunDto> = ArrayList<SchedulerTaskRunDto>()
}

open class ResolveResourcesResponse : ResponseBase()
{
    open var resolved:IReadOnlyList<ResolvedResourceEntry>? = null
}

open class GetUserAiPlanResponse : ResponseBase()
{
    open var item:UserAiPlanDto? = null
}

open class GetContactResponse : ResponseBase()
{
    open var item:UserDto? = null
}

open class GetAllContactsResponse : ResponseBase()
{
    open var items:IReadOnlyList<UserDto>? = null
    open var nextCursor:String? = null
}

open class RepairContactRolesResponse : ResponseBase()
{
    open var result:ContactRolesRepairDto? = null
}

open class GetFileResponse : ResponseBase()
{
    open var file:FileResourceRefDto? = null
    open var isPublic:Boolean? = null
    open var publicUrl:String? = null
}

open class GetFolderFilesResponse : ResponseBase()
{
    open var list:PaginatedResponse<FileResourceRefDto>? = null
    open var folders:IList<String>? = null
    open var publicFolders:IList<PublicFolderDto>? = null
}

open class ImportFileFromLinkResponse : ResponseBase()
{
    open var path:String? = null
    open var fileName:String? = null
    open var sizeBytes:Long? = null
    open var contentType:String? = null
    open var verified:Boolean? = null
}

open class RequestFileUploadLinkResponse : ResponseBase()
{
    open var uploadUrl:String? = null
    open var method:String? = null
    open var contentType:String? = null
    open var next:String? = null
}

open class GetCollectionImportResponse : ResponseBase()
{
    open var result:CollectionImportDto? = null
}

open class GetCollectionImportsResponse : ResponseBase()
{
    open var result:PaginatedResponse<CollectionImportDto>? = null
}

open class RequestImportUploadUrlResponse : ResponseBase()
{
    open var result:ImportUploadTargetDto? = null
}

open class AnalyzeImportFileResponse : ResponseBase()
{
    open var result:ImportFileAnalysisDto? = null
}

open class GetEmailCampaignResponse : ResponseBase()
{
    open var item:EmailCampaignDto? = null
}

open class GetEmailCampaignsResponse : ResponseBase()
{
    open var list:PaginatedResponse<EmailCampaignListProjection>? = null
}

open class GetEmailCampaignBatchesResponse : ResponseBase()
{
    open var list:PaginatedResponse<EmailCampaignBatchDto>? = null
}

open class GetEmailCampaignBatchNotificationResponse : ResponseBase()
{
    open var campaignNotification:EmailCampaignBatchNotificationDto? = null
}

open class GetEmailCampaignBatchNotificationsResponse : ResponseBase()
{
    open var batchStatusHistory:ArrayList<BatchStatusChangeEntryDto>? = null
    open var list:PaginatedResponse<EmailCampaignBatchNotificationDto>? = null
}

open class GetEmailCampaignStatisticsResponse : ResponseBase()
{
    open var stats:CampaignStatsDto? = null
}

open class PreviewEmailNotificationResponse : ResponseBase()
{
    open var subject:String? = null
    open var body:String? = null
}

@DataContract
open class RetryFailedEmailNotificationsResponse : ResponseBase()
{
    @DataMember
    open var retryRequestId:String? = null

    @DataMember
    open var selected:Int? = null

    @DataMember
    open var skipped:HashMap<String,Int>? = null

    @DataMember
    open var replayed:Boolean? = null

    @DataMember
    open var warning:String? = null
}

open class GetEmailCampaignMessagesResponse : ResponseBase()
{
    open var list:PaginatedResponse<EmailCampaignBatchNotificationDto>? = null
}

open class GetSmsCampaignResponse : ResponseBase()
{
    open var smsCampaign:SmsCampaignDto? = null
}

open class GetSmsCampaignsResponse : ResponseBase()
{
    open var list:PaginatedResponse<SmsCampaignDto>? = null
}

open class GetSmsCampaignBatchesResponse : ResponseBase()
{
    open var list:PaginatedResponse<SmsCampaignBatchDto>? = null
}

open class GetSmsCampaignBatchNotificationResponse : ResponseBase()
{
    open var campaignNotification:SmsCampaignBatchNotificationDto? = null
}

open class GetSmsCampaignBatchNotificationsResponse : ResponseBase()
{
    open var batchStatusHistory:ArrayList<BatchStatusChangeEntryDto>? = null
    open var list:PaginatedResponse<SmsCampaignBatchNotificationDto>? = null
}

open class GetSmsCampaignStatisticsResponse : ResponseBase()
{
    open var stats:CampaignStatsDto? = null
}

open class PreviewSmsNotificationResponse : ResponseBase()
{
    open var body:String? = null
}

@DataContract
open class RetryFailedSmsNotificationsResponse : ResponseBase()
{
    @DataMember
    open var retryRequestId:String? = null

    @DataMember
    open var selected:Int? = null

    @DataMember
    open var skipped:HashMap<String,Int>? = null

    @DataMember
    open var replayed:Boolean? = null

    @DataMember
    open var warning:String? = null
}

open class GetSmsCampaignMessagesResponse : ResponseBase()
{
    open var list:PaginatedResponse<SmsCampaignBatchNotificationDto>? = null
}

open class GetPushCampaignAudienceCountResponse : ResponseBase()
{
    open var result:PushAudienceCountDto? = null
}

open class GetPushCampaignResponse : ResponseBase()
{
    open var item:PushCampaignDto? = null
}

open class GetPushCampaignsResponse : ResponseBase()
{
    open var list:PaginatedResponse<PushCampaignDto>? = null
}

open class GetPushCampaignBatchesResponse : ResponseBase()
{
    open var list:PaginatedResponse<PushCampaignBatchDto>? = null
}

open class GetPushCampaignBatchNotificationResponse : ResponseBase()
{
    open var campaignNotification:PushCampaignBatchNotificationDto? = null
}

open class GetPushCampaignBatchNotificationsResponse : ResponseBase()
{
    open var batchStatusHistory:ArrayList<BatchStatusChangeEntryDto>? = null
    open var list:PaginatedResponse<PushCampaignBatchNotificationDto>? = null
}

open class GetPushCampaignStatisticsResponse : ResponseBase()
{
    open var stats:CampaignStatsDto? = null
}

open class PreviewPushNotificationResponse : ResponseBase()
{
    open var title:String? = null
    open var body:String? = null
    open var subtitle:String? = null
}

@DataContract
open class RetryFailedPushNotificationsResponse : ResponseBase()
{
    @DataMember
    open var retryRequestId:String? = null

    @DataMember
    open var selected:Int? = null

    @DataMember
    open var skipped:HashMap<String,Int>? = null

    @DataMember
    open var replayed:Boolean? = null

    @DataMember
    open var warning:String? = null
}

open class GetPushCampaignMessagesResponse : ResponseBase()
{
    open var list:PaginatedResponse<PushCampaignBatchNotificationDto>? = null
}

open class GetComplianceSettingsResponse : ResponseBase()
{
    open var settings:ProjectComplianceDto? = null
}

open class GetLegalHoldsResponse : ResponseBase()
{
    open var holds:ArrayList<LegalHoldDto> = ArrayList<LegalHoldDto>()
}

open class GetDsarRequestsResponse : ResponseBase()
{
    open var requests:ArrayList<DsarRequestDto> = ArrayList<DsarRequestDto>()
}

open class GetComplianceAuditLogResponse : ResponseBase()
{
    open var entries:ArrayList<ComplianceAuditEntryDto> = ArrayList<ComplianceAuditEntryDto>()
}

open class GetAccountComplianceResponse : ResponseBase()
{
    open var settings:AccountComplianceDto? = null
}

open class GetSupportCaseResponse : ResponseBase()
{
    open var result:SupportCaseDetailDto? = null
}

open class GetSupportCasesResponse : ResponseBase()
{
    open var list:PaginatedResponse<SupportCaseListProjection>? = null
}

open class ReportNorbixIssueResponse : ResponseBase()
{
    open var caseId:String? = null
    open var alreadyReported:Boolean? = null
    open var timesReported:Int? = null
}

open class GetSupportCaseAttachmentsResponse : ResponseBase()
{
    open var result:ArrayList<SupportCaseAttachmentDto>? = null
}

open class GetDiagnosticPacksResponse : ResponseBase()
{
    open var packs:ArrayList<DiagnosticPackDescriptorDto>? = null
}

open class RunDiagnosticPackResponse : ResponseBase()
{
    open var result:DiagnosticPackRunResultDto? = null
}

open class GetDiagnosticEchoResponse : ResponseBase()
{
    open var result:DiagnosticEchoDto? = null
}

open class ReadDiagnosticEventsResponse : ResponseBase()
{
    open var result:DiagnosticEventsPageDto? = null
}

open class QueryDiagnosticLogsResponse : ResponseBase()
{
    open var result:DiagnosticLogsResponse? = null
}

open class InspectDiagnosticRedisResponse : ResponseBase()
{
    open var result:DiagnosticRedisInspectDto? = null
}

open class RunDiagnosticHealthCheckResponse : ResponseBase()
{
    open var result:DiagnosticHealthCheckDto? = null
}

@DataContract
open class AuthenticateResponse : IHasSessionId, IHasBearerToken
{
    @DataMember(Order=1)
    open var userId:String? = null

    @DataMember(Order=2)
    open var sessionId:String? = null

    @DataMember(Order=3)
    open var userName:String? = null

    @DataMember(Order=4)
    open var displayName:String? = null

    @DataMember(Order=5)
    open var referrerUrl:String? = null

    @DataMember(Order=6)
    open var bearerToken:String? = null

    @DataMember(Order=7)
    open var refreshToken:String? = null

    @DataMember(Order=8)
    open var refreshTokenExpiry:Date? = null

    @DataMember(Order=9)
    open var profileUrl:String? = null

    @DataMember(Order=10)
    open var roles:ArrayList<String>? = null

    @DataMember(Order=11)
    open var permissions:ArrayList<String>? = null

    @DataMember(Order=12)
    open var authProvider:String? = null

    @DataMember(Order=13)
    open var responseStatus:ResponseStatus? = null

    @DataMember(Order=14)
    open var meta:HashMap<String,String>? = null
}

@DataContract
open class GetAccessTokenResponse
{
    @DataMember(Order=1)
    open var accessToken:String? = null

    @DataMember(Order=2)
    open var meta:HashMap<String,String>? = null

    @DataMember(Order=3)
    open var responseStatus:ResponseStatus? = null
}

open class SmtpEmailIntegrationRequest : EmailIntegrationRequest()
{
    override var provider:EmailProvider? = null
    open var domain:String? = null
    open var port:SmtpPorts? = null
    open var userName:String? = null
    open var password:String? = null
}

open class AwsSesEmailIntegrationRequest : EmailIntegrationRequest()
{
    override var provider:EmailProvider? = null
    /**
    * Keyless (the default when omitted; no stored secret), CrossAccountRole (no stored secret; the install must run on AWS) or AccessKey (a stored IAM access key, less secure).
    */
    @ApiMember(Description="Keyless (the default when omitted; no stored secret), CrossAccountRole (no stored secret; the install must run on AWS) or AccessKey (a stored IAM access key, less secure).")
    open var authMode:CloudAuthMode? = null

    open var awsRegion:String? = null
    open var emailIdentityArn:String? = null
    open var configurationSet:String? = null
    /**
    * Keyless: the ARN of the role that trusts this integration's Norbix token. CrossAccountRole: the ARN of the role that trusts this install's AWS account.
    */
    @ApiMember(Description="Keyless: the ARN of the role that trusts this integration's Norbix token. CrossAccountRole: the ARN of the role that trusts this install's AWS account.")
    open var roleArn:String? = null

    /**
    * CrossAccountRole: this Norbix account's id (the role's trust names it as sts:ExternalId). Any other value is refused.
    */
    @ApiMember(Description="CrossAccountRole: this Norbix account's id (the role's trust names it as sts:ExternalId). Any other value is refused.")
    open var externalId:String? = null

    /**
    * AccessKey: the IAM access key id.
    */
    @ApiMember(Description="AccessKey: the IAM access key id.")
    open var accessKey:String? = null

    /**
    * AccessKey: the IAM secret access key.
    */
    @ApiMember(Description="AccessKey: the IAM secret access key.")
    open var secretKey:String? = null

    /**
    * AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).
    */
    @ApiMember(Description="AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).")
    open var acceptKeyRisk:Boolean? = null

    open var deliveryEventsEnabled:Boolean? = null
    open var snsTopicArn:String? = null
    /**
    * The SQS queue URL (https://sqs.<region>.amazonaws.com/<account>/<name>) the configuration set's SNS topic delivers to. Norbix polls it with this integration's credentials. Requires ConfigurationSet.
    */
    @ApiMember(Description="The SQS queue URL (https://sqs.<region>.amazonaws.com/<account>/<name>) the configuration set's SNS topic delivers to. Norbix polls it with this integration's credentials. Requires ConfigurationSet.")
    open var deliveryEventsQueueUrl:String? = null
}

open class SendGridEmailIntegrationRequest : EmailIntegrationRequest()
{
    override var provider:EmailProvider? = null
    open var apiKey:String? = null
    open var deliveryEventsEnabled:Boolean? = null
    open var eventWebhookPublicKey:String? = null
}

open class MailGunEmailIntegrationRequest : EmailIntegrationRequest()
{
    override var provider:EmailProvider? = null
    open var domain:String? = null
    open var apiKey:String? = null
    open var webhookSigningKey:String? = null
    open var region:MailGunRegion? = null
}

open class AzureCommunicationEmailIntegrationRequest : EmailIntegrationRequest()
{
    override var provider:EmailProvider? = null
    open var authMode:CloudAuthMode? = null
    open var endpoint:String? = null
    open var tenantId:String? = null
    open var clientId:String? = null
    open var acceptKeyRisk:Boolean? = null
    open var accessKey:String? = null
    open var deliveryEventsEnabled:Boolean? = null
    open var eventGridKey:String? = null
}

open class FakeEmailIntegrationRequest : EmailIntegrationRequest()
{
    override var provider:EmailProvider? = null
}

open class EmailToAllUsersDeliverySettingsRequest : EmailCampaignRequest()
{
    override var source:EmailCampaignRecipientsSourceTypes? = null
    open var rolesNames:ArrayList<String>? = null
    open var userTags:ArrayList<String>? = null
}

open class EmailToAccountUsersDeliverySettingsRequest : EmailCampaignRequest()
{
    override var source:EmailCampaignRecipientsSourceTypes? = null
    open var userRecipients:ArrayList<String> = ArrayList<String>()
    open var userCc:ArrayList<String>? = null
    open var userBcc:ArrayList<String>? = null
    open var singleEmailStrategy:Boolean? = null
}

open class EmailToCollectionRecordsDeliverySettingsRequest : EmailCampaignRequest()
{
    override var source:EmailCampaignRecipientsSourceTypes? = null
    open var fields:ArrayList<String> = ArrayList<String>()
    open var schemaName:String? = null
    open var fieldType:CollectionEmailCampaignRecipientField? = null
    open var roleNames:ArrayList<String>? = null
    open var languages:ArrayList<String>? = null
}

open class EmailToEmailsDeliverySettingsRequest : EmailCampaignRequest()
{
    override var source:EmailCampaignRecipientsSourceTypes? = null
    open var recipients:ArrayList<String> = ArrayList<String>()
    open var recipientsCc:ArrayList<String>? = null
    open var recipientsBcc:ArrayList<String>? = null
    open var singleEmailStrategy:Boolean? = null
}

open class EmailToUsersDeliverySettingsRequest : EmailCampaignRequest()
{
    override var source:EmailCampaignRecipientsSourceTypes? = null
    open var userRecipients:ArrayList<String> = ArrayList<String>()
    open var userCc:ArrayList<String>? = null
    open var userBcc:ArrayList<String>? = null
    open var singleEmailStrategy:Boolean? = null
}

open class MembershipTriggerRequest : SaveTriggerRequest()
{
    @SerializedName("type") override var Type:TriggerType? = null
    @SerializedName("when") open var When:MembershipTriggerType? = null
}

open class SchemaTriggerRequest : SaveTriggerRequest()
{
    @SerializedName("type") override var Type:TriggerType? = null
    open var schemaId:String? = null
    @SerializedName("when") open var When:SchemaTriggerType? = null
    open var configurationCode:String? = null
}

open class FilesTriggerRequest : SaveTriggerRequest()
{
    @SerializedName("type") override var Type:TriggerType? = null
    @SerializedName("when") open var When:FilesTriggerType? = null
    open var folder:String? = null
}

open class PaymentTriggerRequest : SaveTriggerRequest()
{
    @SerializedName("type") override var Type:TriggerType? = null
    @SerializedName("when") open var When:PaymentTriggerType? = null
    open var integrations:ArrayList<String>? = null
    open var events:ArrayList<String>? = null
}

open class MongoDbConnectionStringDatabaseIntegrationRequest : DatabaseIntegrationRequest()
{
    override var provider:DatabaseProvider? = null
    open var databaseName:String? = null
    open var authMode:CloudAuthMode? = null
    open var audience:String? = null
    open var connectionString:String? = null
}

open class MongoDbAtlasFlexManagedDatabaseIntegrationRequest : DatabaseIntegrationRequest()
{
    override var provider:DatabaseProvider? = null
    open var norbixRegionCode:String? = null
    open var flexClusterId:String? = null
    open var clusterDisplayName:String? = null
}

open class GoogleDriveFilesIntegrationRequest : FilesIntegrationRequest()
{
    override var provider:FileProvider? = null
    open var rootFolderId:String? = null
    open var serviceAccountJsonKey:String? = null
}

open class FtpFilesIntegrationRequest : FilesIntegrationRequest()
{
    override var provider:FileProvider? = null
    open var host:String? = null
    open var port:Int? = null
    open var rootPath:String? = null
    open var useSsl:Boolean? = null
    open var username:String? = null
    open var password:String? = null
}

open class DropBoxFilesIntegrationRequest : FilesIntegrationRequest()
{
    override var provider:FileProvider? = null
    open var rootPath:String? = null
    open var accessToken:String? = null
}

open class AppleICloudFilesIntegrationRequest : FilesIntegrationRequest()
{
    override var provider:FileProvider? = null
    open var containerIdentifier:String? = null
    open var relativePath:String? = null
    open var keyId:String? = null
    open var teamId:String? = null
    open var bundleId:String? = null
    open var p8PrivateKey:String? = null
}

open class AwsS3FilesIntegrationRequest : FilesIntegrationRequest()
{
    override var provider:FileProvider? = null
    /**
    * Keyless (the default when omitted; no stored secret), CrossAccountRole (no stored secret; the install must run on AWS) or AccessKey (a stored IAM access key, less secure).
    */
    @ApiMember(Description="Keyless (the default when omitted; no stored secret), CrossAccountRole (no stored secret; the install must run on AWS) or AccessKey (a stored IAM access key, less secure).")
    open var authMode:CloudAuthMode? = null

    open var bucketName:String? = null
    open var region:String? = null
    /**
    * Keyless: the ARN of the role that trusts this integration's Norbix token (arn:aws:iam::<account>:role/<name>). CrossAccountRole: the ARN of the role that trusts this install's AWS account.
    */
    @ApiMember(Description="Keyless: the ARN of the role that trusts this integration's Norbix token (arn:aws:iam::<account>:role/<name>). CrossAccountRole: the ARN of the role that trusts this install's AWS account.")
    open var roleArn:String? = null

    /**
    * CrossAccountRole: this Norbix account's id (the role's trust names it as sts:ExternalId). Any other value is refused.
    */
    @ApiMember(Description="CrossAccountRole: this Norbix account's id (the role's trust names it as sts:ExternalId). Any other value is refused.")
    open var externalId:String? = null

    /**
    * AccessKey: the IAM access key id.
    */
    @ApiMember(Description="AccessKey: the IAM access key id.")
    open var accessKey:String? = null

    /**
    * AccessKey: the IAM secret access key.
    */
    @ApiMember(Description="AccessKey: the IAM secret access key.")
    open var secretKey:String? = null

    /**
    * AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).
    */
    @ApiMember(Description="AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).")
    open var acceptKeyRisk:Boolean? = null
}

open class GoogleCloudFilesIntegrationRequest : FilesIntegrationRequest()
{
    override var provider:FileProvider? = null
    /**
    * Keyless (the default when omitted; no stored secret) or AccessKey (a stored service-account JSON key, less secure).
    */
    @ApiMember(Description="Keyless (the default when omitted; no stored secret) or AccessKey (a stored service-account JSON key, less secure).")
    open var authMode:CloudAuthMode? = null

    /**
    * The Cloud Storage bucket.
    */
    @ApiMember(Description="The Cloud Storage bucket.")
    open var bucketName:String? = null

    /**
    * Keyless: the Google Cloud project NUMBER (digits) that holds the workload identity pool.
    */
    @ApiMember(Description="Keyless: the Google Cloud project NUMBER (digits) that holds the workload identity pool.")
    open var projectNumber:String? = null

    /**
    * Keyless: the workload identity pool id (4–32 lowercase letters, digits and hyphens).
    */
    @ApiMember(Description="Keyless: the workload identity pool id (4–32 lowercase letters, digits and hyphens).")
    open var poolId:String? = null

    /**
    * Keyless: the workload identity pool provider id (4–32 lowercase letters, digits and hyphens).
    */
    @ApiMember(Description="Keyless: the workload identity pool provider id (4–32 lowercase letters, digits and hyphens).")
    open var providerId:String? = null

    /**
    * Keyless: the email of the service account Norbix acts as (…@<project>.iam.gserviceaccount.com).
    */
    @ApiMember(Description="Keyless: the email of the service account Norbix acts as (…@<project>.iam.gserviceaccount.com).")
    open var serviceAccountEmail:String? = null

    /**
    * AccessKey: the service-account JSON key.
    */
    @ApiMember(Description="AccessKey: the service-account JSON key.")
    open var serviceAccountJsonKey:String? = null

    /**
    * AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).
    */
    @ApiMember(Description="AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).")
    open var acceptKeyRisk:Boolean? = null
}

open class AzureBlobFilesIntegrationRequest : FilesIntegrationRequest()
{
    override var provider:FileProvider? = null
    /**
    * Keyless (the default when omitted; no stored secret) or AccessKey (a stored connection string, less secure).
    */
    @ApiMember(Description="Keyless (the default when omitted; no stored secret) or AccessKey (a stored connection string, less secure).")
    open var authMode:CloudAuthMode? = null

    /**
    * The container.
    */
    @ApiMember(Description="The container.")
    open var blobName:String? = null

    /**
    * Keyless: the storage account name (3–24 lowercase letters and digits).
    */
    @ApiMember(Description="Keyless: the storage account name (3–24 lowercase letters and digits).")
    open var storageAccount:String? = null

    /**
    * Keyless: the Entra tenant id of the managed identity.
    */
    @ApiMember(Description="Keyless: the Entra tenant id of the managed identity.")
    open var tenantId:String? = null

    /**
    * Keyless: the managed identity's client id.
    */
    @ApiMember(Description="Keyless: the managed identity's client id.")
    open var clientId:String? = null

    /**
    * AccessKey: the storage account connection string.
    */
    @ApiMember(Description="AccessKey: the storage account connection string.")
    open var connectionString:String? = null

    /**
    * AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).
    */
    @ApiMember(Description="AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).")
    open var acceptKeyRisk:Boolean? = null
}

open class LocalFilesIntegrationRequest : FilesIntegrationRequest()
{
    override var provider:FileProvider? = null
    open var rootPath:String? = null
}

open class AmqpLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var host:String? = null
    open var port:Int? = null
    open var virtualHost:String? = null
    open var exchange:String? = null
    open var routingKey:String? = null
    open var username:String? = null
    open var password:String? = null
}

open class AwsKinesisLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var streamName:String? = null
    open var region:String? = null
    open var accessKey:String? = null
    open var secretKey:String? = null
}

open class AwsS3LoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var integrationType:AwsS3LoggingIntegrationType? = null
    open var bucketName:String? = null
    open var region:String? = null
    open var roleArn:String? = null
    open var externalId:String? = null
    open var accessKey:String? = null
    open var secretKey:String? = null
}

open class NewRelicLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var region:String? = null
    open var serviceName:String? = null
    open var apiKey:String? = null
}

open class MongoDbLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var databaseName:String? = null
    open var connectionString:String? = null
}

open class KafkaLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var bootstrapServers:String? = null
    open var topic:String? = null
    open var securityProtocol:String? = null
    open var saslUsername:String? = null
    open var saslPassword:String? = null
}

open class PrometheusLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var endpointUrl:String? = null
    open var jobName:String? = null
    open var bearerToken:String? = null
}

open class DataDogLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    /**
    * The Datadog site of your account, one of: datadoghq.com, us3.datadoghq.com, us5.datadoghq.com, datadoghq.eu, ap1.datadoghq.com, ap2.datadoghq.com, ddog-gov.com (DataDogSites.All).
    */
    @ApiMember(Description="The Datadog site of your account, one of: datadoghq.com, us3.datadoghq.com, us5.datadoghq.com, datadoghq.eu, ap1.datadoghq.com, ap2.datadoghq.com, ddog-gov.com (DataDogSites.All).", IsRequired=true)
    open var site:String? = null

    /**
    * The Datadog service tag of the forwarded logs. Optional: empty = the project id (pr_…). The env tag is not asked: it is the Norbix environment of the entry, lower-cased (prod, test, …).
    */
    @ApiMember(Description="The Datadog service tag of the forwarded logs. Optional: empty = the project id (pr_…). The env tag is not asked: it is the Norbix environment of the entry, lower-cased (prod, test, …).")
    open var serviceName:String? = null

    open var apiKey:String? = null
}

open class InternalKafkaLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var bootstrapServers:String? = null
    open var topic:String? = null
    open var securityProtocol:String? = null
    open var saslUsername:String? = null
    open var saslPassword:String? = null
}

open class ElasticSearchLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var uri:String? = null
    open var index:String? = null
    open var username:String? = null
    open var password:String? = null
}

open class SplunkLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var hecEndpointUrl:String? = null
    open var index:String? = null
    open var hecToken:String? = null
}

open class AzureOtelLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var endpointUrl:String? = null
    open var resourceName:String? = null
    open var connectionString:String? = null
}

open class KibanaLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var uri:String? = null
    open var spaceId:String? = null
    open var apiKey:String? = null
}

open class LocalFileLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var rootPath:String? = null
}

open class OktaMembershipIntegrationRequest : MembershipIntegrationRequest()
{
    override var provider:MembershipProvider? = null
    open var domain:String? = null
    open var clientId:String? = null
    open var clientSecret:String? = null
}

open class XMembershipIntegrationRequest : MembershipIntegrationRequest()
{
    override var provider:MembershipProvider? = null
    open var apiKey:String? = null
    open var apiSecretKey:String? = null
}

open class GoogleMembershipIntegrationRequest : MembershipIntegrationRequest()
{
    override var provider:MembershipProvider? = null
    open var clientId:String? = null
    open var clientSecret:String? = null
    open var nativeClientIds:ArrayList<String>? = null
}

open class MicrosoftMembershipIntegrationRequest : MembershipIntegrationRequest()
{
    override var provider:MembershipProvider? = null
    open var tenantId:String? = null
    open var clientId:String? = null
    open var clientSecret:String? = null
}

open class GitHubMembershipIntegrationRequest : MembershipIntegrationRequest()
{
    override var provider:MembershipProvider? = null
    open var clientId:String? = null
    open var clientSecret:String? = null
}

open class MetaMembershipIntegrationRequest : MembershipIntegrationRequest()
{
    override var provider:MembershipProvider? = null
    open var appId:String? = null
    open var appSecret:String? = null
}

open class AppleMembershipIntegrationRequest : MembershipIntegrationRequest()
{
    override var provider:MembershipProvider? = null
    open var teamId:String? = null
    open var appBundleId:String? = null
    open var serviceId:String? = null
    open var keyId:String? = null
    open var privateKey:String? = null
    open var isProduction:Boolean? = null
}

open class LemonSqueezyPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var storeId:String? = null
    open var apiKey:String? = null
    open var webhookSigningSecret:String? = null
    open var isTestMode:Boolean? = null
}

open class AdyenPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var merchantAccount:String? = null
    open var apiKey:String? = null
    open var environment:String? = null
    open var webhookId:String? = null
    open var webhookHmacKey:String? = null
}

open class MolliePaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var profileId:String? = null
    open var apiKey:String? = null
    open var isTestMode:Boolean? = null
    open var webhookSigningSecret:String? = null
}

open class PaddlePaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var apiKey:String? = null
    open var webhookEndpointSecretKey:String? = null
    open var environment:String? = null
    open var clientSideToken:String? = null
}

open class PayPalPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var clientId:String? = null
    open var clientSecret:String? = null
    open var environment:String? = null
    open var brandName:String? = null
    open var webhookId:String? = null
}

open class StripePaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var publishableKey:String? = null
    open var secretKey:String? = null
    open var webhookSigningSecret:String? = null
    open var webhookEndpointId:String? = null
    open var defaultCurrency:String? = null
}

open class AppleInAppPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var webhookBundleId:String? = null
    open var merchantIdentifier:String? = null
    open var merchantDomain:String? = null
    open var displayName:String? = null
    open var merchantIdentityCertificateP12Base64:String? = null
    open var merchantIdentityCertificatePassword:String? = null
    open var paymentProcessingCertificateP12Base64:String? = null
    open var paymentProcessingCertificatePassword:String? = null
}

open class GoogleInAppPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    /**
    * Keyless (the default when omitted; no stored secret) or AccessKey (a stored service-account JSON key, less secure).
    */
    @ApiMember(Description="Keyless (the default when omitted; no stored secret) or AccessKey (a stored service-account JSON key, less secure).")
    open var authMode:CloudAuthMode? = null

    open var webhookPackageName:String? = null
    /**
    * Required: the email of the service account the Pub/Sub push subscription uses for authentication (…gserviceaccount.com). Norbix accepts a notification only when its token was signed for this account and its audience is the integration's webhook URL. It may differ from serviceAccountEmail, which reads Google Play.
    */
    @ApiMember(Description="Required: the email of the service account the Pub/Sub push subscription uses for authentication (…gserviceaccount.com). Norbix accepts a notification only when its token was signed for this account and its audience is the integration's webhook URL. It may differ from serviceAccountEmail, which reads Google Play.")
    open var pushServiceAccountEmail:String? = null

    open var merchantId:String? = null
    open var merchantName:String? = null
    open var gateway:String? = null
    /**
    * Keyless: the Google Cloud project NUMBER (digits) that holds the workload identity pool.
    */
    @ApiMember(Description="Keyless: the Google Cloud project NUMBER (digits) that holds the workload identity pool.")
    open var projectNumber:String? = null

    /**
    * Keyless: the workload identity pool id (4–32 lowercase letters, digits and hyphens).
    */
    @ApiMember(Description="Keyless: the workload identity pool id (4–32 lowercase letters, digits and hyphens).")
    open var poolId:String? = null

    /**
    * Keyless: the workload identity pool provider id (4–32 lowercase letters, digits and hyphens).
    */
    @ApiMember(Description="Keyless: the workload identity pool provider id (4–32 lowercase letters, digits and hyphens).")
    open var providerId:String? = null

    /**
    * Keyless: the email of the service account Norbix acts as (…@<project>.iam.gserviceaccount.com).
    */
    @ApiMember(Description="Keyless: the email of the service account Norbix acts as (…@<project>.iam.gserviceaccount.com).")
    open var serviceAccountEmail:String? = null

    /**
    * AccessKey: the service-account JSON key. A Google Pay gateway token may also go here, in either mode.
    */
    @ApiMember(Description="AccessKey: the service-account JSON key. A Google Pay gateway token may also go here, in either mode.")
    open var privateKeyOrToken:String? = null

    open var gatewayMerchantId:String? = null
    /**
    * AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).
    */
    @ApiMember(Description="AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).")
    open var acceptKeyRisk:Boolean? = null

    /**
    * Re-save only: true removes the saved key or token. An empty privateKeyOrToken keeps the saved one (review batch 3, D3).
    */
    @ApiMember(Description="Re-save only: true removes the saved key or token. An empty privateKeyOrToken keeps the saved one (review batch 3, D3).")
    open var removePrivateKeyOrToken:Boolean? = null
}

open class MontonioPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var accessKey:String? = null
    open var secretKey:String? = null
    open var isSandbox:Boolean? = null
    open var locale:String? = null
}

open class NeopayPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var projectId:String? = null
    open var projectKey:String? = null
    open var isSandbox:Boolean? = null
    open var country:String? = null
    open var locale:String? = null
}

open class ShopifyPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var shopDomain:String? = null
    open var webhookSecret:String? = null
}

open class WooCommercePaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var storeUrl:String? = null
    open var webhookSecret:String? = null
    open var consumerKey:String? = null
    open var consumerSecret:String? = null
}

open class MagentoPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var storeUrl:String? = null
    open var webhookSecret:String? = null
}

open class BraintreePaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var merchantId:String? = null
    open var environment:String? = null
    open var privateKey:String? = null
    open var webhookSecret:String? = null
}

open class AuthorizeNetPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var merchantLoginId:String? = null
    open var environment:String? = null
    open var transactionKey:String? = null
    open var webhookSignatureKey:String? = null
}

open class CheckOutComPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var merchantAccount:String? = null
    open var environment:String? = null
    open var secretKey:String? = null
    open var webhookSecret:String? = null
}

open class WorldpayPaymentIntegrationRequest : PaymentIntegrationRequest()
{
    override var provider:PaymentGatewayPlatform? = null
    open var merchantCode:String? = null
    open var environment:String? = null
    open var apiKey:String? = null
    open var webhookSecret:String? = null
}

open class EdgeWebPushIntegrationRequest : PushIntegrationRequest()
{
    override var provider:PushProvider? = null
    /**
    * VAPID public key (URL-safe Base-64, 65 bytes), generated together with the private key — e.g. `npx web-push generate-vapid-keys`. The browser subscribes with it as applicationServerKey.
    */
    @ApiMember(Description="VAPID public key (URL-safe Base-64, 65 bytes), generated together with the private key — e.g. `npx web-push generate-vapid-keys`. The browser subscribes with it as applicationServerKey.", IsRequired=true)
    open var vapidPublicKey:String? = null

    /**
    * VAPID private key (URL-safe Base-64, 32 bytes). Stored as a secret.
    */
    @ApiMember(Description="VAPID private key (URL-safe Base-64, 32 bytes). Stored as a secret.", IsRequired=true)
    open var vapidPrivateKey:String? = null

    /**
    * Contact e-mail the browser push services can reach you at, e.g. admin@example.com. An e-mail address only (no URL); it is sent as mailto:.
    */
    @ApiMember(Description="Contact e-mail the browser push services can reach you at, e.g. admin@example.com. An e-mail address only (no URL); it is sent as mailto:.")
    open var subject:String? = null
}

open class ChromePluginPushIntegrationRequest : PushIntegrationRequest()
{
    override var provider:PushProvider? = null
    /**
    * The extension's Chrome id: 32 lower-case letters a–p, as shown on chrome://extensions.
    */
    @ApiMember(Description="The extension's Chrome id: 32 lower-case letters a–p, as shown on chrome://extensions.", IsRequired=true)
    open var extensionId:String? = null

    /**
    * VAPID public key (URL-safe Base-64, 65 bytes), generated together with the private key — e.g. `npx web-push generate-vapid-keys`. The browser subscribes with it as applicationServerKey.
    */
    @ApiMember(Description="VAPID public key (URL-safe Base-64, 65 bytes), generated together with the private key — e.g. `npx web-push generate-vapid-keys`. The browser subscribes with it as applicationServerKey.", IsRequired=true)
    open var vapidPublicKey:String? = null

    /**
    * VAPID private key (URL-safe Base-64, 32 bytes). Stored as a secret.
    */
    @ApiMember(Description="VAPID private key (URL-safe Base-64, 32 bytes). Stored as a secret.", IsRequired=true)
    open var vapidPrivateKey:String? = null

    /**
    * Contact e-mail the browser push services can reach you at, e.g. admin@example.com. An e-mail address only (no URL); it is sent as mailto:.
    */
    @ApiMember(Description="Contact e-mail the browser push services can reach you at, e.g. admin@example.com. An e-mail address only (no URL); it is sent as mailto:.")
    open var subject:String? = null
}

open class SafariPushIntegrationRequest : PushIntegrationRequest()
{
    override var provider:PushProvider? = null
    open var websitePushId:String? = null
    open var certificateP12Base64:String? = null
    open var certificatePassword:String? = null
}

open class ChromeWebPushIntegrationRequest : PushIntegrationRequest()
{
    override var provider:PushProvider? = null
    /**
    * VAPID public key (URL-safe Base-64, 65 bytes), generated together with the private key — e.g. `npx web-push generate-vapid-keys`. The browser subscribes with it as applicationServerKey.
    */
    @ApiMember(Description="VAPID public key (URL-safe Base-64, 65 bytes), generated together with the private key — e.g. `npx web-push generate-vapid-keys`. The browser subscribes with it as applicationServerKey.", IsRequired=true)
    open var vapidPublicKey:String? = null

    /**
    * VAPID private key (URL-safe Base-64, 32 bytes). Stored as a secret.
    */
    @ApiMember(Description="VAPID private key (URL-safe Base-64, 32 bytes). Stored as a secret.", IsRequired=true)
    open var vapidPrivateKey:String? = null

    /**
    * Contact e-mail the browser push services can reach you at, e.g. admin@example.com. An e-mail address only (no URL); it is sent as mailto:.
    */
    @ApiMember(Description="Contact e-mail the browser push services can reach you at, e.g. admin@example.com. An e-mail address only (no URL); it is sent as mailto:.")
    open var subject:String? = null
}

open class FirefoxWebPushIntegrationRequest : PushIntegrationRequest()
{
    override var provider:PushProvider? = null
    /**
    * VAPID public key (URL-safe Base-64, 65 bytes), generated together with the private key — e.g. `npx web-push generate-vapid-keys`. The browser subscribes with it as applicationServerKey.
    */
    @ApiMember(Description="VAPID public key (URL-safe Base-64, 65 bytes), generated together with the private key — e.g. `npx web-push generate-vapid-keys`. The browser subscribes with it as applicationServerKey.", IsRequired=true)
    open var vapidPublicKey:String? = null

    /**
    * VAPID private key (URL-safe Base-64, 32 bytes). Stored as a secret.
    */
    @ApiMember(Description="VAPID private key (URL-safe Base-64, 32 bytes). Stored as a secret.", IsRequired=true)
    open var vapidPrivateKey:String? = null

    /**
    * Contact e-mail the browser push services can reach you at, e.g. admin@example.com. An e-mail address only (no URL); it is sent as mailto:.
    */
    @ApiMember(Description="Contact e-mail the browser push services can reach you at, e.g. admin@example.com. An e-mail address only (no URL); it is sent as mailto:.")
    open var subject:String? = null
}

open class AndroidFirebasePushIntegrationRequest : PushIntegrationRequest()
{
    override var provider:PushProvider? = null
    /**
    * Keyless (the default when omitted; no stored secret) or AccessKey (a stored service-account JSON key, less secure).
    */
    @ApiMember(Description="Keyless (the default when omitted; no stored secret) or AccessKey (a stored service-account JSON key, less secure).")
    open var authMode:CloudAuthMode? = null

    /**
    * The Firebase project id.
    */
    @ApiMember(Description="The Firebase project id.")
    open var projectId:String? = null

    /**
    * AccessKey: the client_email of the service-account key. Keyless: leave empty.
    */
    @ApiMember(Description="AccessKey: the client_email of the service-account key. Keyless: leave empty.")
    open var clientEmail:String? = null

    /**
    * Keyless: the Google Cloud project NUMBER (digits) that holds the workload identity pool.
    */
    @ApiMember(Description="Keyless: the Google Cloud project NUMBER (digits) that holds the workload identity pool.")
    open var projectNumber:String? = null

    /**
    * Keyless: the workload identity pool id (4–32 lowercase letters, digits and hyphens).
    */
    @ApiMember(Description="Keyless: the workload identity pool id (4–32 lowercase letters, digits and hyphens).")
    open var poolId:String? = null

    /**
    * Keyless: the workload identity pool provider id (4–32 lowercase letters, digits and hyphens).
    */
    @ApiMember(Description="Keyless: the workload identity pool provider id (4–32 lowercase letters, digits and hyphens).")
    open var providerId:String? = null

    /**
    * Keyless: the email of the service account Norbix acts as (…@<project>.iam.gserviceaccount.com).
    */
    @ApiMember(Description="Keyless: the email of the service account Norbix acts as (…@<project>.iam.gserviceaccount.com).")
    open var serviceAccountEmail:String? = null

    /**
    * AccessKey: the service-account JSON key.
    */
    @ApiMember(Description="AccessKey: the service-account JSON key.")
    open var serviceAccountJson:String? = null

    /**
    * AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).
    */
    @ApiMember(Description="AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).")
    open var acceptKeyRisk:Boolean? = null
}

open class AppleApnsPushIntegrationRequest : PushIntegrationRequest()
{
    override var provider:PushProvider? = null
    open var teamId:String? = null
    open var appBundleId:String? = null
    open var keyId:String? = null
    open var privateKey:String? = null
    open var isProduction:Boolean? = null
}

open class FakePushIntegrationRequest : PushIntegrationRequest()
{
    override var provider:PushProvider? = null
}

open class BirdSmsIntegrationRequest : SmsIntegrationRequest()
{
    override var provider:SmsProvider? = null
    open var originator:String? = null
    open var region:String? = null
    open var apiKey:String? = null
}

open class PlivoSmsIntegrationRequest : SmsIntegrationRequest()
{
    override var provider:SmsProvider? = null
    open var authId:String? = null
    open var fromPhoneNumber:String? = null
    open var authToken:String? = null
}

open class SinchSmsIntegrationRequest : SmsIntegrationRequest()
{
    override var provider:SmsProvider? = null
    open var servicePlanId:String? = null
    open var fromPhoneNumber:String? = null
    open var apiKey:String? = null
    open var apiSecret:String? = null
}

open class TelesignSmsIntegrationRequest : SmsIntegrationRequest()
{
    override var provider:SmsProvider? = null
    open var customerId:String? = null
    open var fromSender:String? = null
    open var apiKey:String? = null
}

open class TelnyxSmsIntegrationRequest : SmsIntegrationRequest()
{
    override var provider:SmsProvider? = null
    open var messagingProfileId:String? = null
    open var fromPhoneNumber:String? = null
    open var apiKey:String? = null
}

open class TwilioSmsIntegrationRequest : SmsIntegrationRequest()
{
    override var provider:SmsProvider? = null
    open var accountSid:String? = null
    open var fromPhoneNumber:String? = null
    open var authToken:String? = null
    open var deliveryEventsEnabled:Boolean? = null
    open var statusCallbackUrl:String? = null
}

open class VonageSmsIntegrationRequest : SmsIntegrationRequest()
{
    override var provider:SmsProvider? = null
    open var apiKey:String? = null
    open var fromSender:String? = null
    open var apiSecret:String? = null
}

open class FakeSmsIntegrationRequest : SmsIntegrationRequest()
{
    override var provider:SmsProvider? = null
}

open class AwsLambdaCodeIntegrationRequest : CodeIntegrationRequest()
{
    override var provider:CodeProvider? = null
    /**
    * Keyless (the default when omitted; no stored secret), CrossAccountRole (no stored secret; the install must run on AWS) or AccessKey (a stored IAM access key, less secure).
    */
    @ApiMember(Description="Keyless (the default when omitted; no stored secret), CrossAccountRole (no stored secret; the install must run on AWS) or AccessKey (a stored IAM access key, less secure).")
    open var authMode:CloudAuthMode? = null

    open var region:String? = null
    /**
    * Keyless: the ARN of the role that trusts this integration's Norbix token. CrossAccountRole: the ARN of the role that trusts this install's AWS account.
    */
    @ApiMember(Description="Keyless: the ARN of the role that trusts this integration's Norbix token. CrossAccountRole: the ARN of the role that trusts this install's AWS account.")
    open var roleArn:String? = null

    /**
    * CrossAccountRole: this Norbix account's id (the role's trust names it as sts:ExternalId). Any other value is refused.
    */
    @ApiMember(Description="CrossAccountRole: this Norbix account's id (the role's trust names it as sts:ExternalId). Any other value is refused.")
    open var externalId:String? = null

    /**
    * AccessKey: the IAM access key id.
    */
    @ApiMember(Description="AccessKey: the IAM access key id.")
    open var accessKey:String? = null

    /**
    * AccessKey: the IAM secret access key.
    */
    @ApiMember(Description="AccessKey: the IAM secret access key.")
    open var secretKey:String? = null

    /**
    * AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).
    */
    @ApiMember(Description="AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).")
    open var acceptKeyRisk:Boolean? = null
}

open class AzureFunctionsCodeIntegrationRequest : CodeIntegrationRequest()
{
    override var provider:CodeProvider? = null
    open var authMode:CloudAuthMode? = null
    open var functionAppName:String? = null
    open var resourceGroup:String? = null
    open var subscriptionId:String? = null
    open var tenantId:String? = null
    open var clientId:String? = null
    open var connectionStringOrKey:String? = null
    open var acceptKeyRisk:Boolean? = null
}

open class GoogleCloudFunctionsCodeIntegrationRequest : CodeIntegrationRequest()
{
    override var provider:CodeProvider? = null
    /**
    * Keyless (the default when omitted; no stored secret) or AccessKey (a stored service-account JSON key, less secure).
    */
    @ApiMember(Description="Keyless (the default when omitted; no stored secret) or AccessKey (a stored service-account JSON key, less secure).")
    open var authMode:CloudAuthMode? = null

    /**
    * The Google Cloud project id the functions live in.
    */
    @ApiMember(Description="The Google Cloud project id the functions live in.")
    open var projectId:String? = null

    open var region:String? = null
    /**
    * Keyless: the Google Cloud project NUMBER (digits) that holds the workload identity pool.
    */
    @ApiMember(Description="Keyless: the Google Cloud project NUMBER (digits) that holds the workload identity pool.")
    open var projectNumber:String? = null

    /**
    * Keyless: the workload identity pool id (4–32 lowercase letters, digits and hyphens).
    */
    @ApiMember(Description="Keyless: the workload identity pool id (4–32 lowercase letters, digits and hyphens).")
    open var poolId:String? = null

    /**
    * Keyless: the workload identity pool provider id (4–32 lowercase letters, digits and hyphens).
    */
    @ApiMember(Description="Keyless: the workload identity pool provider id (4–32 lowercase letters, digits and hyphens).")
    open var providerId:String? = null

    /**
    * Keyless: the email of the service account Norbix acts as (…@<project>.iam.gserviceaccount.com).
    */
    @ApiMember(Description="Keyless: the email of the service account Norbix acts as (…@<project>.iam.gserviceaccount.com).")
    open var serviceAccountEmail:String? = null

    /**
    * AccessKey: the service-account JSON key.
    */
    @ApiMember(Description="AccessKey: the service-account JSON key.")
    open var serviceAccountJsonKey:String? = null

    /**
    * AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).
    */
    @ApiMember(Description="AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).")
    open var acceptKeyRisk:Boolean? = null
}

open class OllamaLlmIntegrationRequest : LlmIntegrationRequest()
{
    override var provider:LlmProvider? = null
}

open class OpenRouterLlmIntegrationRequest : LlmIntegrationRequest(), ILlmApiKeyRequest
{
    override var provider:LlmProvider? = null
    override var apiKey:String? = null
}

open class MistralLlmIntegrationRequest : LlmIntegrationRequest(), ILlmApiKeyRequest
{
    override var provider:LlmProvider? = null
    override var apiKey:String? = null
}

open class GrokLlmIntegrationRequest : LlmIntegrationRequest(), ILlmApiKeyRequest
{
    override var provider:LlmProvider? = null
    override var apiKey:String? = null
}

open class GroqLlmIntegrationRequest : LlmIntegrationRequest(), ILlmApiKeyRequest
{
    override var provider:LlmProvider? = null
    override var apiKey:String? = null
}

open class GoogleLlmIntegrationRequest : LlmIntegrationRequest(), ILlmApiKeyRequest
{
    override var provider:LlmProvider? = null
    override var apiKey:String? = null
}

open class AnthropicLlmIntegrationRequest : LlmIntegrationRequest(), ILlmApiKeyRequest
{
    override var provider:LlmProvider? = null
    override var apiKey:String? = null
}

open class OpenAiLlmIntegrationRequest : LlmIntegrationRequest(), ILlmApiKeyRequest
{
    override var provider:LlmProvider? = null
    override var apiKey:String? = null
}

open class PlaywrightMcpIntegrationRequest : McpIntegrationRequest()
{
    override var provider:McpProvider? = null
    override var transport:McpTransport? = null
    open var command:String? = null
    open var args:ArrayList<String>? = null
    open var headless:String? = null
}

open class MongoDbMcpIntegrationRequest : McpIntegrationRequest()
{
    override var provider:McpProvider? = null
    override var transport:McpTransport? = null
    open var command:String? = null
    open var args:ArrayList<String>? = null
    open var connectionString:String? = null
}

open class GitHubMcpIntegrationRequest : McpIntegrationRequest()
{
    override var provider:McpProvider? = null
    override var transport:McpTransport? = null
    open var serverUrl:String? = null
    open var accessToken:String? = null
}

open class StripeMcpIntegrationRequest : McpIntegrationRequest()
{
    override var provider:McpProvider? = null
    override var transport:McpTransport? = null
    open var serverUrl:String? = null
    open var apiKey:String? = null
}

open class BraveSearchMcpIntegrationRequest : McpIntegrationRequest()
{
    override var provider:McpProvider? = null
    override var transport:McpTransport? = null
    open var serverUrl:String? = null
    open var apiKey:String? = null
}

open class ObsidianMcpIntegrationRequest : McpIntegrationRequest()
{
    override var provider:McpProvider? = null
    override var transport:McpTransport? = null
    open var command:String? = null
    open var args:ArrayList<String>? = null
    open var environmentVariables:HashMap<String,String>? = null
}

@DataContract
open class EmailTemplateDto : TemplateDto(), IBindableContract
{
    @DataMember
    open var translations:ArrayList<EmailMessageTranslationDto> = ArrayList<EmailMessageTranslationDto>()

    @DataMember
    open var staticAttachments:ArrayList<FileResourceRefDto>? = null
}

@DataContract
open class PushTemplateDto : TemplateDto(), IHasRazorTemplateCode, IBindableContract
{
    @DataMember
    open var translations:ArrayList<PushMessageTranslationDto> = ArrayList<PushMessageTranslationDto>()
}

@DataContract
open class SmsTemplateDto : TemplateDto(), IHasRazorTemplateCode, IBindableContract
{
    @DataMember
    open var translations:ArrayList<SmsMessageTranslationDto> = ArrayList<SmsMessageTranslationDto>()
}

@DataContract
open class SystemEmailTemplateDto : EmailTemplateDto()
{
    @DataMember
    open var imagePreview:String? = null

    @DataMember
    open var theme:SystemEmailTemplateTheme? = null

    @DataMember
    open var systemGroup:String? = null

    @DataMember
    open var systemTags:ArrayList<String>? = null

    @DataMember
    open var forTrigger:TriggerType? = null

    @DataMember
    open var hiddenSystemEmailTemplate:Boolean? = null
}

@DataContract
open class TriggerActionEmailDto : TriggerActionDto()
{
    @DataMember
    open var templateId:String? = null

    @DataMember
    open var deliverySettings:EmailCampaignDeliverySettingsDto? = null

    @DataMember
    open var language:String? = null

    @DataMember
    open var initiatorId:String? = null
}

@DataContract
open class TriggerActionPushDto : TriggerActionDto()
{
    @DataMember
    open var templateId:String? = null

    @DataMember
    open var deliverySettings:PushCampaignDeliverySettingsDto? = null

    @DataMember
    open var language:String? = null

    @DataMember
    open var initiatorId:String? = null
}

@DataContract
open class TriggerActionCodeDto : TriggerActionDto()
{
    @DataMember
    open var functionRef:FunctionRefDto? = null

    @DataMember
    open var runAsUserId:String? = null

    @DataMember
    open var invocationType:CodeInvocationType? = null

    @DataMember
    open var config:String? = null

    @DataMember
    open var deliverySettings:CodeDeliverySettingsDto? = null

    @DataMember
    open var functionId:String? = null

    @DataMember
    open var activationCode:String? = null

    @DataMember
    open var meta:HashMap<String,String>? = null
}

@DataContract
open class TriggerActionWebhookDto : TriggerActionDto()
{
    @DataMember
    open var deliverySettings:WebhookDeliverySettingsDto? = null
}

@DataContract
open class TriggerActionSmsDto : TriggerActionDto()
{
    @DataMember
    open var templateId:String? = null

    @DataMember
    open var deliverySettings:SmsCampaignDeliverySettingsDto? = null

    @DataMember
    open var language:String? = null

    @DataMember
    open var initiatorId:String? = null
}

@DataContract
open class TriggerActionSseDto : TriggerActionDto()
{
    @DataMember
    open var deliverySettings:SseDeliverySettingsDto? = null
}

@DataContract
open class TriggerActionMarketplaceDto : TriggerActionDto()
{
    @DataMember
    open var functionId:String? = null

    @DataMember
    open var payload:HashMap<String,String>? = null

    @DataMember
    open var runAsUserId:String? = null
}

@DataContract
open class TriggerActionWorkflowDto : TriggerActionDto()
{
    /**
    * The workflow (wf_…). From a trigger screen a Workflow action must have resumeKey (it resumes a waiting run); to START a workflow on an event, set the workflow's start event with set_code_workflow_start_event (PUT /code/workflows/{id}/start-event) and publish — a start saved here is refused (CM-ERRORS-WORKFLOWS-053).
    */
    @DataMember
    @ApiMember(Description="The workflow (wf_…). From a trigger screen a Workflow action must have resumeKey (it resumes a waiting run); to START a workflow on an event, set the workflow's start event with set_code_workflow_start_event (PUT /code/workflows/{id}/start-event) and publish — a start saved here is refused (CM-ERRORS-WORKFLOWS-053).")
    open var workflowRef:String? = null

    @DataMember
    open var payload:HashMap<String,String>? = null

    /**
    * Resume the run of the workflow that waits on this key instead of starting one. May hold @Model.Trigger.* tokens of the event. No waiting run = the trigger run is skipped (no-waiting-run).
    */
    @DataMember
    @ApiMember(Description="Resume the run of the workflow that waits on this key instead of starting one. May hold @Model.Trigger.* tokens of the event. No waiting run = the trigger run is skipped (no-waiting-run).")
    open var resumeKey:String? = null
}

@DataContract
open class SseDeliverySettingsDto
{
    /**
    * Who receives the event. 'ToCurrentUser' (default): the user the event is about — in a trigger the user who caused the event; in a workflow step the trigger's user, else the workflow's execution identity (a run started by a queue, a schedule or another workflow has no signed-in user, so use ToSpecifiedUsers there). 'ToSpecifiedUsers': the users in userAuthIds. 'ToAll': every app user connected to the project's in-app channel (project:{projectId}:inapp), never stored in the bell.
    */
    @DataMember
    @ApiMember(Description="Who receives the event. 'ToCurrentUser' (default): the user the event is about — in a trigger the user who caused the event; in a workflow step the trigger's user, else the workflow's execution identity (a run started by a queue, a schedule or another workflow has no signed-in user, so use ToSpecifiedUsers there). 'ToSpecifiedUsers': the users in userAuthIds. 'ToAll': every app user connected to the project's in-app channel (project:{projectId}:inapp), never stored in the bell.")
    open var audience:String? = null

    /**
    * ToSpecifiedUsers only (required then): the users to reach, as user ids (usr_…). In a workflow step an entry may be a whole @Model.* binding — e.g. @Model.Request.userId or @Model.Steps.<id>.Output.userId — rendered when the step runs; a rendered value may be a comma list. A rendered value that is not a user id reaches no one and is listed in the step output's 'skipped'; when none is a user id the step fails (audience-invalid).
    */
    @DataMember
    @ApiMember(Description="ToSpecifiedUsers only (required then): the users to reach, as user ids (usr_…). In a workflow step an entry may be a whole @Model.* binding — e.g. @Model.Request.userId or @Model.Steps.<id>.Output.userId — rendered when the step runs; a rendered value may be a comma list. A rendered value that is not a user id reaches no one and is listed in the step output's 'skipped'; when none is a user id the step fails (audience-invalid).")
    open var userAuthIds:ArrayList<String>? = null

    /**
    * The event name the app listens for (dotted, e.g. picture.progress). Default in a workflow step: workflow.step.{stepId}. The app receives it as the envelope's eventName (SDK: on("picture.progress", …)).
    */
    @DataMember
    @ApiMember(Description="The event name the app listens for (dotted, e.g. picture.progress). Default in a workflow step: workflow.step.{stepId}. The app receives it as the envelope's eventName (SDK: on(\"picture.progress\", …)).")
    open var eventName:String? = null

    /**
    * The payload's 'type' the app switches on. Default: event.
    */
    @DataMember
    @ApiMember(Description="The payload's 'type' the app switches on. Default: event.")
    open var payloadType:String? = null

    /**
    * Reserved: not applied yet. Put the values the app needs in mappedTokens.
    */
    @DataMember
    @ApiMember(Description="Reserved: not applied yet. Put the values the app needs in mappedTokens.")
    open var payloadTemplate:String? = null

    /**
    * Also store the event in each recipient's notification inbox (the bell); the live copy then carries notificationId. Only for ToCurrentUser / ToSpecifiedUsers: a ToAll event is live only. Default false.
    */
    @DataMember
    @ApiMember(Description="Also store the event in each recipient's notification inbox (the bell); the live copy then carries notificationId. Only for ToCurrentUser / ToSpecifiedUsers: a ToAll event is live only. Default false.")
    open var persist:Boolean? = null

    /**
    * The values sent to the app: each { key, value, resolver: "NotSet" } (resolver is required) becomes payload.data.<key>, as text. A value may hold @Model.* bindings (rendered when the step runs). What the app receives: { channel: 'inapp', eventName, projectId, notificationId (persist only), createdAtUtc, payload: { type, data } }; a workflow step's data also has workflowId, runId and stepId; a trigger's data has sourceEvent.
    */
    @DataMember
    @ApiMember(Description="The values sent to the app: each { key, value, resolver: \"NotSet\" } (resolver is required) becomes payload.data.<key>, as text. A value may hold @Model.* bindings (rendered when the step runs). What the app receives: { channel: 'inapp', eventName, projectId, notificationId (persist only), createdAtUtc, payload: { type, data } }; a workflow step's data also has workflowId, runId and stepId; a trigger's data has sourceEvent.")
    open var mappedTokens:ArrayList<TokenMappingDto>? = null
}

@DataContract
open class GetTriggers : CodeMashListPaginationRequestBase()
{
    @DataMember
    open var schemaId:String? = null
}

@DataContract
open class GetTriggersResponse : ResponseBase()
{
}

@DataContract
open class EmailToAllUsersDeliverySettingsDto : EmailCampaignDeliverySettingsDto()
{
    @DataMember
    open var rolesNames:ArrayList<String>? = null

    @DataMember
    open var userTags:ArrayList<String>? = null
}

@DataContract
open class EmailToAccountUsersDeliverySettingsDto : EmailCampaignDeliverySettingsDto()
{
    @DataMember
    open var userRecipients:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var userCc:ArrayList<String>? = null

    @DataMember
    open var userBcc:ArrayList<String>? = null

    @DataMember
    open var singleEmailStrategy:Boolean? = null
}

@DataContract
open class EmailToUsersDeliverySettingsDto : EmailCampaignDeliverySettingsDto()
{
    @DataMember
    open var userRecipients:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var userCc:ArrayList<String>? = null

    @DataMember
    open var userBcc:ArrayList<String>? = null

    @DataMember
    open var singleEmailStrategy:Boolean? = null
}

@DataContract
open class EmailToEmailAddressesDeliverySettingsDto : EmailCampaignDeliverySettingsDto()
{
    @DataMember
    open var recipients:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var recipientsCc:ArrayList<String>? = null

    @DataMember
    open var recipientsBcc:ArrayList<String>? = null

    @DataMember
    open var singleEmailStrategy:Boolean? = null
}

@DataContract
open class EmailToCollectionRecordsDeliverySettingsDto : EmailCampaignDeliverySettingsDto()
{
    @DataMember
    open var fields:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var schemaName:String? = null

    @DataMember
    open var fieldType:CollectionEmailCampaignRecipientField? = null

    @DataMember
    open var roleNames:ArrayList<String>? = null

    @DataMember
    open var languages:ArrayList<String>? = null

    @DataMember
    open var recordIds:ArrayList<String>? = null
}

@DataContract
open class PushToAllUsersDeliverySettingsDto : PushCampaignDeliverySettingsDto()
{
    @DataMember
    open var rolesNames:ArrayList<String>? = null

    @DataMember
    open var userTags:ArrayList<String>? = null

    @DataMember
    open var platforms:ArrayList<PushDeviceDeliveryFamily>? = null
}

@DataContract
open class PushToUsersDeliverySettingsDto : PushCampaignDeliverySettingsDto()
{
    @DataMember
    open var recipients:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class PushToAccountUsersDeliverySettingsDto : PushCampaignDeliverySettingsDto()
{
    @DataMember
    open var recipients:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var platforms:ArrayList<PushDeviceDeliveryFamily>? = null
}

@DataContract
open class PushToCollectionRecordsDeliverySettingsDto : PushCampaignDeliverySettingsDto()
{
    @DataMember
    open var fields:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var fieldType:CollectionEmailCampaignRecipientField? = null

    @DataMember
    open var schemaName:String? = null

    @DataMember
    open var roleNames:ArrayList<String>? = null

    @DataMember
    open var languages:ArrayList<String>? = null

    @DataMember
    open var recordIds:ArrayList<String>? = null
}

@DataContract
open class PushToDevicesDeliverySettingsDto : PushCampaignDeliverySettingsDto()
{
    @DataMember
    open var devices:ArrayList<PushDeviceDeliveryTokenDto> = ArrayList<PushDeviceDeliveryTokenDto>()
}

@DataContract
open class SmsToAllUsersDeliverySettingsDto : SmsCampaignDeliverySettingsDto()
{
    @DataMember
    open var rolesNames:ArrayList<String>? = null

    @DataMember
    open var userTags:ArrayList<String>? = null
}

@DataContract
open class SmsToUsersDeliverySettingsDto : SmsCampaignDeliverySettingsDto()
{
    @DataMember
    open var recipients:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class SmsToAccountUsersDeliverySettingsDto : SmsCampaignDeliverySettingsDto()
{
    @DataMember
    open var recipients:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class SmsToCollectionRecordsDeliverySettingsDto : SmsCampaignDeliverySettingsDto()
{
    @DataMember
    open var fields:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var fieldType:CollectionEmailCampaignRecipientField? = null

    @DataMember
    open var schemaName:String? = null

    @DataMember
    open var roleNames:ArrayList<String>? = null

    @DataMember
    open var languages:ArrayList<String>? = null

    @DataMember
    open var recordIds:ArrayList<String>? = null
}

@DataContract
open class SmsToPhoneNumbersDeliverySettingsDto : SmsCampaignDeliverySettingsDto()
{
    @DataMember
    open var phoneNumbers:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class EmailToTriggerSubjectDeliverySettingsDto : EmailCampaignDeliverySettingsDto()
{
    @DataMember
    open var subjectAuthId:String? = null

    @DataMember
    open var subjectEmail:String? = null

    @DataMember
    open var subjectLanguage:String? = null
}

@DataContract
open class PushToTriggerSubjectDeliverySettingsDto : PushCampaignDeliverySettingsDto()
{
    @DataMember
    open var subjectAuthId:String? = null

    @DataMember
    open var subjectLanguage:String? = null
}

@DataContract
open class SmsToTriggerSubjectDeliverySettingsDto : SmsCampaignDeliverySettingsDto()
{
    @DataMember
    open var subjectAuthId:String? = null

    @DataMember
    open var subjectPhone:String? = null

    @DataMember
    open var subjectLanguage:String? = null
}

open class OpenAiLlmIntegrationDto : LlmIntegrationDto()
{
}

open class AnthropicLlmIntegrationDto : LlmIntegrationDto()
{
}

open class OllamaLlmIntegrationDto : LlmIntegrationDto()
{
}

open class GroqLlmIntegrationDto : LlmIntegrationDto()
{
}

open class GoogleLlmIntegrationDto : LlmIntegrationDto()
{
}

open class MistralLlmIntegrationDto : LlmIntegrationDto()
{
}

open class OpenRouterLlmIntegrationDto : LlmIntegrationDto()
{
}

open class GrokLlmIntegrationDto : LlmIntegrationDto()
{
}

open class DockerMcpIntegrationDto : McpIntegrationDto()
{
}

open class GoogleCalendarMcpIntegrationDto : McpIntegrationDto()
{
}

open class ObsidianMcpIntegrationDto : McpIntegrationDto()
{
}

open class AwsLambdaKeylessCodeIntegrationDto : CodeIntegrationDto()
{
    open var region:String? = null
    open var roleArn:String? = null
    open var authMode:CloudAuthMode? = null
}

open class AwsLambdaCrossAccountRoleCodeIntegrationDto : CodeIntegrationDto()
{
    open var region:String? = null
    open var roleArn:String? = null
    open var externalId:String? = null
    open var authMode:CloudAuthMode? = null
}

open class AwsLambdaIamCodeIntegrationDto : CodeIntegrationDto()
{
    open var region:String? = null
    open var authMode:CloudAuthMode? = null
}

open class AzureFunctionsCodeIntegrationDto : CodeIntegrationDto()
{
    open var functionAppName:String? = null
    open var resourceGroup:String? = null
    open var authMode:CloudAuthMode? = null
    open var subscriptionId:String? = null
    open var tenantId:String? = null
    open var clientId:String? = null
}

open class GoogleCloudFunctionsCodeIntegrationDto : CodeIntegrationDto()
{
    open var projectId:String? = null
    open var region:String? = null
    open var authMode:CloudAuthMode? = null
    open var projectNumber:String? = null
    open var poolId:String? = null
    open var providerId:String? = null
    open var serviceAccountEmail:String? = null
}

open class ComposioCodeIntegrationDto : CodeIntegrationDto()
{
}

open class AdyenPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var merchantAccount:String? = null
    open var environment:String? = null
    open var webhookId:String? = null
}

open class AppleInAppPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var webhookBundleId:String? = null
    open var merchantIdentifier:String? = null
    open var merchantDomain:String? = null
    open var displayName:String? = null
}

open class GoogleInAppPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var webhookPackageName:String? = null
    open var pushServiceAccountEmail:String? = null
    open var merchantId:String? = null
    open var merchantName:String? = null
    open var gateway:String? = null
    open var gatewayMerchantId:String? = null
    open var authMode:CloudAuthMode? = null
    open var projectNumber:String? = null
    open var poolId:String? = null
    open var providerId:String? = null
    open var serviceAccountEmail:String? = null
}

open class LemonSqueezyPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var storeId:String? = null
    open var isTestMode:Boolean? = null
}

open class MolliePaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var profileId:String? = null
    open var isTestMode:Boolean? = null
}

open class PaddlePaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var environment:String? = null
    open var clientSideToken:String? = null
}

open class PayPalPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var clientId:String? = null
    open var environment:String? = null
    open var brandName:String? = null
}

open class StripePaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var publishableKey:String? = null
    open var webhookEndpointId:String? = null
    open var defaultCurrency:String? = null
}

open class ShopifyPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var shopDomain:String? = null
}

open class WooCommercePaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var storeUrl:String? = null
}

open class MagentoPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var storeUrl:String? = null
}

open class BraintreePaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var merchantId:String? = null
    open var environment:String? = null
}

open class AuthorizeNetPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var merchantLoginId:String? = null
    open var environment:String? = null
}

open class CheckOutComPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var merchantAccount:String? = null
    open var environment:String? = null
}

open class WorldpayPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var merchantCode:String? = null
    open var environment:String? = null
}

open class MontonioPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var accessKey:String? = null
    open var isSandbox:Boolean? = null
    open var locale:String? = null
}

open class NeopayPaymentIntegrationDto : PaymentsIntegrationDto()
{
    open var projectId:String? = null
    open var isSandbox:Boolean? = null
    open var country:String? = null
    open var locale:String? = null
}

@DataContract
open class PaymentOrderEventDto
{
    @DataMember
    open var orderEventId:String? = null

    @DataMember
    open var event:String? = null

    @DataMember
    open var from:String? = null

    @DataMember
    open var to:String? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var order:PaymentOrderDto? = null

    @DataMember
    open var payment:PaymentEventDto? = null
}

open class AppleSignInMembershipIntegrationDto : MembershipIntegrationDto()
{
    open var teamId:String? = null
    open var appBundleId:String? = null
    open var serviceId:String? = null
}

open class GitHubMembershipIntegrationDto : MembershipIntegrationDto()
{
    open var clientId:String? = null
}

open class GoogleMembershipIntegrationDto : MembershipIntegrationDto()
{
    open var clientId:String? = null
    open var nativeClientIds:ArrayList<String> = ArrayList<String>()
}

open class MetaMembershipIntegrationDto : MembershipIntegrationDto()
{
    open var appId:String? = null
}

open class MicrosoftMembershipIntegrationDto : MembershipIntegrationDto()
{
    open var tenantId:String? = null
    open var clientId:String? = null
}

open class OktaMembershipIntegrationDto : MembershipIntegrationDto()
{
    open var domain:String? = null
    open var clientId:String? = null
}

open class XMembershipIntegrationDto : MembershipIntegrationDto()
{
    open var apiKey:String? = null
}

open class AmqpLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var host:String? = null
    open var port:Int? = null
    open var virtualHost:String? = null
    open var exchange:String? = null
    open var routingKey:String? = null
}

open class AwsKinesisLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var streamName:String? = null
    open var region:String? = null
}

open class AwsS3CrossAccountRoleLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var bucketName:String? = null
    open var region:String? = null
    open var roleArn:String? = null
    open var externalId:String? = null
}

open class AwsS3IamLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var bucketName:String? = null
    open var region:String? = null
}

open class AzureOtelLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var endpointUrl:String? = null
    open var resourceName:String? = null
}

open class DataDogLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var site:String? = null
    open var serviceName:String? = null
}

open class ElasticSearchLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var uri:String? = null
    open var index:String? = null
}

open class InternalKafkaLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var bootstrapServers:String? = null
    open var topic:String? = null
    open var securityProtocol:String? = null
}

open class KafkaLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var bootstrapServers:String? = null
    open var topic:String? = null
    open var securityProtocol:String? = null
}

open class KibanaLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var uri:String? = null
    open var spaceId:String? = null
}

open class LocalFileLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var rootPath:String? = null
}

open class MongoDbLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var databaseName:String? = null
}

open class NewRelicLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var region:String? = null
    open var serviceName:String? = null
}

open class PrometheusLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var endpointUrl:String? = null
    open var jobName:String? = null
}

open class SplunkLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var hecEndpointUrl:String? = null
    open var index:String? = null
}

open class AppleICloudFilesIntegrationDto : FilesIntegrationDto()
{
    open var containerIdentifier:String? = null
    open var relativePath:String? = null
}

open class AwsS3KeylessFilesIntegrationDto : FilesIntegrationDto()
{
    open var bucketName:String? = null
    open var region:String? = null
    open var roleArn:String? = null
    open var authMode:CloudAuthMode? = null
}

open class AwsS3CrossAccountRoleFilesIntegrationDto : FilesIntegrationDto()
{
    open var bucketName:String? = null
    open var region:String? = null
    open var roleArn:String? = null
    open var externalId:String? = null
    open var authMode:CloudAuthMode? = null
}

open class AwsS3IamFilesIntegrationDto : FilesIntegrationDto()
{
    open var bucketName:String? = null
    open var region:String? = null
    open var authMode:CloudAuthMode? = null
}

open class AzureBlobFilesIntegrationDto : FilesIntegrationDto()
{
    open var blobName:String? = null
    open var authMode:CloudAuthMode? = null
    open var storageAccount:String? = null
    open var tenantId:String? = null
    open var clientId:String? = null
}

open class DropBoxFilesIntegrationDto : FilesIntegrationDto()
{
    open var rootPath:String? = null
}

open class FtpFilesIntegrationDto : FilesIntegrationDto()
{
    open var host:String? = null
    open var port:Int? = null
    open var rootPath:String? = null
    open var useSsl:Boolean? = null
}

open class GoogleCloudFilesIntegrationDto : FilesIntegrationDto()
{
    open var bucketName:String? = null
    open var authMode:CloudAuthMode? = null
    open var projectNumber:String? = null
    open var poolId:String? = null
    open var providerId:String? = null
    open var serviceAccountEmail:String? = null
}

open class GoogleDriveFilesIntegrationDto : FilesIntegrationDto()
{
    open var rootFolderId:String? = null
}

open class LocalFilesIntegrationDto : FilesIntegrationDto()
{
    open var rootPath:String? = null
}

open class MongoDbConnectionStringIntegrationDto : DatabaseIntegrationDto()
{
    open var databaseName:String? = null
    open var authMode:CloudAuthMode? = null
    open var audience:String? = null
    open var projectViewId:String? = null
}

open class MongoDbAtlasFlexManagedIntegrationDto : DatabaseIntegrationDto()
{
    open var databaseName:String? = null
    open var norbixRegionCode:String? = null
    open var flexTierCode:String? = null
    open var status:IntegrationStatus? = null
    open var atlasProjectId:String? = null
    open var atlasClusterName:String? = null
    open var flexClusterId:String? = null
    open var failureReason:String? = null
}

open class BirdSmsIntegrationDto : SmsIntegrationDto()
{
    open var originator:String? = null
    open var region:String? = null
}

open class PlivoSmsIntegrationDto : SmsIntegrationDto()
{
    open var authId:String? = null
    open var fromPhoneNumber:String? = null
}

open class SinchSmsIntegrationDto : SmsIntegrationDto()
{
    open var servicePlanId:String? = null
    open var fromPhoneNumber:String? = null
}

open class TelesignSmsIntegrationDto : SmsIntegrationDto()
{
    open var customerId:String? = null
    open var fromSender:String? = null
}

open class TelnyxSmsIntegrationDto : SmsIntegrationDto()
{
    open var messagingProfileId:String? = null
    open var fromPhoneNumber:String? = null
}

open class TwilioSmsIntegrationDto : SmsIntegrationDto()
{
    open var accountSid:String? = null
    open var fromPhoneNumber:String? = null
    @DataMember
    open var deliveryEventsEnabled:Boolean? = null

    @DataMember
    open var statusCallbackUrl:String? = null
}

open class VonageSmsIntegrationDto : SmsIntegrationDto()
{
    open var apiKey:String? = null
    open var fromSender:String? = null
}

open class FakeSmsIntegrationDto : SmsIntegrationDto()
{
}

open class AndroidFirebasePushIntegrationDto : PushIntegrationDto()
{
    open var projectId:String? = null
    open var clientEmail:String? = null
    open var authMode:CloudAuthMode? = null
    open var projectNumber:String? = null
    open var poolId:String? = null
    open var providerId:String? = null
    open var serviceAccountEmail:String? = null
}

open class AppleApnsPushIntegrationDto : PushIntegrationDto()
{
    open var teamId:String? = null
    open var appBundleId:String? = null
    open var keyId:String? = null
    open var isProduction:Boolean? = null
}

open class ChromePluginPushIntegrationDto : PushIntegrationDto()
{
    open var extensionId:String? = null
    open var vapidPublicKey:String? = null
    open var subject:String? = null
}

open class ChromeWebPushIntegrationDto : PushIntegrationDto()
{
    open var vapidPublicKey:String? = null
    open var subject:String? = null
}

open class EdgeWebPushIntegrationDto : PushIntegrationDto()
{
    open var vapidPublicKey:String? = null
    open var subject:String? = null
}

open class FirefoxWebPushIntegrationDto : PushIntegrationDto()
{
    open var vapidPublicKey:String? = null
    open var subject:String? = null
}

open class SafariPushIntegrationDto : PushIntegrationDto()
{
    open var websitePushId:String? = null
}

open class FakePushIntegrationDto : PushIntegrationDto()
{
}

open class AwsKeylessEmailIntegrationDto : AwsSesEmailIntegrationDto()
{
    open var roleArn:String? = null
    open var authMode:CloudAuthMode? = null
}

open class AwsCrossAccountRoleEmailIntegrationDto : AwsSesEmailIntegrationDto()
{
    open var roleArn:String? = null
    open var externalId:String? = null
    open var authMode:CloudAuthMode? = null
}

open class AwsIamEmailIntegrationDto : AwsSesEmailIntegrationDto()
{
    open var authMode:CloudAuthMode? = null
}

open class MailGunEmailIntegrationDto : EmailIntegrationDto()
{
    open var domain:String? = null
    open var region:MailGunRegion? = null
}

open class SendGridEmailIntegrationDto : EmailIntegrationDto()
{
    open var deliveryEventsEnabled:Boolean? = null
    open var eventWebhookPublicKey:String? = null
}

open class SmtpEmailIntegrationDto : EmailIntegrationDto()
{
    open var hostName:String? = null
    open var port:Int? = null
}

@DataContract
open class AzureCommunicationEmailIntegrationDto : EmailIntegrationDto()
{
    @DataMember
    open var endpoint:String? = null

    @DataMember
    open var deliveryEventsEnabled:Boolean? = null

    @DataMember
    open var authMode:CloudAuthMode? = null

    @DataMember
    open var tenantId:String? = null

    @DataMember
    open var clientId:String? = null
}

open class FakeEmailIntegrationDto : EmailIntegrationDto()
{
}

open class WebhookIntegrationDto : IntegrationDto()
{
    open var isConfigured:Boolean? = null
    open var destinations:IReadOnlyList<WebhookDestinationDto>? = null
    open var extraHeaders:IReadOnlyDictionary<String, String>? = null
}

@DataContract
open class WebhookDestinationDto
{
    @DataMember
    open var viewId:String? = null

    @DataMember
    open var destinationName:String? = null

    @DataMember
    open var endpointUrl:String? = null

    @DataMember
    open var selectedEvents:IReadOnlyList<String>? = null

    @DataMember
    open var extraHeaders:IReadOnlyDictionary<String, String>? = null

    @DataMember
    open var isEnabled:Boolean? = null
}

@DataContract
open class SchedulerTaskDto
{
    @DataMember
    open var projectId:String? = null

    @DataMember
    open var taskId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var cron:String? = null

    @DataMember
    @SerializedName("type") open var Type:SchedulerTaskType? = null

    @DataMember
    open var payloadJson:String? = null

    @DataMember
    open var initiatorId:String? = null

    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var stopOnError:Boolean? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var createdAtUnix:Long? = null

    @DataMember
    open var updatedAtUnix:Long? = null

    @DataMember
    open var endsAtUnix:Long? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var executionIdentity:ExecutionIdentitySummaryDto? = null

    @DataMember
    open var hasEnded:Boolean? = null

    @DataMember
    open var isFailing:Boolean? = null

    @DataMember
    open var lastFailureReason:String? = null

    @DataMember
    open var lastFailedAtUnix:Long? = null
}

open class EmailCampaignSchedulerTaskRequest : SchedulerTaskRequest()
{
    @SerializedName("type") override var Type:SchedulerTaskType? = null
    open var campaign:EmailCampaignRequest? = null
    open var databaseIntegrationId:String? = null
}

open class SmsCampaignSchedulerTaskRequest : SchedulerTaskRequest()
{
    @SerializedName("type") override var Type:SchedulerTaskType? = null
    open var campaign:CreateSmsCampaignRequest? = null
    open var databaseIntegrationId:String? = null
}

open class PushCampaignSchedulerTaskRequest : SchedulerTaskRequest()
{
    @SerializedName("type") override var Type:SchedulerTaskType? = null
    open var campaign:PushCampaignRequest? = null
    open var databaseIntegrationId:String? = null
}

open class MongoDbAggregateDto : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var schemaViewId:String? = null

    @DataMember
    open var pipeline:String? = null

    @DataMember
    open var joinedCollections:ArrayList<String>? = null
}

@DataContract
open class MarketplaceIntegrationDto : IntegrationDto()
{
    @DataMember
    open var listingViewId:String? = null

    @DataMember
    open var transport:MarketplaceTransport? = null

    @DataMember
    open var vendor:String? = null

    @DataMember
    open var category:MarketplaceCategory? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var config:IReadOnlyDictionary<String, String>? = null

    @DataMember
    open var lastValidationSteps:ArrayList<MarketplaceValidationStepResultDto>? = null

    @DataMember
    open var signedIn:Boolean? = null

    @DataMember
    open var signedInBy:String? = null

    @DataMember
    open var signedInAt:Date? = null

    @DataMember
    open var tokenExpiresAt:Date? = null

    @DataMember
    open var composioToolkitVersion:String? = null
}

@DataContract
open class MarketplaceFunctionDto : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var integrationViewId:String? = null

    @DataMember
    open var functionKey:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var requestTemplate:String? = null

    @DataMember
    open var arguments:HashMap<String,String> = HashMap<String,String>()

    @DataMember
    open var inputs:ArrayList<MarketplaceFunctionParameterDto> = ArrayList<MarketplaceFunctionParameterDto>()

    @DataMember
    open var mappedTokens:ArrayList<TokenMappingDto> = ArrayList<TokenMappingDto>()
}

@DataContract
open class MarketplaceListingDto : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var slug:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var vendor:String? = null

    @DataMember
    open var category:MarketplaceCategory? = null

    @DataMember
    open var transport:MarketplaceTransport? = null

    @DataMember
    open var source:MarketplaceListingSource? = null

    @DataMember
    open var sourceRef:MarketplaceListingSourceRefDto? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var iconUrl:String? = null

    @DataMember
    open var documentationUrl:String? = null

    @DataMember
    open var videoUrl:String? = null

    @DataMember
    open var availability:MarketplaceAvailability? = null

    @DataMember
    open var connectSteps:IReadOnlyList<String>? = null

    @DataMember
    open var oAuthRedirectUrl:String? = null

    @DataMember
    open var oAuthSignIn:Boolean? = null

    @DataMember
    open var oAuthInstallAppReady:Boolean? = null

    @DataMember
    open var kind:MarketplaceListingKind? = null

    @DataMember
    open var workflow:MarketplaceWorkflowTemplateDto? = null

    @DataMember
    open var isOfficial:Boolean? = null

    @DataMember
    open var tags:IReadOnlyList<String>? = null

    @DataMember
    open var specVersion:Int? = null

    @DataMember
    open var configFields:IReadOnlyList<MarketplaceFieldDefinitionDto>? = null

    @DataMember
    open var secretFields:IReadOnlyList<MarketplaceFieldDefinitionDto>? = null

    @DataMember
    open var installForm:MarketplaceInstallFormDto? = null

    @DataMember
    open var validationSteps:IReadOnlyList<MarketplaceValidationStepDto>? = null

    @DataMember
    open var functions:IReadOnlyList<MarketplaceFunctionDefinitionDto>? = null
}

@DataContract
open class MarketplaceFunctionDefinitionDto
{
    @DataMember
    open var definitionId:String? = null

    @DataMember
    open var functionKey:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var group:String? = null

    @DataMember
    open var sources:IReadOnlyList<String>? = null

    @DataMember
    open var formKind:MarketplaceFormKind? = null

    @DataMember
    open var inputs:IReadOnlyList<MarketplaceFunctionParameterDto>? = null

    @DataMember
    open var parameters:IReadOnlyList<MarketplaceFunctionParameterDto>? = null

    @DataMember
    open var requestSchema:String? = null

    @DataMember
    open var requestTemplate:String? = null

    @DataMember
    open var request:MarketplaceHttpRequestSpecDto? = null

    @DataMember
    open var defaultTokenMappings:ArrayList<TokenMappingDto> = ArrayList<TokenMappingDto>()
}

@DataContract
open class MarketplaceFunctionParameterDto
{
    @DataMember
    open var name:String? = null

    @DataMember
    @SerializedName("type") open var Type:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var isRequired:Boolean? = null

    @DataMember
    open var defaultValue:String? = null
}

open class AdminPortalModuleDto
{
    open var key:String? = null
    open var displayName:String? = null
    open var enabled:Boolean? = null
}

open class UserMessageEntryWireDto : AiChatEntryWireDto()
{
    override var kind:String? = null
    open var text:String? = null
    open var attachments:ArrayList<AiChatEntryAttachmentWireDto> = ArrayList<AiChatEntryAttachmentWireDto>()
}

open class AssistantTextEntryWireDto : AiChatEntryWireDto()
{
    override var kind:String? = null
    open var text:String? = null
    open var isStreaming:Boolean? = null
    open var sources:ArrayList<AiChatEntrySourceWireDto> = ArrayList<AiChatEntrySourceWireDto>()
}

open class AssistantQuestionEntryWireDto : AiChatEntryWireDto()
{
    override var kind:String? = null
    open var questions:ArrayList<AiChatQuestionWireDto> = ArrayList<AiChatQuestionWireDto>()
    open var status:String? = null
    open var scope:String? = null
    open var gate:AiChatGateResultWireDto? = null
}

open class UserAnswerEntryWireDto : AiChatEntryWireDto()
{
    override var kind:String? = null
    open var answers:HashMap<String,String> = HashMap<String,String>()
}

open class PlanEntryWireDto : AiChatEntryWireDto()
{
    override var kind:String? = null
    open var goal:String? = null
    open var steps:ArrayList<AiChatPlanStepWireDto> = ArrayList<AiChatPlanStepWireDto>()
    open var status:String? = null
    open var gate:AiChatGateResultWireDto? = null
    open var difficulty:Int? = null
    open var difficultyReason:String? = null
    open var deltaOf:String? = null
}

open class UserDecisionEntryWireDto : AiChatEntryWireDto()
{
    override var kind:String? = null
    open var decision:String? = null
    open var comment:String? = null
}

open class RunStepEntryWireDto : AiChatEntryWireDto()
{
    override var kind:String? = null
    open var n:Int? = null
    open var tool:String? = null
    open var title:String? = null
    open var status:String? = null
    open var resultSummary:String? = null
    open var error:String? = null
    open var log:ArrayList<AiChatStepLogLineWireDto> = ArrayList<AiChatStepLogLineWireDto>()
}

open class ActionPendingEntryWireDto : AiChatEntryWireDto()
{
    override var kind:String? = null
    open var tool:String? = null
    open var argumentsJson:String? = null
    open var status:String? = null
}

open class NoticeEntryWireDto : AiChatEntryWireDto()
{
    override var kind:String? = null
    open var text:String? = null
    open var level:String? = null
}

open class ConversationSnapshotEntryWireDto : AiChatEntryWireDto()
{
    override var kind:String? = null
    open var snapshotId:String? = null
    open var coversUpToSeq:Long? = null
}

@DataContract
open class FunctionRefDto
{
    @DataMember
    open var integrationId:String? = null

    @DataMember
    open var provider:CodeProvider? = null

    @DataMember
    open var functionId:String? = null

    @DataMember
    open var qualifier:String? = null

    @DataMember
    open var displayName:String? = null
}

@DataContract
open class CodeFunctionEventDto
{
    @DataMember
    open var specVersion:String? = null

    @DataMember
    open var id:String? = null

    @DataMember
    open var eventId:String? = null

    @DataMember
    open var event:String? = null

    @DataMember
    open var source:CodeFunctionSource? = null

    @DataMember
    open var createdOn:Date? = null

    @DataMember
    open var context:CodeFunctionContextDto? = null

    @DataMember
    @SerializedName("data") open var Data:CodeFunctionDataDto? = null

    @DataMember
    open var config:HashMap<String,Object>? = null
}

@DataContract
open class CodeFunctionContextDto
{
    @DataMember
    open var accountId:String? = null

    @DataMember
    open var projectId:String? = null

    @DataMember
    open var environment:String? = null

    @DataMember
    open var region:String? = null

    @DataMember
    open var hubUrl:String? = null

    @DataMember
    open var apiUrl:String? = null

    @DataMember
    open var echoUrl:String? = null

    @DataMember
    open var triggerId:String? = null

    @DataMember
    open var taskId:String? = null

    @DataMember
    open var correlationId:String? = null

    @DataMember
    open var caller:CodeFunctionCallerDto? = null

    @DataMember
    open var runAs:CodeFunctionRunAsDto? = null

    @DataMember
    open var workflowId:String? = null

    @DataMember
    open var runId:String? = null

    @DataMember
    open var stepId:String? = null
}

@DataContract
open class CodeFunctionCallerDto
{
    @DataMember
    open var userId:String? = null

    @DataMember
    open var email:String? = null

    @DataMember
    open var kind:CodeFunctionCallerKind? = null
}

@DataContract
open class CodeFunctionRunAsDto
{
    @DataMember
    open var userId:String? = null

    @DataMember
    open var accessToken:String? = null

    @DataMember
    open var expiresAt:Date? = null
}

@DataContract
open class CodeFunctionDataDto
{
    @DataMember
    open var database:DatabaseRecordChangeDto? = null

    @DataMember
    open var user:UserChangeDto? = null

    @DataMember
    open var file:FileChangeDto? = null

    @DataMember
    open var payment:PaymentFactDto? = null

    @DataMember
    open var order:PaymentOrderEventDto? = null

    @DataMember
    open var ai:AiUsageEventDto? = null

    @DataMember
    open var task:ScheduledTaskInfoDto? = null

    @DataMember
    open var payload:HashMap<String,Object>? = null

    @DataMember
    open var marketplace:MarketplaceFunctionCallDto? = null

    @DataMember
    open var workflow:WorkflowStepInfoDto? = null
}

@DataContract
open class DatabaseRecordChangeDto
{
    @DataMember
    open var collection:String? = null

    @DataMember
    open var schemaId:String? = null

    @DataMember
    open var schemaVersion:Int? = null

    @DataMember
    open var recordId:String? = null

    @DataMember
    open var old:HashMap<String,Object>? = null

    @DataMember
    @SerializedName("new") open var New:HashMap<String,Object>? = null

    @DataMember
    open var truncated:Boolean? = null

    @DataMember
    open var oldRef:DocumentRefDto? = null

    @DataMember
    open var newRef:DocumentRefDto? = null

    @DataMember
    open var records:DatabaseRecordsBatchDto? = null
}

@DataContract
open class UserChangeDto
{
    @DataMember
    open var userId:String? = null

    @DataMember
    open var old:HashMap<String,Object>? = null

    @DataMember
    @SerializedName("new") open var New:HashMap<String,Object>? = null
}

@DataContract
open class FileChangeDto
{
    @DataMember
    open var old:HashMap<String,Object>? = null

    @DataMember
    @SerializedName("new") open var New:HashMap<String,Object>? = null

    @DataMember
    open var path:String? = null
}

@DataContract
open class PaymentFactDto
{
    @DataMember
    open var integrationId:String? = null

    @DataMember
    open var provider:String? = null

    @DataMember
    open var providerEventId:String? = null

    @DataMember
    open var orderId:String? = null

    @DataMember
    open var eventName:String? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var amountMinor:Long? = null

    @DataMember
    open var currency:String? = null

    @DataMember
    open var externalIds:HashMap<String,String>? = null

    @DataMember
    open var occurredOn:Date? = null

    @DataMember
    open var receivedOn:Date? = null
}

@DataContract
open class AiUsageEventDto
{
    @DataMember
    open var payload:HashMap<String,Object> = HashMap<String,Object>()

    @DataMember
    open var targetUserId:String? = null
}

@DataContract
open class ScheduledTaskInfoDto
{
    @DataMember
    open var taskId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var firedAt:Date? = null
}

open class FakeCodeIntegrationDto : CodeIntegrationDto()
{
}

open class FakeCodeIntegrationRequest : CodeIntegrationRequest()
{
    override var provider:CodeProvider? = null
}

open class ComposioCodeIntegrationRequest : CodeIntegrationRequest()
{
    override var provider:CodeProvider? = null
    open var apiKey:String? = null
}

open class CodeFunctionSchedulerTaskRequest : SchedulerTaskRequest()
{
    @SerializedName("type") override var Type:SchedulerTaskType? = null
    open var functionRef:FunctionRefDto? = null
    open var invocationType:CodeInvocationType? = null
    open var config:String? = null
    open var mappedTokens:ArrayList<TokenMappingDto>? = null
}

open class MarketplaceFunctionSchedulerTaskRequest : SchedulerTaskRequest()
{
    @SerializedName("type") override var Type:SchedulerTaskType? = null
    open var functionId:String? = null
    open var payload:HashMap<String,String>? = null
}

open class WorkflowSchedulerTaskRequest : SchedulerTaskRequest()
{
    @SerializedName("type") override var Type:SchedulerTaskType? = null
    open var workflowRef:String? = null
    open var payload:HashMap<String,String>? = null
}

open class WebhookSchedulerTaskRequest : SchedulerTaskRequest()
{
    @SerializedName("type") override var Type:SchedulerTaskType? = null
    open var destinationId:String? = null
    open var payload:HashMap<String,String>? = null
}

open class AwsCloudWatchLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    open var region:String? = null
    open var logGroup:String? = null
    open var logStream:String? = null
    /**
    * Keyless (the default when omitted; no stored secret) or AccessKey (a stored IAM access key, less secure).
    */
    @ApiMember(Description="Keyless (the default when omitted; no stored secret) or AccessKey (a stored IAM access key, less secure).")
    open var authMode:CloudAuthMode? = null

    /**
    * Keyless: the ARN of the role that trusts this integration's Norbix token (arn:aws:iam::<account>:role/<name>).
    */
    @ApiMember(Description="Keyless: the ARN of the role that trusts this integration's Norbix token (arn:aws:iam::<account>:role/<name>).")
    open var roleArn:String? = null

    /**
    * AccessKey: the IAM access key id.
    */
    @ApiMember(Description="AccessKey: the IAM access key id.")
    open var accessKey:String? = null

    /**
    * AccessKey: the IAM secret access key.
    */
    @ApiMember(Description="AccessKey: the IAM secret access key.")
    open var secretKey:String? = null

    /**
    * AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).
    */
    @ApiMember(Description="AccessKey: true = I accept that Norbix stores this long-lived secret (required with AuthMode AccessKey; may be omitted otherwise).")
    open var acceptKeyRisk:Boolean? = null
}

open class AwsCloudWatchLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var region:String? = null
    open var logGroup:String? = null
    open var logStream:String? = null
    open var authMode:CloudAuthMode? = null
    open var roleArn:String? = null
}

open class AzureMonitorLogsLoggingIntegrationRequest : LoggingIntegrationRequest()
{
    override var provider:LoggingProvider? = null
    /**
    * Keyless, or omit it. This destination has no other mode.
    */
    @ApiMember(Description="Keyless, or omit it. This destination has no other mode.")
    open var authMode:CloudAuthMode? = null

    /**
    * The Entra tenant id of the managed identity.
    */
    @ApiMember(Description="The Entra tenant id of the managed identity.")
    open var tenantId:String? = null

    /**
    * The managed identity's client id.
    */
    @ApiMember(Description="The managed identity's client id.")
    open var clientId:String? = null

    /**
    * The data collection rule's logs ingestion endpoint or a data collection endpoint: https://<name>.ingest.monitor.azure.com.
    */
    @ApiMember(Description="The data collection rule's logs ingestion endpoint or a data collection endpoint: https://<name>.ingest.monitor.azure.com.")
    open var ingestionEndpoint:String? = null

    /**
    * The data collection rule's immutable id: dcr- and 32 hex digits.
    */
    @ApiMember(Description="The data collection rule's immutable id: dcr- and 32 hex digits.")
    open var dataCollectionRuleId:String? = null

    /**
    * The rule's stream: Custom-<table>_CL.
    */
    @ApiMember(Description="The rule's stream: Custom-<table>_CL.")
    open var streamName:String? = null
}

open class AzureMonitorLogsLoggingIntegrationDto : LoggingIntegrationDto()
{
    open var ingestionEndpoint:String? = null
    open var dataCollectionRuleId:String? = null
    open var streamName:String? = null
    open var tenantId:String? = null
    open var clientId:String? = null
    open var authMode:CloudAuthMode? = null
}

@DataContract
open class QuickConnectProviderDto
{
    @DataMember
    open var module:String? = null

    @DataMember
    open var provider:String? = null

    @DataMember
    open var available:Boolean? = null

    @DataMember
    open var callbackKind:String? = null

    @DataMember
    open var requiredInputs:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var modes:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var redirectUrl:String? = null

    @DataMember
    open var platformWebhookUrls:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class QuickConnectTargetDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var detail:String? = null
}

open class PaymentsIntegrationConnectionDto
{
    open var provider:String? = null
    open var accountId:String? = null
    open var accountName:String? = null
    open var connectedBy:String? = null
    open var connectedAtUtc:Date? = null
    open var isConnected:Boolean? = null
    open var disconnectedAtUtc:Date? = null
    open var disconnectReason:String? = null
}

open class StringFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var format:String? = null

    @DataMember
    open var pattern:String? = null

    @DataMember
    open var minLength:Int? = null

    @DataMember
    open var maxLength:Int? = null

    @DataMember
    open var translateOptions:IReadOnlyDictionary<String, String>? = null

    @DataMember
    @SerializedName("default") open var Default:String? = null

    @DataMember
    open var unique:Boolean? = null
}

open class DecimalFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var minimum:BigDecimal? = null

    @DataMember
    open var maximum:BigDecimal? = null

    @DataMember
    open var multipleOf:BigDecimal? = null

    @DataMember
    @SerializedName("default") open var Default:BigDecimal? = null

    @DataMember
    open var unique:Boolean? = null
}

open class CurrencyFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var allowedCurrencies:IReadOnlyList<String>? = null

    @DataMember
    open var multipleOf:BigDecimal? = null

    @DataMember
    open var minimum:BigDecimal? = null

    @DataMember
    open var maximum:BigDecimal? = null

    @DataMember
    @SerializedName("default") open var Default:CurrencyDefaultDto? = null
}

open class BooleanFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    @SerializedName("default") open var Default:Boolean? = null
}

open class DateFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var minimum:Long? = null

    @DataMember
    open var maximum:Long? = null

    @DataMember
    @SerializedName("default") open var Default:Long? = null
}

open class IntegerFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var minimum:Long? = null

    @DataMember
    open var maximum:Long? = null

    @DataMember
    @SerializedName("default") open var Default:Long? = null

    @DataMember
    open var unique:Boolean? = null
}

open class GeolocationFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var allowedTypes:IReadOnlyList<String>? = null
}

open class TagsFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var minItems:Int? = null

    @DataMember
    open var maxItems:Int? = null

    @DataMember
    @SerializedName("default") open var Default:IReadOnlyList<String>? = null
}

open class FileFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var storages:IReadOnlyList<String>? = null

    @DataMember
    open var minItems:Int? = null

    @DataMember
    open var maxItems:Int? = null

    @DataMember
    open var allowedFileType:String? = null

    @DataMember
    open var maxSizeMb:BigDecimal? = null
}

open class TaxonomySelectionFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var taxonomyId:String? = null

    @DataMember
    open var multiple:Boolean? = null

    @DataMember
    open var displayField:String? = null
}

open class CollectionSelectionFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var collectionId:String? = null

    @DataMember
    open var displayField:String? = null

    @DataMember
    open var multiple:Boolean? = null
}

open class UserSelectionFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var multiple:Boolean? = null

    @DataMember
    open var displayField:String? = null
}

open class RoleSelectionFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var multiple:Boolean? = null

    @DataMember
    open var displayField:String? = null
}

open class EnumSelectionFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var values:IReadOnlyList<String>? = null

    @DataMember
    open var multiple:Boolean? = null

    @DataMember
    @SerializedName("default") open var Default:IReadOnlyList<String>? = null
}

open class ObjectFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var properties:IReadOnlyList<JsonSchemaFieldDto>? = null

    @DataMember
    open var required:IReadOnlyList<String>? = null
}

open class ArrayFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var items:JsonSchemaFieldDto? = null

    @DataMember
    open var minItems:Int? = null

    @DataMember
    open var maxItems:Int? = null

    @DataMember
    open var uniqueItems:Boolean? = null
}

open class JsonFieldDto : JsonSchemaFieldDto()
{
    @DataMember
    open var maxBytes:Int? = null
}

@DataContract(Namespace="http://codemash.io/types/")
open class RequestBase : IVersionBasedRequest, IHasCorrelationIdRequest
{
    /**
    * TimeZone
    */
    @DataMember
    @ApiMember(DataType="string", Description="TimeZone", Name="TimeZoneId", ParameterType="header")
    open var timeZoneId:String? = null

    /**
    * The CodeMash API version used to fetch data from the API. If not specified, the last version will be used.  E.g.: v3
    */
    @DataMember
    @ApiMember(DataType="string", Description="The CodeMash API version used to fetch data from the API. If not specified, the last version will be used.  E.g.: v3", IsRequired=true, Name="version", ParameterType="path")
    override var version:String? = null

    /**
    * CorrelationId for each request
    */
    @DataMember
    @ApiMember(DataType="string", Description="CorrelationId for each request", Name="CorrelationId", ParameterType="header")
    override var correlationId:UUID? = null
}

interface IVersionBasedRequest
{
    var version:String?
}

interface IHasCorrelationIdRequest
{
    var correlationId:UUID?
}

interface IHasEnv
{
    var env:String?
}

enum class TriggerType
{
    Membership,
    Schema,
    Files,
    Payments,
    Ai,
}

@DataContract
open class TriggerActionDto
{
    @DataMember
    @SerializedName("type") open var Type:TriggerActionType? = null

    @DataMember
    open var integrationId:String? = null
}

@DataContract(Namespace="http://codemash.io/types/")
open class CodeMashRequestBase : RequestBase(), IHasProjectId, IHasEnv
{
    /**
    * ID of your project. Can be passed in a header as norbix-project-id.
    */
    @DataMember
    @ApiMember(DataType="string", Description="ID of your project. Can be passed in a header as norbix-project-id.", IsRequired=true, Name="norbix-project-id", ParameterType="header")
    override var projectId:String? = null

    /**
    * Target environment for this request (e.g. TEST, STAGING). Optional — when omitted the request runs against PROD. Can be passed in a header as norbix-env.
    */
    @DataMember
    @ApiMember(DataType="string", Description="Target environment for this request (e.g. TEST, STAGING). Optional — when omitted the request runs against PROD. Can be passed in a header as norbix-env.", Name="norbix-env", ParameterType="header")
    override var env:String? = null
}

interface IHasProjectId
{
    var projectId:String?
}

open class CodeMashListPaginationRequestBase : RequestBase(), IHasProjectId, IHasEnv
{
    /**
    * ID of your project. Can be passed in a header as norbix-project-id.
    */
    @DataMember
    @ApiMember(DataType="string", Description="ID of your project. Can be passed in a header as norbix-project-id.", IsRequired=true, Name="norbix-project-id", ParameterType="header")
    override var projectId:String? = null

    /**
    * Target environment for this request (e.g. TEST, STAGING). Optional — when omitted the request runs against PROD. Can be passed in a header as norbix-env.
    */
    @DataMember
    @ApiMember(DataType="string", Description="Target environment for this request (e.g. TEST, STAGING). Optional — when omitted the request runs against PROD. Can be passed in a header as norbix-env.", Name="norbix-env", ParameterType="header")
    override var env:String? = null

    /**
    * Cursor token — fetch the page AFTER this item.
    */
    @DataMember
    @ApiMember(DataType="string", Description="Cursor token — fetch the page AFTER this item.", Name="startingAfter", ParameterType="query")
    open var startingAfter:String? = null

    /**
    * Cursor token — fetch the page BEFORE this item.
    */
    @DataMember
    @ApiMember(DataType="string", Description="Cursor token — fetch the page BEFORE this item.", Name="endingBefore", ParameterType="query")
    open var endingBefore:String? = null

    /**
    * Amount of records to return.
    */
    @DataMember
    @ApiMember(DataType="integer", Description="Amount of records to return.", Format="int32", Name="pageSize", ParameterType="query")
    open var pageSize:Int? = null
}

enum class ManagedServiceBundle
{
    Starter,
    Growth,
    Scale,
}

enum class SubscriptionBillingPeriod
{
    Monthly,
    Annual,
}

enum class SubscriptionType
{
    ManagedService,
    License,
}

interface IHasAccountId
{
    var accountId:String?
}

@DataContract
open class GroupDefinitionDto : TagDefinitionBaseDto()
{
}

enum class CommunicationChannel
{
    Transactional,
    Marketing,
    System,
}

@DataContract
open class TagDefinitionDto : TagDefinitionBaseDto()
{
    @DataMember
    open var defaultDelivery:HashMap<DeliveryChannel,Boolean> = HashMap<DeliveryChannel,Boolean>()
}

open class DatabaseIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:DatabaseProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
}

@DataContract
open class PromotionIntegrationChoiceDto
{
    /**
    * The SOURCE integration id (int_…), as listed in the preview's integrations[].id.
    */
    @DataMember
    @ApiMember(Description="The SOURCE integration id (int_…), as listed in the preview's integrations[].id.", IsRequired=true)
    open var id:String? = null

    /**
    * 'seed' = copy the integration (with its secret) into the target; 'skip' = leave it out; 'map' = point the promoted content at an existing target integration of the same module (mapToId).
    */
    @DataMember
    @ApiMember(Description="'seed' = copy the integration (with its secret) into the target; 'skip' = leave it out; 'map' = point the promoted content at an existing target integration of the same module (mapToId).", IsRequired=true)
    open var action:String? = null

    /**
    * Only for 'map': the TARGET integration id (same module), from the preview's integrations[].targets[].id.
    */
    @DataMember
    @ApiMember(Description="Only for 'map': the TARGET integration id (same module), from the preview's integrations[].targets[].id.")
    open var mapToId:String? = null
}

enum class ProjectHealthSeverity
{
    Warning,
    Error,
}

@Flags()
enum class ApplicationModule(val value:Int)
{
    @SerializedName("0") Account(0),
    @SerializedName("1") Membership(1),
    @SerializedName("2") Database(2),
    @SerializedName("4") Files(4),
    @SerializedName("8") Code(8),
    @SerializedName("16") Email(16),
    @SerializedName("32") Push(32),
    @SerializedName("64") Payment(64),
    @SerializedName("128") Scheduler(128),
    @SerializedName("256") Logging(256),
    @SerializedName("512") ServerEvents(512),
    @SerializedName("1024") Ai(1024),
    @SerializedName("2048") Sms(2048),
    @SerializedName("4096") Project(4096),
    @SerializedName("8192") Compliance(8192),
    @SerializedName("16384") Contacts(16384),
    @SerializedName("32768") Marketplace(32768),
    @SerializedName("65536") Diagnostics(65536),
}

@DataContract
open class AiPlanDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var allowedAssistantIds:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var allowedModels:ArrayList<AiPlanModelDto> = ArrayList<AiPlanModelDto>()

    @DataMember
    open var quotaUnit:AiPlanQuotaUnit? = null

    @DataMember
    open var monthlyQuota:Long? = null

    @DataMember
    open var features:AiPlanFeaturesDto? = null

    @DataMember
    open var quotaReachedMessage:String? = null
}

@DataContract
open class AiPlanRoleAssignmentDto
{
    @DataMember
    open var roleId:String? = null

    @DataMember
    open var planId:String? = null
}

open class ProjectAiAssistantRequestBase : CodeMashRequestBase()
{
    /**
    * Name shown to end users. Required, at most 100 characters, unique in the project.
    */
    @ApiMember(Description="Name shown to end users. Required, at most 100 characters, unique in the project.")
    open var name:String? = null

    /**
    * First message end users see. Public. At most 2 000 characters.
    */
    @ApiMember(Description="First message end users see. Public. At most 2 000 characters.")
    open var welcomeMessage:String? = null

    /**
    * Instructions for the model. Never shown to end users. At most 20 000 characters.
    */
    @ApiMember(Description="Instructions for the model. Never shown to end users. At most 20 000 characters.")
    open var systemPrompt:String? = null

    /**
    * Own-scope toolsets the assistant may use: own:records (the user's own database records), own:profile (their profile), own:preferences (their marketing preferences), own:knowledge (the assistant may search the user's own and the project-wide knowledge). Any other name is refused.
    */
    @ApiMember(Description="Own-scope toolsets the assistant may use: own:records (the user's own database records), own:profile (their profile), own:preferences (their marketing preferences), own:knowledge (the assistant may search the user's own and the project-wide knowledge). Any other name is refused.")
    open var toolsets:ArrayList<String>? = null

    /**
    * The assistant's own LLM integration id (int_…). Empty = the project's default LLM.
    */
    @ApiMember(Description="The assistant's own LLM integration id (int_…). Empty = the project's default LLM.")
    open var llmIntegrationId:String? = null

    /**
    * Model name. Empty = the integration's default model.
    */
    @ApiMember(Description="Model name. Empty = the integration's default model.")
    open var model:String? = null

    /**
    * True to let the assistant remember facts about the end user across chats.
    */
    @ApiMember(Description="True to let the assistant remember facts about the end user across chats.")
    open var memoryEnabled:Boolean? = null

    /**
    * Knowledge the assistant retrieves from before each answer and cites as [n]: record (records of schemas with embed on), file (uploaded files, when the project embeds them), message (the user's earlier chats, assistants with memory). Empty = no automatic retrieval.
    */
    @ApiMember(Description="Knowledge the assistant retrieves from before each answer and cites as [n]: record (records of schemas with embed on), file (uploaded files, when the project embeds them), message (the user's earlier chats, assistants with memory). Empty = no automatic retrieval.")
    open var ragSourceIds:ArrayList<String>? = null

    /**
    * Best relevance (0–1) below which the answer says the knowledge does not match strongly. Empty = 0.5; 0 = never.
    */
    @ApiMember(Description="Best relevance (0–1) below which the answer says the knowledge does not match strongly. Empty = 0.5; 0 = never.")
    open var weakMatchThreshold:Double? = null

    /**
    * AI plan (quota) id. Optional.
    */
    @ApiMember(Description="AI plan (quota) id. Optional.")
    open var planId:String? = null

    /**
    * True to make this the project's default assistant; the previous default stops being default.
    */
    @ApiMember(Description="True to make this the project's default assistant; the previous default stops being default.")
    open var isDefault:Boolean? = null
}

@DataContract
open class FileResourceRefDto
{
    @DataMember(Order=1)
    open var resource:FileResourceDto? = null

    @DataMember(Order=2)
    open var integrationId:String? = null

    @DataMember(Order=3)
    open var provider:FileProvider? = null

    @DataMember(Order=4)
    open var path:String? = null

    @DataMember(Order=5)
    open var publicUrl:String? = null

    @DataMember(Order=6)
    open var isPublic:Boolean? = null
}

open class TeamMemberRoleInput
{
    /**
    * Account role id (acc_…_nr_…) or its template id (GUID), as get_account_team_roles lists it.
    */
    @ApiMember(Description="Account role id (acc_…_nr_…) or its template id (GUID), as get_account_team_roles lists it.", IsRequired=true)
    open var roleId:String? = null

    /**
    * Environment names the role applies in, e.g. ["TEST"]. Empty or omitted = every environment.
    */
    @ApiMember(Description="Environment names the role applies in, e.g. [\"TEST\"]. Empty or omitted = every environment.")
    open var environments:ArrayList<String>? = null

    /**
    * Project ids (pr_…) the role applies to. Empty or omitted = every project. Not allowed on the Account Administrator role.
    */
    @ApiMember(Description="Project ids (pr_…) the role applies to. Empty or omitted = every project. Not allowed on the Account Administrator role.")
    open var projects:ArrayList<String>? = null
}

@DataContract
open class AiProjectRoleIdsDto
{
    @DataMember
    open var projectId:String? = null

    @DataMember
    open var roleIds:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class RoleEnvironmentsDto
{
    @DataMember
    open var roleId:String? = null

    @DataMember
    open var environments:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class ImportUserRowDto
{
    @DataMember(Name="email")
    @SerializedName("email")
    open var email:String? = null

    @DataMember(Name="userName")
    @SerializedName("userName")
    open var userName:String? = null

    @DataMember(Name="userGeneralInfo")
    @SerializedName("userGeneralInfo")
    open var userGeneralInfo:UserGeneralInfoDto? = null

    @DataMember(Name="marketingOptIn")
    @SerializedName("marketingOptIn")
    open var marketingOptIn:Boolean? = null

    @DataMember(Name="roles")
    @SerializedName("roles")
    open var roles:ArrayList<String>? = null

    @DataMember(Name="createdOn")
    @SerializedName("createdOn")
    open var createdOn:Long? = null

    @DataMember(Name="hashFormat")
    @SerializedName("hashFormat")
    open var hashFormat:String? = null

    @DataMember(Name="passwordHash")
    @SerializedName("passwordHash")
    open var passwordHash:String? = null

    @DataMember(Name="passwordSalt")
    @SerializedName("passwordSalt")
    open var passwordSalt:String? = null
}

@DataContract
open class DeleteTrigger : CodeMashRequestBase()
{
    @DataMember
    open var triggerId:String? = null

    @DataMember
    open var triggerType:TriggerType? = null

    @DataMember
    open var schemaId:String? = null
}

@DataContract
open class DisableTrigger : CodeMashRequestBase()
{
    @DataMember
    open var triggerId:String? = null

    @DataMember
    open var triggerType:TriggerType? = null

    @DataMember
    open var schemaId:String? = null
}

@DataContract
open class EnableTrigger : CodeMashRequestBase()
{
    @DataMember
    open var triggerId:String? = null

    @DataMember
    open var triggerType:TriggerType? = null

    @DataMember
    open var schemaId:String? = null
}

open class GetTrigger : CodeMashRequestBase()
{
    open var id:String? = null
    open var schemaId:String? = null
}

open class SaveTriggerRequest
{
    @SerializedName("type") open var Type:TriggerType? = null
    open var triggerId:String? = null
    open var name:String? = null
    open var description:String? = null
    open var isEnabled:Boolean? = null
    open var preExecuteCode:String? = null
    open var action:TriggerActionDto? = null
    open var executionIdentityId:String? = null
}

@DataContract
open class SaveTrigger : CodeMashRequestBase()
{
    @DataMember
    open var trigger:SaveTriggerRequest? = null
}

open class MembershipIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:MembershipProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
}

@DataContract
open class MembershipTokenBindingDto
{
    @DataMember
    open var token:String? = null

    @DataMember
    open var kind:String? = null

    @DataMember
    open var value:String? = null

    @DataMember
    open var translations:ArrayList<MembershipTokenTranslationDto>? = null
}

open class PagingArgs
{
    open var cursorArgs:CursorArgs? = null
    open var pageSize:Int? = null
    open var startingAfter:String? = null
    open var endingBefore:String? = null
}

open class SchemaSettingsDto
{
    @DataMember
    open var softDelete:Boolean? = null

    @DataMember
    open var hasRecordOwner:Boolean? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var uniqueIndexes:ArrayList<SchemaUniqueIndexDto>? = null

    @DataMember
    open var endUserOwnRecords:Boolean? = null
}

open class SchemaEmbedSettingsDto
{
    @DataMember
    open var enabled:Boolean? = null

    @DataMember
    open var fields:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var embeddingIntegrationId:String? = null

    @DataMember
    open var perUser:Boolean? = null
}

open class SchemaListSettingsDto
{
    @DataMember
    open var columns:ArrayList<SchemaListColumnDto> = ArrayList<SchemaListColumnDto>()

    @DataMember
    open var defaultSort:SchemaListSortDto? = null

    @DataMember
    open var filters:ArrayList<String> = ArrayList<String>()
}

open class FilesIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:FileProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
}

open class EmailValidationIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:EmailValidationProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
}

@DataContract
open class EmailMessageTranslationDto : IHasRazorTemplateCode
{
    @DataMember
    open var language:String? = null

    @DataMember
    open var content:EmailMessageContentDto? = null

    @DataMember
    open var staticAttachments:ArrayList<FileResourceRefDto>? = null
}

open class SaveEmailTemplate : CodeMashRequestBase()
{
    /**
    * The display name of the email template.
    */
    @ApiMember(Description="The display name of the email template.", IsRequired=true)
    open var templateName:String? = null

    /**
    * Optional free-text description of what the template is used for.
    */
    @ApiMember(Description="Optional free-text description of what the template is used for.")
    open var description:String? = null

    /**
    * The communication channel the template is intended for (e.g. Transactional, Marketing).
    */
    @ApiMember(Description="The communication channel the template is intended for (e.g. Transactional, Marketing).")
    open var communicationChannel:CommunicationChannel? = null

    /**
    * Optional tags to organize/filter the template by.
    */
    @ApiMember(Description="Optional tags to organize/filter the template by.")
    open var tags:ArrayList<String>? = null

    /**
    * Optional static file attachments to send with every email using this template.
    */
    @DataMember
    @ApiMember(Description="Optional static file attachments to send with every email using this template.")
    open var staticAttachments:ArrayList<FileResourceRefDto>? = null

    /**
    * The per-language content translations (subject/body) for this template.
    */
    @ApiMember(Description="The per-language content translations (subject/body) for this template.", IsRequired=true)
    open var translations:ArrayList<EmailMessageTranslationDto> = ArrayList<EmailMessageTranslationDto>()
}

@DataContract
open class TokenMappingDto
{
    @DataMember
    open var key:String? = null

    @DataMember
    open var value:String? = null

    @DataMember
    open var resolver:TokenMappingResolverType? = null

    @DataMember
    open var secretKeys:ArrayList<String>? = null

    @DataMember
    open var secretFormat:SecretValueFormat? = null
}

open class TriggerPreviewEventDto
{
    /**
    * The trigger type: Schema (a database collection), Membership, Files or Payments.
    */
    @ApiMember(Description="The trigger type: Schema (a database collection), Membership, Files or Payments.")
    @SerializedName("type") open var Type:TriggerType? = null

    /**
    * The trigger's action as its 'when' is saved, e.g. OnInserted, OnUpdated, OnDeleted, OnFileUploaded, OnWebhookCallReceived, OnOrderPaid, OnRegistered.
    */
    @ApiMember(Description="The trigger's action as its 'when' is saved, e.g. OnInserted, OnUpdated, OnDeleted, OnFileUploaded, OnWebhookCallReceived, OnOrderPaid, OnRegistered.")
    @SerializedName("when") open var When:String? = null

    /**
    * Membership: the project user (usr_…) the event is about — the User.* tokens.
    */
    @ApiMember(Description="Membership: the project user (usr_…) the event is about — the User.* tokens.")
    open var subjectUserId:String? = null

    /**
    * Membership: the same person before the change — the Old.User.* tokens of an update.
    */
    @ApiMember(Description="Membership: the same person before the change — the Old.User.* tokens of an update.")
    open var subjectBeforeUserId:String? = null

    /**
    * Schema: the collection (schema name) the record is in.
    */
    @ApiMember(Description="Schema: the collection (schema name) the record is in.")
    open var collection:String? = null

    /**
    * Schema: the id of the record the event is about. Insert: Record.New.*; update: Record.New.* (and Record.Old.* when no other record is given as the one before); delete: Record.Old.* only.
    */
    @ApiMember(Description="Schema: the id of the record the event is about. Insert: Record.New.*; update: Record.New.* (and Record.Old.* when no other record is given as the one before); delete: Record.Old.* only.")
    open var recordId:String? = null

    /**
    * Schema, update only: the id of a record to use as the record before the change (Record.Old.*).
    */
    @ApiMember(Description="Schema, update only: the id of a record to use as the record before the change (Record.Old.*).")
    open var recordBeforeId:String? = null

    /**
    * Schema, the bulk actions (OnInsertedMany, OnUpdatedMany, OnDeletedMany): the ids of the records — Record.Count and Record.Ids.
    */
    @ApiMember(Description="Schema, the bulk actions (OnInsertedMany, OnUpdatedMany, OnDeletedMany): the ids of the records — Record.Count and Record.Ids.")
    open var recordIds:ArrayList<String>? = null

    /**
    * Files: the files integration the file is in. Empty = the project's default one.
    */
    @ApiMember(Description="Files: the files integration the file is in. Empty = the project's default one.")
    open var filesIntegrationId:String? = null

    /**
    * Files: the path of the file the event is about — the File.* tokens.
    */
    @ApiMember(Description="Files: the path of the file the event is about — the File.* tokens.")
    open var filePath:String? = null

    /**
    * Payments: the id of a received payment webhook (payments webhook run) — the Payment.* tokens, and the Order.* tokens for the order actions.
    */
    @ApiMember(Description="Payments: the id of a received payment webhook (payments webhook run) — the Payment.* tokens, and the Order.* tokens for the order actions.")
    open var paymentsWebhookRunId:String? = null
}

@DataContract
open class TranslationDto
{
    @DataMember
    open var language:String? = null

    @DataMember
    open var content:String? = null
}

open class EmailIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:EmailProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
    open var emailAddress:String? = null
    open var emailSenderName:String? = null
}

@DataContract
open class EmailClickDto
{
    /**
    * The nblid value from the clicked link's query string.
    */
    @DataMember
    @ApiMember(Description="The nblid value from the clicked link's query string.", IsRequired=true)
    open var nblid:String? = null

    /**
    * Optional. The page that was opened (kept on the click, at most 2048 characters).
    */
    @DataMember
    @ApiMember(Description="Optional. The page that was opened (kept on the click, at most 2048 characters).")
    open var url:String? = null

    /**
    * Optional. When the link was opened (UTC; a time with no zone is taken as UTC). Default: now. The same nblid, url and time sent again is recorded once; with no time, a link already clicked is not recorded again.
    */
    @DataMember
    @ApiMember(Description="Optional. When the link was opened (UTC; a time with no zone is taken as UTC). Default: now. The same nblid, url and time sent again is recorded once; with no time, a link already clicked is not recorded again.")
    open var clickedAt:Date? = null

    /**
    * Optional. The browser's user agent. A known mail scanner or bot is flagged suspected-scanner.
    */
    @DataMember
    @ApiMember(Description="Optional. The browser's user agent. A known mail scanner or bot is flagged suspected-scanner.")
    open var userAgent:String? = null
}

@DataContract
open class SmsMessageTranslationDto : IHasRazorTemplateCode
{
    @DataMember
    open var language:String? = null

    @DataMember
    open var content:SmsMessageContentDto? = null
}

open class SaveSmsTemplate : CodeMashRequestBase()
{
    /**
    * Display name for the SMS template.
    */
    @ApiMember(Description="Display name for the SMS template.", IsRequired=true)
    open var templateName:String? = null

    /**
    * Optional free-text description of the template's purpose.
    */
    @ApiMember(Description="Optional free-text description of the template's purpose.")
    open var description:String? = null

    /**
    * Whether this template is Transactional or Marketing SMS.
    */
    @ApiMember(Description="Whether this template is Transactional or Marketing SMS.", IsRequired=true)
    open var communicationChannel:CommunicationChannel? = null

    /**
    * Optional tags to organize/filter templates.
    */
    @ApiMember(Description="Optional tags to organize/filter templates.")
    open var tags:ArrayList<String>? = null

    /**
    * The template's per-language translations (each with its own SMS body).
    */
    @ApiMember(Description="The template's per-language translations (each with its own SMS body).", IsRequired=true)
    open var translations:ArrayList<SmsMessageTranslationDto> = ArrayList<SmsMessageTranslationDto>()
}

open class SmsIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:SmsProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
}

@DataContract
open class WorkflowDefinitionDto
{
    /**
    * Optional: the version of this shape; absent = "1".
    */
    @DataMember
    @ApiMember(Description="Optional: the version of this shape; absent = \"1\".")
    open var schemaVersion:String? = null

    /**
    * wf_… — absent on the first save, required on an update.
    */
    @DataMember
    @ApiMember(Description="wf_… — absent on the first save, required on an update.")
    open var workflowId:String? = null

    /**
    * 1–120 characters.
    */
    @DataMember
    @ApiMember(Description="1–120 characters.", IsRequired=true)
    open var name:String? = null

    /**
    * Up to 2 000 characters.
    */
    @DataMember
    @ApiMember(Description="Up to 2 000 characters.")
    open var description:String? = null

    /**
    * Read-only: the published version number (null on a draft). Ignored on save.
    */
    @DataMember
    @ApiMember(Description="Read-only: the published version number (null on a draft). Ignored on save.")
    open var version:Int? = null

    /**
    * Read-only on save (use the enable / disable routes).
    */
    @DataMember
    @ApiMember(Description="Read-only on save (use the enable / disable routes).")
    open var isEnabled:Boolean? = null

    /**
    * usr_… — the service user every step runs as (the execution identity). Optional: absent = the env's default identity "Project triggers"; the caller then needs what every step needs. Naming another one needs membership:assign on it.
    */
    @DataMember
    @ApiMember(Description="usr_… — the service user every step runs as (the execution identity). Optional: absent = the env's default identity \"Project triggers\"; the caller then needs what every step needs. Naming another one needs membership:assign on it.")
    open var executionIdentityId:String? = null

    /**
    * Optional JSON Schema (draft 2020-12, type object) of the manual-invoke payload.
    */
    @DataMember
    @ApiMember(Description="Optional JSON Schema (draft 2020-12, type object) of the manual-invoke payload.")
    open var inputs:HashMap<String,Object>? = null

    /**
    * Optional: the event that starts the workflow — { source: database | membership | files | payments | ai, event: e.g. database.record.inserted, schema: the collection (database only), condition: optional sandbox code that must return true }. Publishing writes the matching trigger; the trigger screens cannot change it.
    */
    @DataMember
    @ApiMember(Description="Optional: the event that starts the workflow — { source: database | membership | files | payments | ai, event: e.g. database.record.inserted, schema: the collection (database only), condition: optional sandbox code that must return true }. Publishing writes the matching trigger; the trigger screens cannot change it.")
    open var trigger:WorkflowStartEventDto? = null

    @DataMember
    open var start:String? = null

    /**
    * 1–200 steps.
    */
    @DataMember
    @ApiMember(Description="1–200 steps.", IsRequired=true)
    open var steps:ArrayList<WorkflowStepDto> = ArrayList<WorkflowStepDto>()

    @DataMember
    open var onError:WorkflowOnErrorDto? = null

    @DataMember
    open var limits:WorkflowLimitsDto? = null
}

@DataContract
open class WorkflowStartEventDto
{
    /**
    * database | membership | files | payments | ai.
    */
    @DataMember
    @ApiMember(Description="database | membership | files | payments | ai.", IsRequired=true)
    open var source:String? = null

    /**
    * The event name, e.g. database.record.inserted, database.record.updated, membership.user.registered, files.file.uploaded, payments.order.paid.
    */
    @DataMember
    @ApiMember(Description="The event name, e.g. database.record.inserted, database.record.updated, membership.user.registered, files.file.uploaded, payments.order.paid.", IsRequired=true)
    open var event:String? = null

    /**
    * Database only: the collection (schema unique name).
    */
    @DataMember
    @ApiMember(Description="Database only: the collection (schema unique name).")
    open var schema:String? = null

    /**
    * Optional sandbox code that must return true for a run to start (like a trigger's pre-execute code).
    */
    @DataMember
    @ApiMember(Description="Optional sandbox code that must return true for a run to start (like a trigger's pre-execute code).")
    open var condition:String? = null
}

enum class MarketplaceCategory
{
    Other,
    Crm,
    Erp,
    Marketing,
    Communication,
    Productivity,
    Storage,
    Analytics,
    Identity,
    Payments,
    DevTools,
    Ai,
    Files,
    Database,
    Calendar,
}

enum class MarketplaceTransport
{
    Mcp,
    Rest,
    Code,
    Internal,
    Sdk,
    Composio,
}

enum class MarketplaceListingSource
{
    Norbix,
    Mcp,
    Composio,
}

enum class MarketplaceListingKind
{
    Connector,
    Workflow,
}

enum class MarketplaceAccessLevel
{
    None,
    Viewer,
    FunctionsOnly,
    ReadOnly,
    FullAccess,
    Manage,
}

open class CodeIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:CodeProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
}

enum class CodeFunctionSource
{
    Database,
    Membership,
    Files,
    Payments,
    Ai,
    Scheduler,
    Manual,
    Workflow,
}

enum class CodeInvocationType
{
    Sync,
    Async,
}

@DataContract
open class PushMessageTranslationDto : IHasRazorTemplateCode
{
    @DataMember
    open var language:String? = null

    @DataMember
    open var content:PushMessageContentDto? = null
}

open class SavePushTemplate : CodeMashRequestBase()
{
    /**
    * The template's display name.
    */
    @ApiMember(Description="The template's display name.", IsRequired=true)
    open var templateName:String? = null

    /**
    * Optional free-text description of the template's purpose.
    */
    @ApiMember(Description="Optional free-text description of the template's purpose.")
    open var description:String? = null

    /**
    * Whether the template is Transactional or Marketing.
    */
    @ApiMember(Description="Whether the template is Transactional or Marketing.")
    open var communicationChannel:CommunicationChannel? = null

    /**
    * Optional tags for organizing/filtering templates.
    */
    @ApiMember(Description="Optional tags for organizing/filtering templates.")
    open var tags:ArrayList<String>? = null

    /**
    * The per-locale translations (title/body/subtitle) that make up the template content.
    */
    @ApiMember(Description="The per-locale translations (title/body/subtitle) that make up the template content.", IsRequired=true)
    open var translations:ArrayList<PushMessageTranslationDto> = ArrayList<PushMessageTranslationDto>()
}

open class PushIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:PushProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
}

@DataContract
open class PushDeviceDto
{
    @DataMember
    open var deviceId:String? = null

    @DataMember
    open var deviceOs:String? = null

    @DataMember
    open var token:String? = null

    @DataMember
    open var brand:String? = null

    @DataMember
    open var manufacturer:String? = null

    @DataMember
    open var modelName:String? = null

    @DataMember
    open var deviceName:String? = null

    @DataMember
    open var deviceType:DeviceType? = null

    @DataMember
    open var osName:String? = null

    @DataMember
    open var osVersion:String? = null

    @DataMember
    open var platformApiLevel:Int? = null
}

open class PaymentIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:PaymentGatewayPlatform? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
}

open class LoggingIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:LoggingProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
}

interface INoSessionCookies
{
}

open class EmbeddingIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:EmbeddingProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
    open var endpoint:String? = null
    open var model:String? = null
    open var dimension:Int? = null
    open var apiKey:String? = null
}

open class LlmIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:LlmProvider? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
    open var endpoint:String? = null
    open var defaultModel:String? = null
    open var isDefault:Boolean? = null
    open var models:ArrayList<LlmModelOptionRequest>? = null
}

open class McpIntegrationRequest
{
    open var integrationId:String? = null
    open var provider:McpProvider? = null
    open var transport:McpTransport? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
    open var name:String? = null
    open var category:String? = null
    open var description:String? = null
    open var icon:String? = null
}

enum class SchedulerTaskType
{
    EmailCampaign,
    PushCampaign,
    SmsCampaign,
    CodeFunctionalCall,
    WebhookCall,
    MarketplaceFunctionCall,
    WorkflowCall,
}

open class SchedulerTaskRequest
{
    @SerializedName("type") open var Type:SchedulerTaskType? = null
}

open class ResourceRefDto
{
    open var projectId:String? = null
    open var integrationId:String? = null
    open var kind:ResourceKindDto? = null
}

open class ImportColumnMappingDto
{
    @DataMember
    open var csvColumnIndex:Int? = null

    @DataMember
    open var csvHeader:String? = null

    @DataMember
    open var propertyName:String? = null

    @DataMember
    open var dontImportOnError:Boolean? = null
}

open class EmailCampaignRequest
{
    open var source:EmailCampaignRecipientsSourceTypes? = null
    open var templateId:String? = null
    open var integrationId:String? = null
    open var validationIntegrationId:String? = null
    open var language:String? = null
    open var initiatorId:String? = null
    open var notes:String? = null
    @DataMember
    open var mappedTokens:ArrayList<TokenMappingDto>? = null

    @DataMember
    open var campaignTime:Long? = null

    @DataMember
    open var attachments:ArrayList<String>? = null
}

enum class SmsCampaignRecipientsSourceTypes
{
    AllUsers,
    SpecifiedUsers,
    AccountUsers,
    PhoneNumbers,
    Collection,
    TriggerSubject,
}

open class PushCampaignRequest
{
    open var source:PushCampaignRecipientsSourceTypes? = null
    open var templateId:String? = null
    open var integrationId:String? = null
    open var language:String? = null
    open var initiatorId:String? = null
    open var notes:String? = null
    @DataMember
    open var mappedTokens:ArrayList<TokenMappingDto>? = null

    @DataMember
    open var campaignTime:Long? = null
}

@DataContract
open class CaseResolutionDto
{
    @DataMember
    open var problem:String? = null

    @DataMember
    open var symptoms:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var rootCause:String? = null

    @DataMember
    open var fix:CaseResolutionFixKind? = null

    @DataMember
    open var fixDetail:String? = null

    @DataMember
    open var affectedVersions:ArrayList<String>? = null
}

@DataContract
enum class CodeMashRelease
{
    NotSet,
    Community,
    ManagedService,
    Enterprise,
}

enum class CodeMashRuntime
{
    Development,
    Ci,
    Staging,
    Production,
}

open class EchoRegionDto
{
    open var code:String? = null
    open var displayName:String? = null
    open var apiUrl:String? = null
    open var hubUrl:String? = null
}

open class EchoAgentDto
{
    open var mcpUrl:String? = null
    open var oAuthMetadataUrl:String? = null
    open var installationType:String? = null
    open var onboardingDocsUrl:String? = null
    open var toolsUrl:String? = null
    open var openApiUrl:String? = null
    open var cliPackage:String? = null
    open var cliInstallCommand:String? = null
    open var deviceAuthorizationUrl:String? = null
    open var deviceTokenUrl:String? = null
    open var snippets:ArrayList<EchoAgentSnippetDto> = ArrayList<EchoAgentSnippetDto>()
}

open class EchoHostingPlatformDto
{
    open var provider:String? = null
    open var isAws:Boolean? = null
}

open class EchoConnectDto
{
    open var providers:ArrayList<QuickConnectProviderDto> = ArrayList<QuickConnectProviderDto>()
}

open class EchoKeylessDto
{
    open var issuer:String? = null
    open var available:Boolean? = null
    open var unavailableReason:String? = null
}

open class PublicBrandDto
{
    open var displayName:String? = null
    open var mainColor:String? = null
    open var accentColor:String? = null
    open var logoUrl:String? = null
    open var iconUrl:String? = null
}

open class PublicAuthDto
{
    open var socialProviders:ArrayList<String> = ArrayList<String>()
    open var socialSignIn:ArrayList<PublicSocialSignInDto> = ArrayList<PublicSocialSignInDto>()
    open var passkey:Boolean? = null
    open var methods:ArrayList<String>? = null
    open var passwordPolicy:PublicPasswordPolicyDto? = null
}

open class PublicAiChatDto
{
    open var enabled:Boolean? = null
    open var assistants:ArrayList<PublicAiAssistantDto> = ArrayList<PublicAiAssistantDto>()
}

@DataContract
open class ExecutionIdentityRefusalDto
{
    @DataMember
    open var errorCode:String? = null

    @DataMember
    open var message:String? = null
}

open class CodeMashResponseStatus
{
    open var isSuccess:Boolean? = null
    open var errors:ArrayList<ErrorDto>? = null
}

@DataContract
open class ResponseBase
{
    @DataMember
    open var responseStatus:CodeMashResponseStatus? = null
}

@DataContract
open class TriggerAttentionDto
{
    @DataMember
    open var triggerId:String? = null

    @DataMember
    open var triggerType:TriggerType? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var atUtc:Date? = null
}

open class PaginatedResponse<TViewModelProjection>
{
    open var items:IList<TViewModelProjection>? = null
    open var hasMore:Boolean? = null
    open var hasPrevious:Boolean? = null
    open var startingAfter:String? = null
    open var endingBefore:String? = null
}

@DataContract
open class TriggerRunListProjection
{
    @DataMember
    open var runId:String? = null

    @DataMember
    open var triggerId:String? = null

    @DataMember
    open var triggerType:TriggerType? = null

    @DataMember
    open var triggerName:String? = null

    @DataMember
    open var event:String? = null

    @DataMember
    open var action:String? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var startedAt:Date? = null

    @DataMember
    open var finishedAt:Date? = null

    @DataMember
    open var durationMs:Long? = null

    @DataMember
    open var startedBy:WorkflowRunActorDto? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var executionIdentityName:String? = null

    @DataMember
    open var executionIdentityIsDefault:Boolean? = null

    @DataMember
    open var error:WorkflowRunErrorDto? = null

    @DataMember
    open var produced:TriggerRunProducedDto? = null
}

@DataContract
open class TriggerRunDto : TriggerRunListProjection()
{
    @DataMember
    open var schemaId:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var correlationId:String? = null

    @DataMember
    open var queue:String? = null

    @DataMember
    open var messageId:String? = null

    @DataMember
    open var missingPermissions:String? = null

    @DataMember
    open var deliveries:Int? = null

    @DataMember
    open var recordCount:Int? = null
}

open class TriggerActivationTestProblem
{
    open var code:String? = null
    open var message:String? = null
    open var line:Int? = null
    open var column:Int? = null
}

@DataContract
open class FlexClusterDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var atlasClusterName:String? = null

    @DataMember
    open var norbixRegionCode:String? = null

    @DataMember
    open var tierCode:String? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var databases:ArrayList<FlexClusterDatabaseDto> = ArrayList<FlexClusterDatabaseDto>()

    @DataMember
    open var usage:FlexClusterUsageDto? = null

    @DataMember
    open var nearLimits:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var nextTierCode:String? = null

    @DataMember
    open var topTierCode:String? = null
}

@DataContract
open class AccountOwnerDto
{
    @DataMember
    open var email:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var billingEmail:String? = null

    @DataMember
    open var operationsEmail:String? = null

    @DataMember
    open var securityEmail:String? = null
}

@DataContract
open class AccountStatusDto
{
    @DataMember
    open var accountId:String? = null

    @DataMember
    open var accountIdAsGuid:UUID? = null

    @DataMember
    open var userId:String? = null

    @DataMember
    open var loggedInUserId:String? = null

    @DataMember
    open var loggedInUserEmail:String? = null

    @DataMember
    open var status:AccountStatus? = null

    @DataMember
    open var projectCap:Int? = null

    @DataMember
    open var permissions:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var roles:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var allowedProjects:ArrayList<String>? = null

    @DataMember
    open var trialWasIssued:Boolean? = null

    @DataMember
    open var bundle:ManagedServiceBundle? = null

    @DataMember
    open var billingPeriod:SubscriptionBillingPeriod? = null

    @DataMember
    open var isTrial:Boolean? = null

    @DataMember
    open var extraRegions:Int? = null

    @DataMember
    open var discount:BundleDiscountDto? = null

    @DataMember
    open var renewsOn:Date? = null

    @DataMember
    open var enabledProjects:Int? = null

    @DataMember
    open var emailVerified:Boolean? = null

    @DataMember
    open var joinedByInvitation:Boolean? = null
}

@DataContract
open class BundleDiscountDto
{
    @DataMember
    open var code:String? = null

    @DataMember
    open var percentOff:BigDecimal? = null

    @DataMember
    open var amountOff:Long? = null

    @DataMember
    open var currency:String? = null

    @DataMember
    open var months:Int? = null

    @DataMember
    open var endsAt:Date? = null
}

@DataContract
open class ManagedServiceBundleDto
{
    @DataMember
    open var bundle:ManagedServiceBundle? = null

    @DataMember
    open var projectCap:Int? = null

    @DataMember
    open var monthly:BundlePriceDto? = null

    @DataMember
    open var annual:BundlePriceDto? = null

    @DataMember
    open var regionCap:Int? = null

    @DataMember
    open var extraRegion:ExtraRegionPriceDto? = null
}

@DataContract
open class UsageBillingDto
{
    @DataMember
    open var accountId:String? = null

    @DataMember
    open var atlas:HashMap<String,UsageBillingPeriodDto> = HashMap<String,UsageBillingPeriodDto>()

    @DataMember
    open var ingestionFailures:ArrayList<UsageBillingIngestionFailureDto> = ArrayList<UsageBillingIngestionFailureDto>()

    @DataMember
    open var workflows:HashMap<String,UsageWorkflowPeriodDto> = HashMap<String,UsageWorkflowPeriodDto>()
}

@DataContract
open class CurrentMonthCostsDto
{
    @DataMember
    open var period:String? = null

    @DataMember
    open var plan:CostsPlanDto? = null

    @DataMember
    open var extraUsage:CostsExtraUsageDto? = null

    @DataMember
    open var clusters:ArrayList<CostsClusterDto> = ArrayList<CostsClusterDto>()

    @DataMember
    open var addOns:ArrayList<CostsAddOnDto> = ArrayList<CostsAddOnDto>()

    @DataMember
    open var otherRegions:ArrayList<CostsRegionDto> = ArrayList<CostsRegionDto>()
}

@DataContract
open class PromotionResultDto
{
    @DataMember
    open var summary:PromotionSummaryDto? = null

    @DataMember
    open var items:ArrayList<PromotionItemChangeDto> = ArrayList<PromotionItemChangeDto>()

    @DataMember
    open var integrations:ArrayList<PromotionIntegrationChangeDto> = ArrayList<PromotionIntegrationChangeDto>()

    @DataMember
    open var notPromoted:ArrayList<PromotionNotPromotedDto> = ArrayList<PromotionNotPromotedDto>()

    @DataMember
    open var requiresConfirmation:Boolean? = null

    @DataMember
    open var contentMirrored:ArrayList<PromotionItemDto> = ArrayList<PromotionItemDto>()

    @DataMember
    open var contentDeleted:ArrayList<PromotionItemDto> = ArrayList<PromotionItemDto>()

    @DataMember
    open var integrationsSeeded:ArrayList<PromotionItemDto> = ArrayList<PromotionItemDto>()

    @DataMember
    open var integrationsToProvision:ArrayList<PromotionItemDto> = ArrayList<PromotionItemDto>()

    @DataMember
    open var integrationsSkipped:ArrayList<PromotionItemDto> = ArrayList<PromotionItemDto>()

    @DataMember
    open var blockers:ArrayList<PromotionBlockerDto> = ArrayList<PromotionBlockerDto>()

    @DataMember
    open var termChanges:ArrayList<PromotionTermChangeDto> = ArrayList<PromotionTermChangeDto>()

    @DataMember
    open var warnings:ArrayList<PromotionBlockerDto> = ArrayList<PromotionBlockerDto>()

    @DataMember
    open var fromVersion:Long? = null

    @DataMember
    open var wasDryRun:Boolean? = null

    @DataMember
    open var promoted:Boolean? = null

    @DataMember
    open var message:String? = null
}

@DataContract
open class BuiltInRepairDto
{
    @DataMember
    open var env:String? = null

    @DataMember
    open var items:ArrayList<PromotionItemChangeDto> = ArrayList<PromotionItemChangeDto>()

    @DataMember
    open var isNoOp:Boolean? = null
}

@DataContract
open class ProjectEnvironmentsDto
{
    @DataMember
    open var environments:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var promotionOrder:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var adminUrls:ArrayList<EnvironmentAdminUrlDto> = ArrayList<EnvironmentAdminUrlDto>()
}

@DataContract
open class EnvironmentAdminUrlDto
{
    @DataMember
    open var env:String? = null

    @DataMember
    open var adminUrl:String? = null

    @DataMember
    open var effectiveAdminUrl:String? = null

    @DataMember
    open var source:String? = null

    @DataMember
    open var note:String? = null
}

@DataContract
open class ProjectDto : IHasViewId, IBindableContract
{
    @DataMember
    open var accountViewId:String? = null

    @DataMember
    open var projectStatus:ProjectStatus? = null

    @DataMember
    open var isActive:Boolean? = null

    @DataMember
    override var viewId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var uniqueName:String? = null

    @DataMember
    open var hostLabel:String? = null

    @DataMember
    open var apiHost:String? = null

    @DataMember
    open var createdOn:Date? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var marketingUrl:String? = null

    @DataMember
    open var adminUrl:String? = null

    @DataMember
    open var effectiveAdminUrl:String? = null

    @DataMember
    open var defaultLanguage:String? = null

    @DataMember
    open var languages:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var primaryRegion:ProjectRegionDto? = null

    @DataMember
    open var additionalRegions:ArrayList<ProjectRegionDto>? = null

    @DataMember
    open var isMultiRegionEligible:Boolean? = null

    @DataMember
    open var brand:ProjectBrandDto? = null

    @DataMember
    open var notificationSettings:NotificationSettingsDto? = null

    @DataMember
    open var allowedOrigins:ArrayList<String>? = null

    @DataMember
    open var emailClickTracking:Boolean? = null

    @DataMember
    open var maxUploadSizeMb:Int? = null

    @DataMember
    open var environmentAdminUrls:ArrayList<ProjectEnvironmentAdminUrlDto>? = null

    @DataMember
    open var defaultExecutionIdentities:ArrayList<ProjectEnvironmentExecutionIdentityDto>? = null

    @DataMember
    open var adminPortalServiceUserId:String? = null

    @DataMember
    open var membershipAuthenticationFlows:ArrayList<AuthenticationFlowSummaryDto>? = null

    @DataMember
    open var aiChat:ProjectAiSettingsDto? = null

    @DataMember
    open var legalTermsMarkdown:String? = null

    @DataMember
    open var legalPrivacyMarkdown:String? = null

    @DataMember
    open var environments:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var environmentRanks:HashMap<String,Int> = HashMap<String,Int>()

    @DataMember
    open var database:DatabaseDto? = null

    @DataMember
    open var email:EmailDto? = null

    @DataMember
    open var ai:AiDto? = null

    @DataMember
    open var membership:MembershipDto? = null

    @DataMember
    open var logging:LoggingDto? = null

    @DataMember
    open var serverEvents:ServerEventsDto? = null

    @DataMember
    open var push:PushDto? = null

    @DataMember
    open var scheduler:SchedulerDto? = null

    @DataMember
    open var code:CodeDto? = null

    @DataMember
    open var files:FilesDto? = null

    @DataMember
    open var payments:PaymentsDto? = null

    @DataMember
    open var sms:SmsDto? = null

    @DataMember
    open var databaseEnabled:Boolean? = null

    @DataMember
    open var emailEnabled:Boolean? = null

    @DataMember
    open var membershipEnabled:Boolean? = null

    @DataMember
    open var loggingEnabled:Boolean? = null

    @DataMember
    open var serverEventsEnabled:Boolean? = null

    @DataMember
    open var pushEnabled:Boolean? = null

    @DataMember
    open var schedulerEnabled:Boolean? = null

    @DataMember
    open var codeEnabled:Boolean? = null

    @DataMember
    open var filesEnabled:Boolean? = null

    @DataMember
    open var paymentsEnabled:Boolean? = null

    @DataMember
    open var smsEnabled:Boolean? = null

    @DataMember
    open var defaultLlmIntegrationViewId:String? = null

    @DataMember
    open var connections:Int? = null
}

@DataContract
open class ProjectListItemDto
{
    @DataMember
    open var viewId:String? = null

    @DataMember
    open var isActive:Boolean? = null

    @DataMember
    open var projectStatus:ProjectStatus? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var uniqueName:String? = null

    @DataMember
    open var createdOn:Date? = null

    @DataMember
    open var primaryRegion:ProjectRegionDto? = null

    @DataMember
    open var additionalRegions:ArrayList<ProjectRegionDto>? = null

    @DataMember
    open var modulesCount:Int? = null

    @DataMember
    open var usersCount:Int? = null

    @DataMember
    open var icon:FileResourceRefDto? = null

    @DataMember
    open var iconEnv:String? = null
}

open class ProjectRegionDto
{
    open var id:String? = null
    open var continent:Continent? = null
    open var name:String? = null
}

@DataContract
open class ProjectHealthDto
{
    @DataMember
    open var checkedAtUtc:Date? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var warnings:ArrayList<ProjectHealthWarningDto> = ArrayList<ProjectHealthWarningDto>()

    @DataMember
    open var warningsTotal:Int? = null

    @DataMember
    open var pageNumber:Int? = null

    @DataMember
    open var pageSize:Int? = null

    @DataMember
    open var stats:ProjectHealthStatsDto? = null

    @DataMember
    open var skippedChecks:ArrayList<ProjectHealthSkippedCheckDto> = ArrayList<ProjectHealthSkippedCheckDto>()
}

@DataContract
open class AiCreditPackCheckoutDto
{
    @DataMember
    open var url:String? = null

    @DataMember
    open var sessionId:String? = null

    @DataMember
    open var pack:String? = null

    @DataMember
    open var credits:Long? = null

    @DataMember
    open var priceEuroCents:Long? = null

    @DataMember
    open var purchaseId:String? = null
}

@DataContract
open class ProjectAiPlansDto
{
    @DataMember
    open var plans:ArrayList<AiPlanDto> = ArrayList<AiPlanDto>()

    @DataMember
    open var roles:ArrayList<AiPlanRoleAssignmentDto> = ArrayList<AiPlanRoleAssignmentDto>()

    @DataMember
    open var defaultPlanId:String? = null
}

@DataContract
open class ProjectAiSettingsDto
{
    @DataMember
    open var enabled:Boolean? = null

    @DataMember
    open var defaultLlmIntegrationId:String? = null

    @DataMember
    open var defaultModel:String? = null

    @DataMember
    open var assistants:ArrayList<AiAssistantDto> = ArrayList<AiAssistantDto>()

    @DataMember
    open var embedFiles:Boolean? = null

    @DataMember
    open var plans:ArrayList<AiPlanDto> = ArrayList<AiPlanDto>()

    @DataMember
    open var planRoleAssignments:ArrayList<AiPlanRoleAssignmentDto> = ArrayList<AiPlanRoleAssignmentDto>()

    @DataMember
    open var defaultPlanId:String? = null
}

@DataContract
open class ProjectAiUsageDto
{
    @DataMember
    open var period:String? = null

    @DataMember
    open var totals:AiUsageGroupDto? = null

    @DataMember
    open var assistants:ArrayList<AiUsageGroupDto> = ArrayList<AiUsageGroupDto>()

    @DataMember
    open var topUsers:ArrayList<AiUsageGroupDto> = ArrayList<AiUsageGroupDto>()

    @DataMember
    open var models:ArrayList<AiUsageGroupDto> = ArrayList<AiUsageGroupDto>()

    @DataMember
    open var wallet:ProjectAiWalletDto? = null
}

@DataContract
open class TemplateLanguageGapDto
{
    @DataMember
    open var module:ApplicationModule? = null

    @DataMember
    open var kind:LanguageGapKind? = null

    @DataMember
    open var templateId:String? = null

    @DataMember
    open var templateName:String? = null

    @DataMember
    open var missingLanguages:ArrayList<String> = ArrayList<String>()
}

open class AccountTrustedDeviceDto
{
    open var id:String? = null
    open var label:String? = null
    open var rememberedAtUtc:Date? = null
    open var lastUsedAtUtc:Date? = null
    open var expiresAtUtc:Date? = null
    open var isThisDevice:Boolean? = null
}

open class AccountTeamTwoFactorMemberDto
{
    open var id:String? = null
    open var email:String? = null
    open var displayName:String? = null
    open var isOwner:Boolean? = null
    open var authenticatorEnabled:Boolean? = null
    open var authenticatorEnabledAtUtc:Date? = null
}

open class AuthDto : IBindableContract
{
    open var id:String? = null
    @SerializedName("type") open var Type:AuthType? = null
    open var email:String? = null
    open var userName:String? = null
    open var registration:RegistrationDto? = null
    open var login:LoginDto? = null
    open var generalInfo:UserGeneralInfoDto? = null
    open var roles:ArrayList<String>? = null
    open var pushDevices:ArrayList<String>? = null
    open var tags:ArrayList<String>? = null
    open var provider:String? = null
    open var status:AuthStatus? = null
    open var createdOn:Date? = null
    open var modifiedOn:Date? = null
    open var credentialVersion:String? = null
}

@DataContract
open class TeamMemberDetailsDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var email:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var firstName:String? = null

    @DataMember
    open var lastName:String? = null

    @DataMember
    open var fullName:String? = null

    @DataMember
    open var phone:String? = null

    @DataMember
    open var status:AuthStatus? = null

    @DataMember
    open var isAccountOwner:Boolean? = null

    @DataMember
    open var roles:ArrayList<TeamMemberRoleDto> = ArrayList<TeamMemberRoleDto>()

    @DataMember
    open var pushDevices:ArrayList<TeamMemberPushDeviceDto> = ArrayList<TeamMemberPushDeviceDto>()

    @DataMember
    open var createdOn:Date? = null
}

open class AccountPasswordPolicyDto
{
    open var minLength:Int? = null
    open var maxLength:Int? = null
    open var minNumbers:Int? = null
    open var maxNumbers:Int? = null
    open var minUpper:Int? = null
    open var maxUpper:Int? = null
    open var minLower:Int? = null
    open var maxLower:Int? = null
    open var minSpecial:Int? = null
    open var maxSpecial:Int? = null
    open var allowedSpecial:String? = null
}

open class PolicyItemDto
{
    open var id:String? = null
    open var name:String? = null
    open var description:String? = null
    open var isSystem:Boolean? = null
    open var version:String? = null
    open var permissions:ArrayList<PermissionDto>? = null
}

open class AccountTeamRoleDto
{
    open var id:String? = null
    open var name:String? = null
    open var description:String? = null
    open var isSystem:Boolean? = null
    open var policies:ArrayList<String>? = null
}

open class TeamInvitationDto
{
    open var id:String? = null
    open var email:String? = null
    open var roles:ArrayList<String> = ArrayList<String>()
    open var roleProjects:HashMap<String,ArrayList<String>> = HashMap<String,ArrayList<String>>()
    open var sentOn:Date? = null
    open var expiresOn:Date? = null
}

open class AccountPasskeyListItemDto
{
    open var credentialId:String? = null
    open var friendlyName:String? = null
    open var registeredOnUtc:Date? = null
    open var lastUsedOnUtc:Date? = null
    open var isRevoked:Boolean? = null
}

@DataContract
open class AccountEmailPreferencesDto
{
    @DataMember
    open var gettingStartedTips:Boolean? = null

    @DataMember
    open var newsAndOffers:Boolean? = null

    @DataMember
    open var alwaysSent:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class AiServiceUserDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var accountRoles:ArrayList<AiRoleDto> = ArrayList<AiRoleDto>()

    @DataMember
    open var projects:ArrayList<AiProjectRolesDto> = ArrayList<AiProjectRolesDto>()

    @DataMember
    open var createdAt:Date? = null

    @DataMember
    open var keys:ArrayList<AiServiceUserKeyDto> = ArrayList<AiServiceUserKeyDto>()
}

@DataContract
open class UsersImportDto
{
    @DataMember(Name="dryRun")
    @SerializedName("dryRun")
    open var dryRun:Boolean? = null

    @DataMember(Name="received")
    @SerializedName("received")
    open var received:Int? = null

    @DataMember(Name="imported")
    @SerializedName("imported")
    open var imported:Int? = null

    @DataMember(Name="valid")
    @SerializedName("valid")
    open var valid:Int? = null

    @DataMember(Name="existing")
    @SerializedName("existing")
    open var existing:Int? = null

    @DataMember(Name="invalid")
    @SerializedName("invalid")
    open var invalid:Int? = null

    @DataMember(Name="failed")
    @SerializedName("failed")
    open var failed:Int? = null

    @DataMember(Name="rows")
    @SerializedName("rows")
    open var rows:ArrayList<ImportUserOutcomeDto> = ArrayList<ImportUserOutcomeDto>()
}

@DataContract
open class LoginProjectRepairDto
{
    @DataMember(Name="dryRun")
    @SerializedName("dryRun")
    open var dryRun:Boolean? = null

    @DataMember(Name="loginsWithoutProject")
    @SerializedName("loginsWithoutProject")
    open var loginsWithoutProject:Int? = null

    @DataMember(Name="loginsToRepair")
    @SerializedName("loginsToRepair")
    open var loginsToRepair:Int? = null

    @DataMember(Name="loginsRepaired")
    @SerializedName("loginsRepaired")
    open var loginsRepaired:Int? = null

    @DataMember(Name="accountLoginsSkipped")
    @SerializedName("accountLoginsSkipped")
    open var accountLoginsSkipped:Int? = null

    @DataMember(Name="otherProjectLoginsSkipped")
    @SerializedName("otherProjectLoginsSkipped")
    open var otherProjectLoginsSkipped:Int? = null

    @DataMember(Name="loginsWithoutEvidence")
    @SerializedName("loginsWithoutEvidence")
    open var loginsWithoutEvidence:Int? = null
}

open class ServiceUserApiKeyDto
{
    open var id:Int? = null
    open var name:String? = null
    open var visibleKey:String? = null
    open var scopes:ArrayList<String> = ArrayList<String>()
    open var environment:String? = null
    open var createdDate:Date? = null
    open var expiryDate:Date? = null
    open var cancelledDate:Date? = null
    open var active:Boolean? = null
}

@DataContract
open class MembershipTriggerDto : TriggerDto()
{
    @DataMember
    @SerializedName("when") open var When:MembershipTriggerType? = null
}

open class GetTriggerResponse : ResponseBase()
{
}

@DataContract
open class MembershipTriggerProjectionList : TriggerProjectionList()
{
    @DataMember
    @SerializedName("type") open var Type:MembershipTriggerType? = null

    @DataMember
    open var destinationIds:ArrayList<String>? = null
}

@DataContract
open class MembershipTriggerEventsDto
{
    @DataMember
    open var events:ArrayList<MembershipTriggerEventValuesDto> = ArrayList<MembershipTriggerEventValuesDto>()
}

open class RoleItemDto
{
    open var id:String? = null
    open var name:String? = null
    open var displayName:String? = null
    open var description:String? = null
    open var isSystem:Boolean? = null
    open var attachedPolicies:ArrayList<String>? = null
}

open class RoleListProjectionDto
{
    open var viewId:String? = null
    open var name:String? = null
    open var displayName:String? = null
    open var isSystem:Boolean? = null
    open var policyCount:Int? = null
}

open class PasskeySettingsDto
{
    open var enabled:Boolean? = null
    open var codeTtlMinutes:Int? = null
    open var maxCredentialsPerUser:Int? = null
    open var recoveryCodeCount:Int? = null
    open var generateRecoveryCodesAtSignup:Boolean? = null
    open var authenticatorAttachment:String? = null
    open var allowMagicLinkRecovery:Boolean? = null
    open var refreshTokenTtlDays:Int? = null
    open var rpId:String? = null
}

open class MembershipIntegrationDto : IntegrationDto()
{
    open var provider:MembershipProvider? = null
    open var callbackUrl:String? = null
}

open class MembershipIntegrationListProjection : IntegrationListProjection()
{
    @DataMember
    open var provider:MembershipProvider? = null
}

@DataContract
open class ExecutionIdentityDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var isDefault:Boolean? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var roleIds:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var canAssign:Boolean? = null

    @DataMember
    open var usedBy:ExecutionIdentityUsageDto? = null
}

@DataContract
open class MembershipAuthorizationViewDto
{
    @DataMember
    open var emailPreferences:MembershipEmailPreferencesDto? = null

    @DataMember
    open var userRegistersAsRole:String? = null

    @DataMember
    open var guestRegistersAsRole:String? = null

    @DataMember
    open var allowedRegisterRoles:ArrayList<String>? = null

    @DataMember
    open var allowedProviderRegisterRoles:ArrayList<String>? = null

    @DataMember
    open var resetPasswordTokenExpiration:Int? = null

    @DataMember
    open var invitationExpiration:Int? = null

    @DataMember
    open var emailVerificationExpiration:Int? = null

    @DataMember
    open var deactivationExpiration:Int? = null

    @DataMember
    open var defaultSubscribeToNews:Boolean? = null

    @DataMember
    open var passwordComplexity:PasswordComplexityDto? = null

    @DataMember
    open var defaultRoles:ArrayList<String>? = null

    @DataMember
    open var allowedRegistrationRoles:ArrayList<String>? = null

    @DataMember
    open var allowGuestUsers:Boolean? = null

    @DataMember
    open var guestCleanupPeriodDays:Int? = null

    @DataMember
    open var allowEmailRegistration:Boolean? = null

    @DataMember
    open var allowUsernameRegistration:Boolean? = null

    @DataMember
    open var inviteOnly:Boolean? = null

    @DataMember
    open var allowAnyoneToSignUp:Boolean? = null

    @DataMember
    open var welcomeEmailTriggers:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var requireEmailVerification:Boolean? = null

    @DataMember
    open var requireSignInEmailCode:Boolean? = null
}

@DataContract
open class MembershipEmailBindingsDto
{
    @DataMember
    open var event:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var templateId:String? = null

    @DataMember
    open var templateName:String? = null

    @DataMember
    open var isBuiltIn:Boolean? = null

    @DataMember
    open var withoutValueCount:Int? = null

    @DataMember
    open var tokens:ArrayList<MembershipEmailTokenDto> = ArrayList<MembershipEmailTokenDto>()

    @DataMember
    open var fields:ArrayList<MembershipEventFieldDto> = ArrayList<MembershipEventFieldDto>()
}

@DataContract
open class MembershipAuthenticationViewDto
{
    @DataMember
    open var credentialsSettings:MembershipCredentialsSettingsDto? = null

    @DataMember
    open var flows:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var appReturnUrls:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class SchemaTriggerDto : TriggerDto()
{
    @DataMember
    open var schemaId:String? = null

    @DataMember
    @SerializedName("when") open var When:SchemaTriggerType? = null

    @DataMember
    open var configurationCode:String? = null

    @DataMember
    open var env:String? = null
}

@DataContract
open class SchemaTriggerProjectionList : TriggerProjectionList()
{
    @DataMember
    @SerializedName("type") open var Type:SchemaTriggerType? = null

    @DataMember
    open var env:String? = null
}

open class TaxonomyDto : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var slug:String? = null

    @DataMember
    open var parentId:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var termsMetaDataSchema:DataSchemaDto? = null

    @DataMember
    open var termsMetaVisualSchema:VisualSchemaDto? = null

    @DataMember
    open var dependencies:ArrayList<String>? = null
}

open class TaxonomyListProjection : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var taxonomyName:String? = null

    @DataMember
    open var taxonomySlug:String? = null

    @DataMember
    open var parentId:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var dependencies:ArrayList<String>? = null

    @DataMember
    open var parentName:String? = null

    @DataMember
    open var dependencyRefs:ArrayList<TaxonomyRef>? = null

    @DataMember
    open var env:String? = null
}

open class TaxonomyTreeDto
{
    @DataMember
    open var viewId:String? = null

    @DataMember
    open var taxonomyName:String? = null

    @DataMember
    open var taxonomySlug:String? = null

    @DataMember
    open var parentId:String? = null

    @DataMember
    open var children:ArrayList<TaxonomyTreeDto>? = null

    @DataMember
    open var terms:ArrayList<TermTreeDto>? = null
}

open class TermDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var taxonomyId:String? = null

    @DataMember
    open var taxonomyName:String? = null

    @DataMember
    open var parentId:String? = null

    @DataMember
    open var order:Int? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var names:HashMap<String,String>? = null

    @DataMember
    open var slug:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var descriptions:HashMap<String,String>? = null

    @DataMember
    open var multiParents:ArrayList<TermMultiParentDto>? = null

    @DataMember
    open var meta:Object? = null

    @DataMember
    open var origin:String? = null
}

open class TermTreeDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var taxonomyId:String? = null

    @DataMember
    open var taxonomyName:String? = null

    @DataMember
    open var parentId:String? = null

    @DataMember
    open var order:Int? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var names:HashMap<String,String>? = null

    @DataMember
    open var slug:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var descriptions:HashMap<String,String>? = null

    @DataMember
    open var multiParents:ArrayList<TermMultiParentDto>? = null

    @DataMember
    open var meta:Object? = null

    @DataMember
    open var children:ArrayList<TermTreeDto>? = null
}

@DataContract
open class AppliedTaxonomyDto
{
    @DataMember
    open var catalogId:String? = null

    @DataMember
    open var id:String? = null

    @DataMember
    open var slug:String? = null

    @DataMember
    open var title:String? = null

    @DataMember
    open var action:String? = null

    @DataMember
    open var termsCreated:Int? = null
}

@DataContract
open class AppliedCollectionDto
{
    @DataMember
    open var entity:String? = null

    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var title:String? = null

    @DataMember
    open var action:String? = null

    @DataMember
    open var published:Boolean? = null

    @DataMember
    open var linkedFields:ArrayList<String> = ArrayList<String>()
}

interface IAiPartialResult
{
    var hasPartialResult:Boolean?
}

@DataContract
open class EndUserOwnRecordsReportDto
{
    @DataMember(Name="dryRun")
    @SerializedName("dryRun")
    open var dryRun:Boolean? = null

    @DataMember(Name="env")
    @SerializedName("env")
    open var env:String? = null

    @DataMember(Name="schemas")
    @SerializedName("schemas")
    open var schemas:ArrayList<EndUserOwnRecordsRowDto> = ArrayList<EndUserOwnRecordsRowDto>()
}

open class SchemaDto : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var schemaName:String? = null

    @DataMember
    open var schemaSlug:String? = null

    @DataMember
    open var version:Int? = null

    @DataMember
    open var metaSchemaVersion:Int? = null

    @DataMember
    open var dataSchema:DataSchemaDto? = null

    @DataMember
    open var visualSchema:VisualSchemaDto? = null

    @DataMember
    open var publishedAt:Date? = null

    @DataMember
    open var settings:SchemaSettingsDto? = null

    @DataMember
    open var embed:SchemaEmbedSettingsDto? = null

    @DataMember
    open var triggers:ArrayList<TriggerDto>? = null
}

open class SchemaListProjection : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var schemaName:String? = null

    @DataMember
    open var schemaTitle:String? = null

    @DataMember
    open var latestVersion:Int? = null

    @DataMember
    open var hasDraft:Boolean? = null

    @DataMember
    open var metaSchemaVersion:Int? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var env:String? = null
}

open class SchemaDraftDto
{
    @DataMember
    open var dataSchema:DataSchemaDto? = null

    @DataMember
    open var visualSchema:VisualSchemaDto? = null

    @DataMember
    open var updatedAt:Date? = null
}

open class SchemaIndexStatusDto
{
    @DataMember
    open var schemaId:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var collection:String? = null

    @DataMember
    open var state:String? = null

    @DataMember
    open var integrations:ArrayList<SchemaIndexIntegrationStatusDto> = ArrayList<SchemaIndexIntegrationStatusDto>()

    @DataMember
    open var lastRunUtc:Date? = null
}

open class SchemaDiffDto
{
    @DataMember
    open var fromVersion:Int? = null

    @DataMember
    open var toVersion:Int? = null

    @DataMember
    open var added:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var removed:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var typeChanged:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var validatorTightened:ArrayList<String> = ArrayList<String>()
}

open class SchemaVersionSummaryDto
{
    @DataMember
    open var version:Int? = null

    @DataMember
    open var metaSchemaVersion:Int? = null

    @DataMember
    open var publishedAt:Date? = null
}

open class CollectionIndexDto
{
    @DataMember
    open var name:String? = null

    @DataMember
    open var keys:ArrayList<CollectionIndexKeyDto> = ArrayList<CollectionIndexKeyDto>()

    @DataMember
    open var createdByNorbix:Boolean? = null
}

@DataContract
open class SeedCollectionRecordsResultDto
{
    @DataMember
    open var insertOrder:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var report:ArrayList<SeedCollectionReportItemDto> = ArrayList<SeedCollectionReportItemDto>()
}

open class DatabaseIntegrationDto : IntegrationDto()
{
    open var provider:DatabaseProvider? = null
    open var isSystemOwned:Boolean? = null
    open var canManageIndexes:Boolean? = null
}

open class DatabaseIntegrationListProjection : IntegrationListProjection()
{
    @DataMember
    open var provider:DatabaseProvider? = null

    @DataMember
    open var env:String? = null
}

@DataContract
open class FlexTierDto
{
    @DataMember
    open var code:String? = null

    @DataMember
    open var step:Int? = null

    @DataMember
    open var displayName:String? = null
}

@DataContract
open class NetworkAddressesDto
{
    @DataMember
    open var regionCode:String? = null

    @DataMember
    open var addresses:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class IntegrationTestResultItemDto
{
    @DataMember
    open var operation:String? = null

    @DataMember
    open var result:String? = null

    @DataMember
    open var errors:IReadOnlyList<String>? = null

    @DataMember
    open var detail:String? = null
}

open class MongoDbAggregateListProjection : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var schemaViewId:String? = null
}

@DataContract
open class FilesTriggerDto : TriggerDto()
{
    @DataMember
    @SerializedName("when") open var When:FilesTriggerType? = null

    @DataMember
    open var folder:String? = null
}

@DataContract
open class FilesTriggerProjectionList : TriggerProjectionList()
{
    @DataMember
    @SerializedName("type") open var Type:FilesTriggerType? = null

    @DataMember
    open var folder:String? = null
}

open class FilesIntegrationDto : IntegrationDto()
{
    open var provider:FileProvider? = null
}

open class FilesIntegrationListProjection : IntegrationListProjection()
{
    @DataMember
    open var provider:FileProvider? = null
}

enum class FileProvider
{
    Local,
    AwsS3,
    AzureBlobStorage,
    GoogleCloudStorage,
    Ftp,
    AppleICloud,
    DropBox,
    GoogleDrive,
}

open class IntegrationSecretDto
{
    open var key:String? = null
    open var field:String? = null
    open var isSet:Boolean? = null
    open var isOptional:Boolean? = null
}

open class KeylessIntegrationSetupTemplate
{
    open var kind:String? = null
    open var fileName:String? = null
    open var content:String? = null
}

open class FileCopyDto
{
    open var file:FileResourceRefDto? = null
    open var variant:String? = null
}

@DataContract
open class NotificationModuleDisableDependenciesDto
{
    @DataMember
    open var triggers:ArrayList<NotificationModuleDependencyItemDto> = ArrayList<NotificationModuleDependencyItemDto>()

    @DataMember
    open var schedulerTasks:ArrayList<NotificationModuleDependencyItemDto> = ArrayList<NotificationModuleDependencyItemDto>()

    @DataMember
    open var inFlightCampaigns:ArrayList<NotificationModuleDependencyItemDto> = ArrayList<NotificationModuleDependencyItemDto>()

    @DataMember
    open var membershipSettings:ArrayList<NotificationModuleDependencyItemDto> = ArrayList<NotificationModuleDependencyItemDto>()
}

@DataContract
open class TestEmailValidationItemDto
{
    @DataMember
    open var address:String? = null

    @DataMember
    open var verdict:String? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var score:BigDecimal? = null
}

open class EmailTemplateListProjection : TemplateListProjection()
{
    open var hasAttachments:Boolean? = null
    open var languages:IReadOnlyList<String>? = null
}

@DataContract
open class HtmlFromMjmlResponse
{
    @DataMember(Name="html")
    @SerializedName("html")
    open var html:String? = null

    @DataMember(Name="errors")
    @SerializedName("errors")
    open var errors:ArrayList<MjmlParseError> = ArrayList<MjmlParseError>()
}

open class SystemEmailTemplateListProjection : EmailTemplateListProjection()
{
    @DataMember
    open var imagePreview:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var theme:SystemEmailTemplateTheme? = null

    @DataMember
    open var systemTags:ArrayList<String>? = null
}

@DataContract
open class EmailSignatureDto : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var translations:ArrayList<TranslationDto> = ArrayList<TranslationDto>()
}

@DataContract
open class ListItemWithTranslationsProjection : ListItemProjection()
{
    @DataMember
    open var translations:ArrayList<String> = ArrayList<String>()
}

open class EmailSettings : IBindableContract
{
    open var signatures:IList<EmailSignatureDto>? = null
    open var footers:IList<EmailFooterDto>? = null
}

@DataContract
open class DomainHealthRecordItemDto
{
    @DataMember
    open var record:String? = null

    @DataMember
    open var value:String? = null
}

open class EmailIntegrationDto : IntegrationDto()
{
    open var provider:EmailProvider? = null
    open var emailAddress:String? = null
    open var emailSenderName:String? = null
}

open class EmailIntegrationListProjection : IntegrationListProjection()
{
    open var emailProvider:EmailProvider? = null
    open var senderEmailAddress:String? = null
    open var senderDisplayName:String? = null
}

@DataContract
open class EmailFooterDto : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var translations:ArrayList<TranslationDto> = ArrayList<TranslationDto>()
}

open class EmailLinkPreferencesDto
{
    open var emailAddress:String? = null
    open var unsubscribedFromMarketing:Boolean? = null
    open var blockReasons:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class EmailClickResultDto
{
    @DataMember
    open var index:Int? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var flag:String? = null

    @DataMember
    open var flagReason:String? = null

    @DataMember
    open var campaignId:String? = null

    @DataMember
    open var notificationId:String? = null

    @DataMember
    open var linkIndex:Int? = null

    @DataMember
    open var to:ArrayList<String>? = null
}

@DataContract
open class SmsTemplateListProjection : TemplateListProjection()
{
    @DataMember
    open var languages:ArrayList<String> = ArrayList<String>()
}

open class SmsSettings : IBindableContract
{
}

open class SmsIntegrationDto : IntegrationDto()
{
    open var provider:SmsProvider? = null
}

open class SmsIntegrationListProjection : IntegrationListProjection()
{
    @DataMember
    open var provider:SmsProvider? = null
}

@DataContract
open class WorkflowDto
{
    @DataMember
    open var workflowId:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var definition:WorkflowDefinitionDto? = null

    @DataMember
    open var version:Int? = null

    @DataMember
    open var isPublished:Boolean? = null

    @DataMember
    open var hasDraft:Boolean? = null

    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var disabledReason:String? = null

    @DataMember
    open var draftUpdatedAt:Date? = null

    @DataMember
    open var publishedAt:Date? = null

    @DataMember
    open var createdAt:Date? = null

    @DataMember
    open var updatedAt:Date? = null

    @DataMember
    open var savedByAuthId:String? = null

    @DataMember
    open var versions:ArrayList<WorkflowVersionSummaryDto> = ArrayList<WorkflowVersionSummaryDto>()

    @DataMember
    open var warnings:ArrayList<WorkflowValidationIssueDto> = ArrayList<WorkflowValidationIssueDto>()

    @DataMember
    open var canvas:String? = null
}

@DataContract
open class WorkflowVersionSummaryDto
{
    @DataMember
    open var version:Int? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var stepCount:Int? = null

    @DataMember
    open var publishedAt:Date? = null

    @DataMember
    open var publishedByAuthId:String? = null
}

@DataContract
open class WorkflowVersionDiffDto
{
    @DataMember
    open var fromVersion:Int? = null

    @DataMember
    open var toVersion:Int? = null

    @DataMember
    open var addedSteps:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var removedSteps:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var changedSteps:ArrayList<WorkflowStepDiffDto> = ArrayList<WorkflowStepDiffDto>()

    @DataMember
    open var changedFields:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class WorkflowValidationIssueDto
{
    @DataMember
    open var code:String? = null

    @DataMember
    open var message:String? = null

    @DataMember
    open var path:String? = null

    @DataMember
    open var stepId:String? = null

    @DataMember
    open var line:Int? = null

    @DataMember
    open var column:Int? = null
}

@DataContract
open class WorkflowPortsDto
{
    @DataMember
    open var start:WorkflowPortOutputDto? = null

    @DataMember
    open var startEvent:String? = null

    @DataMember
    open var steps:ArrayList<WorkflowStepPortsDto> = ArrayList<WorkflowStepPortsDto>()
}

@DataContract
open class WorkflowListProjection : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var workflowId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var version:Int? = null

    @DataMember
    open var isPublished:Boolean? = null

    @DataMember
    open var hasDraft:Boolean? = null

    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var disabledReason:String? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var updatedAt:Date? = null

    @DataMember
    open var lastRun:WorkflowLastRunDto? = null

    @DataMember
    open var waitingRuns:Int? = null
}

@DataContract
open class WorkflowSchemaDto
{
    @DataMember
    open var schemaVersion:String? = null

    @DataMember
    open var definition:HashMap<String,Object> = HashMap<String,Object>()

    @DataMember
    open var stepKinds:ArrayList<WorkflowStepKindSchemaDto> = ArrayList<WorkflowStepKindSchemaDto>()

    @DataMember
    open var bindings:ArrayList<WorkflowBindingFamilyDto> = ArrayList<WorkflowBindingFamilyDto>()

    @DataMember
    open var formats:ArrayList<WorkflowFormatDto> = ArrayList<WorkflowFormatDto>()

    @DataMember
    open var startEvents:ArrayList<WorkflowStartOutputDto> = ArrayList<WorkflowStartOutputDto>()

    @DataMember
    open var triggerSchemas:HashMap<String,Object> = HashMap<String,Object>()
}

@DataContract
open class MarketplaceListingProjection : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var slug:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var vendor:String? = null

    @DataMember
    open var category:MarketplaceCategory? = null

    @DataMember
    open var transport:MarketplaceTransport? = null

    @DataMember
    open var source:MarketplaceListingSource? = null

    @DataMember
    open var sourceRef:MarketplaceListingSourceRefDto? = null

    @DataMember
    open var iconUrl:String? = null

    @DataMember
    open var isOfficial:Boolean? = null

    @DataMember
    open var tags:IReadOnlyList<String>? = null

    @DataMember
    open var functionCount:Int? = null

    @DataMember
    open var availability:MarketplaceAvailability? = null

    @DataMember
    open var kind:MarketplaceListingKind? = null

    @DataMember
    open var videoUrl:String? = null
}

@DataContract
open class MarketplaceDiscoveryToolDto
{
    @DataMember
    open var key:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var readOnly:Boolean? = null
}

@DataContract
open class MarketplaceAccessRoleDto
{
    @DataMember
    open var roleId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var scope:String? = null

    @DataMember
    open var isSystem:Boolean? = null

    @DataMember
    open var fixed:Boolean? = null

    @DataMember
    @SerializedName("package") open var Package:MarketplaceAccessLevel? = null

    @DataMember
    open var isCustom:Boolean? = null

    @DataMember
    open var manage:Boolean? = null

    @DataMember
    open var custom:IReadOnlyList<MarketplaceAccessCustomPolicyDto>? = null

    @DataMember
    open var defaultNotApplied:String? = null

    @DataMember
    open var canChange:Boolean? = null
}

@DataContract
open class MarketplaceAccessPackageDto
{
    @DataMember
    open var kind:MarketplaceAccessLevel? = null

    @DataMember
    open var policyId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var exists:Boolean? = null
}

@DataContract
open class MarketplaceAccessToolDto
{
    @DataMember
    open var name:String? = null

    @DataMember
    open var readOnly:Boolean? = null

    @DataMember
    open var grantable:Boolean? = null

    @DataMember
    open var curated:Boolean? = null

    @DataMember
    open var excludedFromFullAccess:Boolean? = null
}

@DataContract
open class MarketplaceAccessFunctionDto
{
    @DataMember
    open var functionId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var functionKey:String? = null
}

@DataContract
open class MarketplaceIntegrationListProjection : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var integrationName:String? = null

    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var listingViewId:String? = null

    @DataMember
    open var vendor:String? = null

    @DataMember
    open var category:MarketplaceCategory? = null

    @DataMember
    open var transport:MarketplaceTransport? = null

    @DataMember
    open var lastIntegrationTestAtUtc:Date? = null

    @DataMember
    open var lastIntegrationTestSucceeded:Boolean? = null

    @DataMember
    open var lastIntegrationTestErrors:IReadOnlyList<String>? = null

    @DataMember
    open var humanDeliveryConfirmedAtUtc:Date? = null

    @DataMember
    open var requiresHumanDeliveryConfirmation:Boolean? = null

    @DataMember
    open var signedIn:Boolean? = null

    @DataMember
    open var signedInAt:Date? = null
}

@DataContract
open class MarketplaceMcpToolDto
{
    @DataMember
    open var name:String? = null

    @DataMember
    open var title:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var inputSchema:String? = null

    @DataMember
    open var readOnlyHint:Boolean? = null

    @DataMember
    open var destructiveHint:Boolean? = null
}

@DataContract
open class MarketplaceValidationStepResultDto
{
    @DataMember
    open var key:String? = null

    @DataMember
    open var label:String? = null

    @DataMember
    open var requiredForFunctions:Boolean? = null

    @DataMember
    open var succeeded:Boolean? = null

    @DataMember
    open var skipped:Boolean? = null

    @DataMember
    open var message:String? = null

    @DataMember
    open var errorCode:String? = null
}

@DataContract
open class MarketplaceAccessChangesDto
{
    @DataMember
    open var readOnlyAdded:IReadOnlyList<String>? = null

    @DataMember
    open var readOnlyRemoved:IReadOnlyList<String>? = null

    @DataMember
    open var notGrantable:IReadOnlyList<String>? = null

    @DataMember
    open var readOnlyHintOverridden:IReadOnlyList<String>? = null

    @DataMember
    open var excludedFromFullAccess:IReadOnlyList<String>? = null
}

@DataContract
open class MarketplaceFunctionProjection : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var integrationViewId:String? = null

    @DataMember
    open var functionKey:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var mappingCount:Int? = null

    @DataMember
    open var sources:IReadOnlyList<String>? = null
}

@DataContract
open class MarketplaceFunctionRunDto
{
    @DataMember
    open var firedAt:Date? = null

    @DataMember
    open var event:String? = null

    @DataMember
    open var source:String? = null

    @DataMember
    open var functionId:String? = null

    @DataMember
    open var runAsUserId:String? = null

    @DataMember
    open var succeeded:Boolean? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var durationMs:Long? = null

    @DataMember
    open var error:String? = null

    @DataMember
    open var errorCode:String? = null

    @DataMember
    open var errorText:String? = null

    @DataMember
    open var vendorRequestId:String? = null

    @DataMember
    open var correlationId:String? = null

    @DataMember
    open var hasDetails:Boolean? = null

    @DataMember
    open var triggerId:String? = null

    @DataMember
    open var taskId:String? = null

    @DataMember
    open var input:String? = null

    @DataMember
    open var integrationId:String? = null

    @DataMember
    open var toolName:String? = null
}

@DataContract
open class MarketplaceDiscoveryCategoryDto
{
    @DataMember
    open var key:String? = null

    @DataMember
    open var title:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var listings:Int? = null

    @DataMember
    open var connected:Int? = null

    @DataMember
    open var ready:Int? = null
}

@DataContract
open class MarketplaceDiscoveryItemDto
{
    @DataMember
    open var state:MarketplaceDiscoveryState? = null

    @DataMember
    open var source:MarketplaceListingSource? = null

    @DataMember
    open var vendor:String? = null

    @DataMember
    open var title:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var listingViewId:String? = null

    @DataMember
    open var integrationViewId:String? = null

    @DataMember
    open var functionViewId:String? = null

    @DataMember
    open var toolKey:String? = null

    @DataMember
    open var readOnly:Boolean? = null

    @DataMember
    open var nextStep:MarketplaceDiscoveryNextStep? = null

    @DataMember
    open var missing:IReadOnlyList<MarketplaceDiscoveryMissing>? = null

    @DataMember
    open var tools:IReadOnlyList<MarketplaceDiscoveryToolDto>? = null

    @DataMember
    open var moreTools:Int? = null
}

open class CodeIntegrationDto : IntegrationDto()
{
    open var provider:CodeProvider? = null
}

open class CodeIntegrationListProjection : IntegrationListProjection()
{
    @DataMember
    open var provider:CodeProvider? = null
}

@DataContract
open class CodeFunctionDescriptorDto
{
    @DataMember
    open var functionId:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var runtime:String? = null

    @DataMember
    open var region:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var lastModified:Date? = null

    @DataMember
    open var tags:HashMap<String,String>? = null

    @DataMember
    open var arn:String? = null
}

@DataContract
open class CodeFunctionQualifierDto
{
    @DataMember
    open var name:String? = null

    @DataMember
    open var kind:CodeFunctionQualifierKindDto? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var targetVersion:String? = null
}

@DataContract
open class CodeFunctionRunDto
{
    @DataMember
    open var firedAt:Date? = null

    @DataMember
    open var event:String? = null

    @DataMember
    open var source:String? = null

    @DataMember
    open var succeeded:Boolean? = null

    @DataMember
    open var statusCode:Int? = null

    @DataMember
    open var durationMs:Long? = null

    @DataMember
    open var error:String? = null

    @DataMember
    open var requestId:String? = null

    @DataMember
    open var input:String? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var executionIdentityName:String? = null

    @DataMember
    open var executionIdentityIsDefault:Boolean? = null

    @DataMember
    open var triggerRunId:String? = null
}

@DataContract
open class WorkflowRunErrorDto
{
    @DataMember
    open var code:String? = null

    @DataMember
    open var stepId:String? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var message:String? = null
}

@DataContract
open class WorkflowRunDto
{
    @DataMember
    open var runId:String? = null

    @DataMember
    open var workflowId:String? = null

    @DataMember
    open var version:Int? = null

    @DataMember
    open var isDraft:Boolean? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var source:String? = null

    @DataMember
    open var startedBy:WorkflowRunActorDto? = null

    @DataMember
    open var triggerId:String? = null

    @DataMember
    open var taskId:String? = null

    @DataMember
    open var parentRunId:String? = null

    @DataMember
    open var depth:Int? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var correlationId:String? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var executionIdentityName:String? = null

    @DataMember
    open var executionIdentityIsDefault:Boolean? = null

    @DataMember
    open var startedAt:Date? = null

    @DataMember
    open var finishedAt:Date? = null

    @DataMember
    open var durationMs:Long? = null

    @DataMember
    open var waitingOn:ArrayList<WorkflowWaitingOnDto> = ArrayList<WorkflowWaitingOnDto>()

    @DataMember
    open var error:WorkflowRunErrorDto? = null

    @DataMember
    open var output:Object? = null

    @DataMember
    open var stepRuns:Int? = null

    @DataMember
    open var steps:ArrayList<WorkflowRunStepDto> = ArrayList<WorkflowRunStepDto>()

    @DataMember
    open var request:HashMap<String,Object>? = null

    @DataMember
    open var trigger:HashMap<String,Object>? = null
}

@DataContract
open class WorkflowRunListProjection
{
    @DataMember
    open var runId:String? = null

    @DataMember
    open var workflowId:String? = null

    @DataMember
    open var version:Int? = null

    @DataMember
    open var isDraft:Boolean? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var source:String? = null

    @DataMember
    open var startedAt:Date? = null

    @DataMember
    open var finishedAt:Date? = null

    @DataMember
    open var durationMs:Long? = null

    @DataMember
    open var startedBy:WorkflowRunActorDto? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var executionIdentityName:String? = null

    @DataMember
    open var executionIdentityIsDefault:Boolean? = null

    @DataMember
    open var currentStepIds:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var waitingOn:ArrayList<WorkflowWaitingOnDto> = ArrayList<WorkflowWaitingOnDto>()

    @DataMember
    open var error:WorkflowRunErrorDto? = null
}

@DataContract
open class TenantLogEntryDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var timestamp:Date? = null

    @DataMember
    open var module:String? = null

    @DataMember
    open var level:String? = null

    @DataMember
    open var eventCode:String? = null

    @DataMember
    open var title:String? = null

    @DataMember
    open var message:String? = null

    @DataMember
    open var correlationId:String? = null

    @DataMember
    open var traceId:String? = null

    @DataMember
    open var spanId:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var origin:String? = null

    @DataMember
    open var meta:IReadOnlyDictionary<String, String>? = null
}

@DataContract
open class PushTemplateListProjection : TemplateListProjection()
{
    @DataMember
    open var languages:ArrayList<String> = ArrayList<String>()
}

open class PushSettings
{
    open var marketingTags:ArrayList<TagDefinitionDto>? = null
    open var transactionalTags:ArrayList<TagDefinitionDto>? = null
}

open class PushIntegrationDto : IntegrationDto()
{
    open var provider:PushProvider? = null
}

open class PushIntegrationListProjection : IntegrationListProjection()
{
    @DataMember
    open var provider:PushProvider? = null
}

@DataContract
open class PushDeviceListProjection
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var userId:String? = null

    @DataMember
    open var userDisplayName:String? = null

    @DataMember
    open var userEmail:String? = null

    @DataMember
    open var deviceOs:String? = null

    @DataMember
    open var token:String? = null

    @DataMember
    open var brand:String? = null

    @DataMember
    open var manufacturer:String? = null

    @DataMember
    open var modelName:String? = null

    @DataMember
    open var deviceName:String? = null

    @DataMember
    open var deviceType:String? = null

    @DataMember
    open var osName:String? = null

    @DataMember
    open var osVersion:String? = null

    @DataMember
    open var platformApiLevel:Int? = null

    @DataMember
    open var platform:String? = null

    @DataMember
    open var appVersion:String? = null

    @DataMember
    open var installationId:String? = null

    @DataMember
    open var locale:String? = null

    @DataMember
    open var timeZone:String? = null

    @DataMember
    open var updatedAtUtc:Date? = null
}

@DataContract
open class TeamPushDeviceListProjection : PushDeviceListProjection()
{
    @DataMember
    open var ownerKind:String? = null

    @DataMember
    open var ownerName:String? = null

    @DataMember
    open var ownerEmail:String? = null
}

open class InAppNotificationDto
{
    open var id:String? = null
    open var projectId:String? = null
    open var userId:String? = null
    open var channel:String? = null
    open var eventName:String? = null
    open var payloadJson:String? = null
    open var isRead:Boolean? = null
    open var seenAtUtc:Date? = null
    open var readAtUtc:Date? = null
    open var createdAtUtc:Date? = null
}

open class PaymentsWebhookLogEntry
{
    open var runId:String? = null
    open var integrationId:String? = null
    open var source:String? = null
    open var env:String? = null
    open var eventName:String? = null
    open var providerEventId:String? = null
    open var statusCode:Int? = null
    open var description:String? = null
    open var receivedOn:Date? = null
}

open class PaymentsWebhookRunDto
{
    open var id:String? = null
    open var callId:String? = null
    open var env:String? = null
    open var integrationId:String? = null
    open var source:String? = null
    open var receivedOn:Date? = null
    open var statusCode:Int? = null
    open var outcome:String? = null
    open var reason:String? = null
    open var description:String? = null
    open var eventName:String? = null
    open var providerEventId:String? = null
    open var correlationId:String? = null
    open var fact:PaymentEventDto? = null
    open var order:PaymentsWebhookRunOrderDto? = null
    open var actions:ArrayList<PaymentsWebhookRunActionDto> = ArrayList<PaymentsWebhookRunActionDto>()
    open var part:Int? = null
    open var parts:Int? = null
}

open class PaymentsWebhookRunDetailsDto
{
    open var run:PaymentsWebhookRunDto? = null
    open var raw:PaymentsWebhookRawCallDto? = null
}

@DataContract
open class PaymentTriggerDto : TriggerDto()
{
    @DataMember
    @SerializedName("when") open var When:PaymentTriggerType? = null

    @DataMember
    open var integrations:ArrayList<String>? = null

    @DataMember
    open var events:ArrayList<String>? = null
}

@DataContract
open class PaymentTriggerProjectionList : TriggerProjectionList()
{
    @DataMember
    @SerializedName("type") open var Type:PaymentTriggerType? = null

    @DataMember
    open var integrations:ArrayList<String>? = null

    @DataMember
    open var events:ArrayList<String>? = null
}

open class PaymentsIntegrationDto : IntegrationDto()
{
    open var gatewayPlatform:PaymentGatewayPlatform? = null
    open var connection:PaymentsIntegrationConnectionDto? = null
}

open class PaymentsIntegrationListProjection : IntegrationListProjection()
{
    @DataMember
    open var gatewayPlatform:PaymentGatewayPlatform? = null
}

open class LoggingIntegrationDto : IntegrationDto()
{
    open var provider:LoggingProvider? = null
}

open class LoggingIntegrationListProjection : IntegrationListProjection()
{
    @DataMember
    open var provider:LoggingProvider? = null

    @DataMember
    open var env:String? = null
}

open class AgentOnboardingSnippet
{
    open var client:String? = null
    open var config:String? = null
    open var auth:String? = null
    open var kind:String? = null
    open var recommended:Boolean? = null
}

open class AiProjectContextWireDto
{
    open var version:String? = null
    open var caller:AiProjectContextCallerWireDto? = null
    open var projects:ArrayList<AiProjectContextProjectWireDto> = ArrayList<AiProjectContextProjectWireDto>()
    open var hints:ArrayList<String> = ArrayList<String>()
}

open class AiToolManifestItem
{
    open var name:String? = null
    open var description:String? = null
    open var toolsets:ArrayList<String> = ArrayList<String>()
    open var requiresConfirmation:Boolean? = null
    open var parameters:ArrayList<AiToolManifestParameter> = ArrayList<AiToolManifestParameter>()
}

open class ScaffoldStep
{
    open var order:Int? = null
    open var kind:String? = null
    open var title:String? = null
    open var tool:String? = null
    open var arguments:JsonObject? = null
    open var checkTool:String? = null
    open var templateRef:String? = null
}

open class ScaffoldIssue
{
    @SerializedName("where") open var Where:String? = null
    open var code:String? = null
    open var message:String? = null
}

open class ScaffoldApplyReport
{
    open var completed:Boolean? = null
    open var projectId:String? = null
    open var projectUrl:String? = null
    open var summary:String? = null
    open var steps:ArrayList<ScaffoldStepReportWithLink> = ArrayList<ScaffoldStepReportWithLink>()
}

open class TemplatePreview
{
    open var channel:String? = null
    open var ok:Boolean? = null
    open var parts:IReadOnlyList<TemplatePreviewPartResult>? = null
    open var errors:IReadOnlyList<String>? = null
}

open class ProjectBriefSnapshotWireDto
{
    open var projectId:String? = null
    open var upToSeq:Long? = null
    open var atUtc:Date? = null
    open var requirements:ArrayList<ProjectBriefRequirementWireDto> = ArrayList<ProjectBriefRequirementWireDto>()
    open var decisions:ArrayList<ProjectBriefDecisionWireDto> = ArrayList<ProjectBriefDecisionWireDto>()
    open var openAssumptions:ArrayList<ProjectBriefAssumptionWireDto> = ArrayList<ProjectBriefAssumptionWireDto>()
    open var summary:String? = null
}

open class ProjectBriefEventWireDto
{
    open var id:String? = null
    open var projectId:String? = null
    open var seq:Long? = null
    open var atUtc:Date? = null
    open var kind:String? = null
    open var requirementId:String? = null
    open var supersedesEventId:String? = null
    open var text:String? = null
    open var confidence:Double? = null
    open var sources:ArrayList<ProjectBriefSourceWireDto> = ArrayList<ProjectBriefSourceWireDto>()
    open var origin:String? = null
    open var satisfiedBy:ArrayList<ProjectBriefSatisfiedByWireDto> = ArrayList<ProjectBriefSatisfiedByWireDto>()
}

open class AiSkillDto
{
    open var name:String? = null
    open var description:String? = null
    open var uri:String? = null
    open var files:ArrayList<AiSkillFileDto> = ArrayList<AiSkillFileDto>()
}

open class AppTemplateCardDto
{
    open var id:String? = null
    open var name:String? = null
    open var version:Int? = null
    open var tags:ArrayList<String> = ArrayList<String>()
    open var summary:String? = null
    open var collections:ArrayList<AppTemplateCollectionDto> = ArrayList<AppTemplateCollectionDto>()
    open var matchedTags:ArrayList<String> = ArrayList<String>()
}

open class AppTemplateCollectionSpecDto
{
    open var fileName:String? = null
    open var json:String? = null
}

open class SchemaTemplateCardDto
{
    open var id:String? = null
    open var title:String? = null
    open var summary:String? = null
    open var aliases:ArrayList<String> = ArrayList<String>()
    open var tags:ArrayList<String> = ArrayList<String>()
    open var usesBlocks:ArrayList<String> = ArrayList<String>()
    open var usesTaxonomies:ArrayList<String> = ArrayList<String>()
    open var related:ArrayList<String> = ArrayList<String>()
    open var matchedOn:ArrayList<String> = ArrayList<String>()
}

open class EntityGraphEntityDto
{
    open var id:String? = null
    open var related:ArrayList<String> = ArrayList<String>()
    open var ifDocument:String? = null
}

@DataContract
open class AiTriggerProjectionList : TriggerProjectionList()
{
    @DataMember
    @SerializedName("type") open var Type:AiTriggerType? = null
}

@DataContract
open class AiTriggerDto : TriggerDto()
{
    @DataMember
    @SerializedName("when") open var When:AiTriggerType? = null
}

@DataContract
open class AiRoleDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var isSystem:Boolean? = null

    @DataMember
    open var environments:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class AiProjectRolesDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var roles:ArrayList<AiRoleDto> = ArrayList<AiRoleDto>()
}

open class EmbeddingIntegrationDto : IntegrationDto()
{
    open var provider:EmbeddingProvider? = null
    open var model:String? = null
    open var dimension:Int? = null
    open var baseUrl:String? = null
    open var isConfigured:Boolean? = null
}

open class EmbeddingIntegrationListProjection : IntegrationListProjection()
{
    open var embeddingProvider:EmbeddingProvider? = null
    open var model:String? = null
    open var dimension:Int? = null
    open var isConfigured:Boolean? = null
}

open class LlmIntegrationDto : IntegrationDto()
{
    open var provider:LlmProvider? = null
    open var baseUrl:String? = null
    open var defaultModel:String? = null
    open var isConfigured:Boolean? = null
    open var isSystemOwned:Boolean? = null
    open var isDefault:Boolean? = null
    open var models:ArrayList<LlmModelOptionDto> = ArrayList<LlmModelOptionDto>()
}

open class LlmIntegrationListProjection : IntegrationListProjection()
{
    open var llmProvider:LlmProvider? = null
    open var baseUrl:String? = null
    open var defaultModel:String? = null
    open var isDefault:Boolean? = null
    open var models:ArrayList<LlmModelOptionDto> = ArrayList<LlmModelOptionDto>()
}

@DataContract
open class LlmModelSuggestionDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var provider:LlmProvider? = null

    @DataMember
    open var vendor:String? = null

    @DataMember
    open var modelId:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var tags:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var contextWindow:Int? = null

    @DataMember
    open var order:Int? = null

    @DataMember
    open var modelsPageUrl:String? = null

    @DataMember
    open var checkedOn:String? = null
}

open class McpIntegrationDto : IntegrationDto()
{
    open var provider:McpProvider? = null
    open var transport:McpTransport? = null
    open var metadata:McpMetadata? = null
    open var isConfigured:Boolean? = null
    open var isSystemOwned:Boolean? = null
    open var command:String? = null
    open var args:ArrayList<String>? = null
    open var serverUrl:String? = null
    open var auth:McpAuth? = null
}

open class McpIntegrationListProjection : IntegrationListProjection()
{
    open var mcpProvider:McpProvider? = null
    open var transport:McpTransport? = null
    open var category:String? = null
    open var description:String? = null
    open var icon:String? = null
}

interface IVirtualFile
{
    var virtualPathProvider:IVirtualPathProvider?
    var extension:String?
    var length:Long?
}

@Flags()
enum class CacheControl(val value:Int)
{
    @SerializedName("0") None(0),
    @SerializedName("1") Public(1),
    @SerializedName("2") Private(2),
    @SerializedName("4") MustRevalidate(4),
    @SerializedName("8") NoCache(8),
    @SerializedName("16") NoStore(16),
    @SerializedName("32") NoTransform(32),
    @SerializedName("64") ProxyRevalidate(64),
}

interface IContentTypeWriter
{
}

interface IRequest
{
    var originalRequest:Object?
    var response:IResponse?
    var operationName:String?
    var verb:String?
    var requestAttributes:RequestAttributes?
    var requestPreferences:IRequestPreferences?
    var dto:Object?
    var contentType:String?
    var isLocal:Boolean?
    var userAgent:String?
    var cookies:HashMap<String,Cookie>?
    var responseContentType:String?
    var hasExplicitResponseContentType:Boolean?
    var items:HashMap<String,Object>?
    var headers:NameValueCollection?
    var queryString:NameValueCollection?
    var formData:NameValueCollection?
    var useBufferedStream:Boolean?
    var rawUrl:String?
    var absoluteUri:String?
    var userHostAddress:String?
    var remoteIp:String?
    var authorization:String?
    var isSecureConnection:Boolean?
    var acceptTypes:ArrayList<String>?
    var pathInfo:String?
    var originalPathInfo:String?
    var inputStream:InputStream?
    var contentLength:Long?
    var files:ArrayList<IHttpFile>?
    var urlReferrer:Uri?
    var requestAborted:CancellationToken?
}

@DataContract
open class SchedulerTaskListProjection : IHasViewId
{
    @DataMember
    open var taskId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var cron:String? = null

    @DataMember
    @SerializedName("type") open var Type:SchedulerTaskType? = null

    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var isFailing:Boolean? = null

    @DataMember
    open var lastFailureReason:String? = null

    @DataMember
    open var lastFailedAtUnix:Long? = null

    @DataMember
    open var endsAtUnix:Long? = null

    @DataMember
    open var hasEnded:Boolean? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    override var viewId:String? = null
}

@DataContract
open class SchedulerTaskRunDto
{
    @DataMember
    open var logId:String? = null

    @DataMember
    open var atUtc:Date? = null

    @DataMember
    open var atUnix:Long? = null

    @DataMember
    open var outcome:SchedulerTaskRunOutcome? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var detail:String? = null

    @DataMember
    open var correlationId:String? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var executionIdentityName:String? = null

    @DataMember
    open var executionIdentityIsDefault:Boolean? = null

    @DataMember
    open var answer:SchedulerTaskRunAnswerDto? = null
}

open class ResolvedResourceEntry
{
    open var ref:ResourceRefDto? = null
    open var status:ResolvedRefStatus? = null
    open var resolved:Object? = null
    open var diagnostic:String? = null
}

@DataContract
open class UserAiPlanDto
{
    @DataMember
    open var userId:String? = null

    @DataMember
    open var planId:String? = null

    @DataMember
    open var planName:String? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var roleId:String? = null
}

@DataContract
open class UserDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var projectId:String? = null

    @DataMember
    open var primaryEmail:String? = null

    @DataMember
    open var primaryPhone:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var firstName:String? = null

    @DataMember
    open var lastName:String? = null

    @DataMember
    open var fullName:String? = null

    @DataMember
    open var company:String? = null

    @DataMember
    open var locale:String? = null

    @DataMember
    open var timeZone:String? = null

    @DataMember
    open var gender:String? = null

    @DataMember
    open var birthDate:Long? = null

    @DataMember
    open var addressLine1:String? = null

    @DataMember
    open var addressLine2:String? = null

    @DataMember
    open var country:String? = null

    @DataMember
    open var city:String? = null

    @DataMember
    open var state:String? = null

    @DataMember
    open var postalCode:String? = null

    @DataMember
    open var tags:ArrayList<String>? = null

    @DataMember
    open var roles:ArrayList<String>? = null

    @DataMember
    open var lifecycle:String? = null

    @DataMember
    open var sourceOfCreation:String? = null

    @DataMember
    open var mergedIntoContactId:String? = null

    @DataMember
    open var createdOn:Date? = null

    @DataMember
    open var modifiedOn:Date? = null

    @DataMember
    open var auths:ArrayList<AuthDto>? = null

    @DataMember
    open var marketingPreferences:HashMap<String,ChannelSubscriptionStateDto>? = null
}

@DataContract
open class ContactRolesRepairDto
{
    @DataMember(Name="dryRun")
    @SerializedName("dryRun")
    open var dryRun:Boolean? = null

    @DataMember(Name="contactsWithoutRoles")
    @SerializedName("contactsWithoutRoles")
    open var contactsWithoutRoles:Int? = null

    @DataMember(Name="contactsToRepair")
    @SerializedName("contactsToRepair")
    open var contactsToRepair:Int? = null

    @DataMember(Name="contactsRepaired")
    @SerializedName("contactsRepaired")
    open var contactsRepaired:Int? = null

    @DataMember(Name="contactsWithoutLoginRoleIds")
    @SerializedName("contactsWithoutLoginRoleIds")
    open var contactsWithoutLoginRoleIds:Int? = null

    @DataMember(Name="legacyRoleNamesIgnored")
    @SerializedName("legacyRoleNamesIgnored")
    open var legacyRoleNamesIgnored:Int? = null
}

@DataContract
open class PublicFolderDto
{
    @DataMember(Order=1)
    open var path:String? = null

    @DataMember(Order=2)
    open var publicId:String? = null

    @DataMember(Order=3)
    open var publicUrl:String? = null

    @DataMember(Order=4)
    open var inherited:Boolean? = null
}

open class CollectionImportDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var schema:SchemaRefDto? = null

    @DataMember
    open var file:FileResourceRefDto? = null

    @DataMember
    open var errorFile:FileResourceRefDto? = null

    @DataMember
    open var delimiter:String? = null

    @DataMember
    open var hasHeader:Boolean? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var totalRows:Long? = null

    @DataMember
    open var totalImported:Long? = null

    @DataMember
    open var totalErrors:Long? = null

    @DataMember
    open var failureReason:String? = null

    @DataMember
    open var mapping:ArrayList<ImportColumnMappingDto>? = null

    @DataMember
    open var createdOn:Date? = null

    @DataMember
    open var startedOn:Date? = null

    @DataMember
    open var completedOn:Date? = null
}

open class ImportUploadTargetDto
{
    @DataMember
    open var url:String? = null

    @DataMember
    open var contentType:String? = null

    @DataMember
    open var file:FileResourceRefDto? = null
}

open class ImportFileAnalysisDto
{
    @DataMember
    open var file:FileResourceRefDto? = null

    @DataMember
    open var columns:ArrayList<ImportFileColumnDto> = ArrayList<ImportFileColumnDto>()

    @DataMember
    open var sampleRowCount:Int? = null
}

@DataContract
open class EmailCampaignDto : CampaignDto()
{
    @DataMember
    open var deliverySettings:EmailCampaignDeliverySettingsDto? = null

    @DataMember
    open var template:EmailTemplateDto? = null

    @DataMember
    open var validationIntegrationId:String? = null

    @DataMember
    open var attachmentFileIds:ArrayList<String>? = null

    @DataMember
    open var testOfIntegrationId:String? = null

    @DataMember
    open var transactionalKind:String? = null

    @DataMember
    open var templateIsSystem:Boolean? = null
}

@DataContract
open class EmailCampaignListProjection
{
    @DataMember
    open var viewId:String? = null

    @DataMember
    open var templateName:String? = null

    @DataMember
    open var templateId:String? = null

    @DataMember
    open var integrationId:String? = null

    @DataMember
    open var language:String? = null

    @DataMember
    open var strategy:String? = null

    @DataMember
    open var latestStatus:CampaignStatus? = null

    @DataMember
    open var createdOn:Date? = null

    @DataMember
    open var outcome:CampaignOutcomeDto? = null

    @DataMember
    open var testOfIntegrationId:String? = null

    @DataMember
    open var transactionalKind:String? = null
}

@DataContract
open class EmailCampaignBatchDto : CampaignBatchDto()
{
    @DataMember
    open var recipients:EmailRecipientsDto? = null

    @DataMember
    open var messageCount:Long? = null

    @DataMember
    open var lastMessageOn:Date? = null
}

@DataContract
open class EmailCampaignBatchNotificationDto : CampaignBatchNotificationDto()
{
    @DataMember
    open var subject:String? = null

    @DataMember
    open var recipients:EmailRecipientsDto? = null

    @DataMember
    open var removedRecipients:ArrayList<RemovedRecipientDto>? = null

    @DataMember
    open var content:EmailMessageContentDto? = null

    @DataMember
    open var attachments:ArrayList<SentAttachmentDto>? = null

    @DataMember
    open var transactionalKind:String? = null

    @DataMember
    open var templateId:String? = null

    @DataMember
    open var templateName:String? = null

    @DataMember
    open var env:String? = null
}

open class BatchStatusChangeEntryDto
{
    open var time:Date? = null
    open var status:CampaignBatchStatus? = null
    open var errors:ArrayList<ErrorDto>? = null
}

@DataContract
open class CampaignStatsDto
{
    @DataMember
    open var batches:Int? = null

    @DataMember
    open var sent:Int? = null

    @DataMember
    open var failed:Int? = null

    @DataMember
    open var failedRetryable:Int? = null

    @DataMember
    open var cancelled:Int? = null

    @DataMember
    open var blocked:Int? = null

    @DataMember
    open var inProgress:Int? = null

    @DataMember
    open var removedRecipients:Int? = null

    @DataMember
    open var delivered:Int? = null

    @DataMember
    open var bounced:Int? = null

    @DataMember
    open var complained:Int? = null

    @DataMember
    open var rejected:Int? = null

    @DataMember
    open var successRate:BigDecimal? = null
}

@DataContract
open class SmsCampaignDto : CampaignDto()
{
    @DataMember
    open var recipients:SmsCampaignDeliverySettingsDto? = null

    @DataMember
    open var template:SmsTemplateDto? = null
}

@DataContract
open class SmsCampaignBatchDto : CampaignBatchDto()
{
    @DataMember
    open var recipients:SmsRecipientsDto? = null
}

@DataContract
open class SmsCampaignBatchNotificationDto : CampaignBatchNotificationDto()
{
    @DataMember
    open var recipients:SmsRecipientsDto? = null

    @DataMember
    open var content:SmsMessageContentDto? = null
}

@DataContract
open class PushAudienceCountDto
{
    @DataMember
    open var devices:Int? = null

    @DataMember
    open var recipients:Int? = null

    @DataMember
    open var skippedUserIds:Int? = null

    @DataMember
    open var isCapped:Boolean? = null
}

@DataContract
open class PushCampaignDto : CampaignDto()
{
    @DataMember
    open var recipients:PushCampaignDeliverySettingsDto? = null

    @DataMember
    open var template:PushTemplateDto? = null
}

@DataContract
open class PushCampaignBatchDto : CampaignBatchDto()
{
    @DataMember
    open var recipients:PushRecipientsDto? = null
}

@DataContract
open class PushCampaignBatchNotificationDto : CampaignBatchNotificationDto()
{
    @DataMember
    open var subject:String? = null

    @DataMember
    open var recipients:PushRecipientsDto? = null

    @DataMember
    open var content:PushMessageContentDto? = null

    @DataMember
    open var readBy:ArrayList<NotificationReadMarkDto>? = null
}

open class ProjectComplianceDto
{
    open var regimes:ArrayList<String> = ArrayList<String>()
    open var consentPurposes:ArrayList<ConsentPurposeDto> = ArrayList<ConsentPurposeDto>()
    open var retentionWindows:ArrayList<RetentionWindowDto> = ArrayList<RetentionWindowDto>()
}

open class LegalHoldDto
{
    open var id:String? = null
    open var subjectKind:String? = null
    open var subjectId:String? = null
    open var reason:String? = null
    open var placedAt:Date? = null
    open var placedBy:String? = null
    open var releasedAt:Date? = null
    open var releasedBy:String? = null
}

open class DsarRequestDto
{
    open var id:String? = null
    open var subjectKind:String? = null
    open var subjectId:String? = null
    open var status:String? = null
    open var receivedAt:Date? = null
    open var slaDeadline:Date? = null
    open var autoApproveAt:Date? = null
    open var decidedAt:Date? = null
    open var decidedBy:String? = null
    open var rejectionReason:String? = null
}

open class ComplianceAuditEntryDto
{
    open var id:String? = null
    open var timestamp:Date? = null
    open var action:String? = null
    open var subjectKind:String? = null
    open var subjectId:String? = null
    open var reason:String? = null
    open var metadata:HashMap<String,String>? = null
}

open class AccountComplianceDto
{
    open var dsarMode:String? = null
    open var dsarDelayDays:Int? = null
    open var autoForwardAdvisories:Boolean? = null
    open var securityContact:String? = null
}

@DataContract
open class SupportCaseDetailDto
{
    @DataMember
    @SerializedName("case") open var Case:SupportCaseDto? = null

    @DataMember
    open var messages:ArrayList<SupportCaseMessageDto> = ArrayList<SupportCaseMessageDto>()

    @DataMember
    open var attachments:ArrayList<SupportCaseAttachmentDto> = ArrayList<SupportCaseAttachmentDto>()
}

@DataContract
open class SupportCaseListProjection : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var projectId:String? = null

    @DataMember
    open var reporterId:String? = null

    @DataMember
    open var kind:SupportCaseKind? = null

    @DataMember
    open var severity:SupportCaseSeverity? = null

    @DataMember
    open var status:SupportCaseStatus? = null

    @DataMember
    open var customerStatus:SupportCustomerStatus? = null

    @DataMember
    open var subject:String? = null

    @DataMember
    open var openedOn:Long? = null

    @DataMember
    open var messageCount:Int? = null

    @DataMember
    open var lastMessageOn:Long? = null

    @DataMember
    open var lastMessageAuthorKind:SupportMessageAuthorKind? = null

    @DataMember
    open var source:SupportCaseSource? = null

    @DataMember
    open var automatic:Boolean? = null

    @DataMember
    open var attachmentCount:Int? = null
}

@DataContract
open class SupportCaseAttachmentDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var caseId:String? = null

    @DataMember
    open var fileName:String? = null

    @DataMember
    open var sizeBytes:Long? = null

    @DataMember
    open var contentType:String? = null

    @DataMember
    open var addedByKind:SupportMessageAuthorKind? = null

    @DataMember
    open var addedById:String? = null

    @DataMember
    open var addedOn:Long? = null

    @DataMember
    open var addedByYou:Boolean? = null

    @DataMember
    open var canDelete:Boolean? = null
}

@DataContract
open class DiagnosticPackDescriptorDto
{
    @DataMember
    open var name:String? = null

    @DataMember
    open var version:Int? = null

    @DataMember
    open var summary:String? = null

    @DataMember
    open var steps:ArrayList<DiagnosticPackStepDescriptorDto> = ArrayList<DiagnosticPackStepDescriptorDto>()
}

@DataContract
open class DiagnosticPackRunResultDto
{
    @DataMember
    open var packName:String? = null

    @DataMember
    open var packVersion:Int? = null

    @DataMember
    open var caseId:String? = null

    @DataMember
    open var steps:ArrayList<DiagnosticPackStepResultDto> = ArrayList<DiagnosticPackStepResultDto>()
}

@DataContract
open class DiagnosticEchoDto
{
    @DataMember
    open var containerName:String? = null

    @DataMember
    open var isManagedService:Boolean? = null

    @DataMember
    open var apiVersion:String? = null

    @DataMember
    open var hubVersion:String? = null

    @DataMember
    open var release:String? = null

    @DataMember
    open var runtime:String? = null

    @DataMember
    open var hubUrl:String? = null

    @DataMember
    open var apiUrl:String? = null

    @DataMember
    open var licensePresent:Boolean? = null

    @DataMember
    open var regions:ArrayList<DiagnosticEchoRegionDto>? = null
}

@DataContract
open class DiagnosticEventsPageDto
{
    @DataMember
    open var stream:String? = null

    @DataMember
    open var from:Long? = null

    @DataMember
    open var count:Int? = null

    @DataMember
    open var hasMore:Boolean? = null

    @DataMember
    open var nextFrom:Long? = null

    @DataMember
    open var items:ArrayList<DiagnosticEventItemDto> = ArrayList<DiagnosticEventItemDto>()
}

@DataContract
open class DiagnosticLogsResponse
{
    @DataMember
    open var list:PaginatedResponse<TenantLogEntryDto>? = null
}

@DataContract
open class DiagnosticRedisInspectDto
{
    @DataMember
    open var keyPattern:String? = null

    @DataMember
    open var cacheKey:String? = null

    @DataMember
    open var isList:Boolean? = null

    @DataMember
    open var item:HashMap<String,Object>? = null

    @DataMember
    open var listItems:ArrayList<DiagnosticRedisListItemDto>? = null

    @DataMember
    open var hasMore:Boolean? = null

    @DataMember
    open var startingAfter:String? = null
}

@DataContract
open class DiagnosticHealthCheckDto
{
    @DataMember
    open var checkId:String? = null

    @DataMember
    open var isHealthy:Boolean? = null

    @DataMember
    open var statusCode:Int? = null

    @DataMember
    open var detail:String? = null
}

@DataContract
enum class EmailProvider
{
    Smtp,
    SendGrid,
    MailGun,
    AwsSes,
    Fake,
    AzureCommunication,
}

enum class SmtpPorts(val value:Int)
{
    Default(25),
    Ssl(465),
    Tls(587),
    Fallback(2525),
}

enum class CloudAuthMode
{
    AccessKey,
    Keyless,
    CrossAccountRole,
}

enum class MailGunRegion
{
    Us,
    Eu,
}

enum class EmailCampaignRecipientsSourceTypes
{
    AllUsers,
    SpecifiedUsers,
    AccountUsers,
    Email,
    Collection,
    TriggerSubject,
}

enum class CollectionEmailCampaignRecipientField
{
    User,
    Email,
}

enum class MembershipTriggerType
{
    OnRegistered,
    OnInvited,
    OnVerified,
    OnUpdated,
    OnDeleted,
    OnBlocked,
    OnReactivated,
    OnUserCreated,
}

enum class SchemaTriggerType
{
    OnInserted,
    OnDeleted,
    OnUpdated,
    OnInsertedMany,
    OnUpdatedMany,
    OnDeletedMany,
}

enum class FilesTriggerType
{
    OnFileUploaded,
    OnFileDeleted,
}

enum class PaymentTriggerType
{
    OnOrderCreated,
    OnOrderPaid,
    OnWebhookCallReceived,
    OnOrderPaymentChanged,
}

enum class DatabaseProvider
{
    MongoDbConnectionString,
    CodeMashMongoDbAtlasFlexManaged,
}

enum class LoggingProvider
{
    Console,
    NorbixLogging,
    DataDog,
    NewRelic,
    Sentry,
    GrafanaLoki,
    Axiom,
    ElasticCloud,
    AwsCloudWatch,
    GcpCloudLogging,
    AzureMonitorLogs,
    GenericHttp,
    Kafka,
    Amqp,
    Prometheus,
    AzureOTel,
    Splunk,
    ElasticSearch,
    Kibana,
    LocalFile,
    AwsS3,
    AwsKinesis,
    MongoDB,
    InternalKafka,
}

enum class AwsS3LoggingIntegrationType
{
    Iam,
    CrossAccountRole,
    Keyless,
}

enum class MembershipProvider
{
    AppleSignIn,
    GoogleSignIn,
    Google,
    Facebook,
    X,
    GitHub,
    LinkedIn,
    Okta,
    Microsoft,
}

enum class PaymentGatewayPlatform
{
    Stripe,
    Adyen,
    Paddle,
    LemonSqueezy,
    AppleInApp,
    GoogleInApp,
    Shopify,
    WooCommerce,
    Magento,
    PayPal,
    Braintree,
    AuthorizeNet,
    CheckOutCom,
    Mollie,
    Worldpay,
    Montonio,
    Neopay,
}

@DataContract
enum class PushProvider
{
    AppleApns,
    SafariWeb,
    SafariPush,
    AndroidFirebase,
    ChromeWeb,
    FirefoxWeb,
    EdgeWeb,
    ChromePush,
    CodeMashIosApp,
    CodeMashAndroidApp,
    CodeMashSafariPlugin,
    CodeMashSafariWeb,
    CodeMashChromePlugin,
    CodeMashChromeWeb,
    Expo,
    Fake,
}

enum class SmsProvider
{
    Twilio,
    Vonage,
    Plivo,
    Telnyx,
    Bird,
    Telesign,
    Sinch,
    Fake,
}

enum class CodeProvider
{
    AwsLambda,
    AzureFunctions,
    GoogleCloudFunctions,
    Pipedream,
    Zapier,
    CloudflareWorkers,
    Vercel,
    Netlify,
    SupabaseEdge,
    Modal,
    Fake,
    Composio,
}

enum class LlmProvider
{
    OpenAI,
    Anthropic,
    Ollama,
    Groq,
    Google,
    Mistral,
    OpenRouter,
    Grok,
    NorbixHosted,
}

open class LlmModelOptionRequest
{
    open var id:String? = null
    open var displayName:String? = null
}

interface ILlmApiKeyRequest
{
    var apiKey:String?
}

enum class McpProvider
{
    Docker,
    Obsidian,
    GoogleCalendar,
    Stripe,
    GitHub,
    MongoDb,
    Playwright,
    BraveSearch,
}

enum class McpTransport
{
    Sse,
    HttpStream,
    Stdio,
}

enum class NotificationMedium
{
    Email,
    Sms,
    Push,
}

@DataContract
open class TemplateDto : IHasViewId, IHasDatabaseId
{
    @DataMember
    override var id:String? = null

    @DataMember
    override var viewId:String? = null

    @DataMember
    open var templateName:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var communicationChannel:CommunicationChannel? = null

    @DataMember
    open var medium:NotificationMedium? = null

    @DataMember
    open var isActive:Boolean? = null

    @DataMember
    open var tags:ArrayList<String>? = null

    @DataMember
    open var env:String? = null
}

interface IHasViewId
{
    var viewId:String?
}

interface IHasDatabaseId
{
    var id:String?
}

interface IBindableContract
{
}

interface IHasRazorTemplateCode
{
}

enum class SystemEmailTemplateTheme
{
    Text,
    Branded,
    Creative,
    Modern,
    Midnight,
}

open class EmailCampaignDeliverySettingsDto
{
    @DataMember
    open var recipientsSourceType:EmailCampaignRecipientsSourceTypes? = null

    @DataMember
    open var mappedTokens:ArrayList<TokenMappingDto>? = null

    @DataMember
    open var campaignTime:Long? = null

    @DataMember
    open var respectTimeZoneSettings:RespectTimeZoneSettings? = null
}

enum class TriggerActionType
{
    Code,
    Push,
    Sms,
    Email,
    WebhookCall,
    SseCall,
    Marketplace,
    Workflow,
}

@DataContract
open class PushCampaignDeliverySettingsDto
{
    @DataMember
    open var recipientsSourceType:PushCampaignRecipientsSourceTypes? = null

    @DataMember
    open var mappedTokens:ArrayList<TokenMappingDto>? = null

    @DataMember
    open var campaignTime:Long? = null

    @DataMember
    open var respectTimeZoneSettings:RespectTimeZoneSettings? = null
}

@DataContract
open class CodeDeliverySettingsDto
{
    @DataMember
    open var mappedTokens:ArrayList<TokenMappingDto>? = null
}

@DataContract
open class WebhookDeliverySettingsDto
{
    @DataMember
    open var destinationIds:ArrayList<String>? = null

    @DataMember
    open var eventName:String? = null

    @DataMember
    open var contentType:String? = null

    @DataMember
    open var includeRawPayload:Boolean? = null

    @DataMember
    open var mappedTokens:ArrayList<TokenMappingDto>? = null
}

@DataContract
open class SmsCampaignDeliverySettingsDto
{
    @DataMember
    open var recipientsSourceType:SmsCampaignRecipientsSourceTypes? = null

    @DataMember
    open var mappedTokens:ArrayList<TokenMappingDto>? = null

    @DataMember
    open var campaignTime:Long? = null

    @DataMember
    open var respectTimeZoneSettings:RespectTimeZoneSettings? = null
}

@Flags()
enum class RespectTimeZoneSettings(val value:Int)
{
    @SerializedName("1") RespectToLastLoginZone(1),
    @SerializedName("2") RespectToRegistrationZone(2),
    @SerializedName("4") RespectToRegistrationProjectZone(4),
}

enum class PushDeviceDeliveryFamily
{
    Ios,
    Android,
    Chrome,
    Safari,
    Expo,
}

enum class PushCampaignRecipientsSourceTypes
{
    AllUsers,
    SpecifiedUsers,
    Collection,
    Devices,
    AccountUsers,
    TriggerSubject,
}

@DataContract
open class PushDeviceDeliveryTokenDto
{
    @DataMember
    open var pushDeviceToken:String? = null

    @DataMember
    open var deliveryFamily:PushDeviceDeliveryFamily? = null
}

open class LlmModelOptionDto
{
    open var id:String? = null
    open var displayName:String? = null
    open var inputCreditRate:BigDecimal? = null
    open var outputCreditRate:BigDecimal? = null
}

open class McpMetadata
{
    open var name:String? = null
    open var category:String? = null
    open var description:String? = null
    open var icon:String? = null
}

enum class McpAuth
{
    OAuth2,
    ApiKey,
    None,
}

@DataContract
open class PaymentOrderDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var buyerUserId:String? = null

    @DataMember
    open var merchantReference:String? = null

    @DataMember
    open var currency:String? = null

    @DataMember
    open var priceVersion:String? = null

    @DataMember
    open var lines:ArrayList<PaymentOrderLineDto> = ArrayList<PaymentOrderLineDto>()

    @DataMember
    open var totalMinor:Long? = null

    @DataMember
    open var metadata:HashMap<String,String> = HashMap<String,String>()

    @DataMember
    open var status:String? = null

    @DataMember
    open var createdOnUtc:Date? = null

    @DataMember
    open var updatedOnUtc:Date? = null

    @DataMember
    open var checkouts:ArrayList<PaymentOrderCheckoutDto> = ArrayList<PaymentOrderCheckoutDto>()

    @DataMember
    open var settledMinor:Long? = null

    @DataMember
    open var refundedMinor:Long? = null

    @DataMember
    open var paidOnUtc:Date? = null

    @DataMember
    open var providerPaymentId:String? = null

    @DataMember
    open var mismatches:ArrayList<String> = ArrayList<String>()
}

open class PaymentEventDto
{
    open var integrationId:String? = null
    open var provider:String? = null
    open var providerEventId:String? = null
    open var orderId:String? = null
    open var buyerUserId:String? = null
    open var eventName:String? = null
    open var status:String? = null
    open var amountMinor:Long? = null
    open var currency:String? = null
    open var externalIds:HashMap<String,String>? = null
    open var occurredOn:Date? = null
    open var receivedOn:Date? = null
}

enum class IntegrationStatus
{
    Unknown,
    Pending,
    Provisioning,
    Active,
    Failed,
    Deprovisioning,
}

open class AwsSesEmailIntegrationDto : EmailIntegrationDto()
{
    open var region:String? = null
    open var identityArn:String? = null
    open var configurationSetName:String? = null
    open var deliveryEventsEnabled:Boolean? = null
    open var snsTopicArn:String? = null
    open var deliveryEventsQueueUrl:String? = null
}

open class IntegrationDto : IHasViewId
{
    override var viewId:String? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
    open var env:String? = null
    open var lastIntegrationTestAtUtc:Date? = null
    open var lastIntegrationTestSucceeded:Boolean? = null
    open var lastIntegrationTestErrors:IReadOnlyList<String>? = null
    open var lastIntegrationTestSteps:ArrayList<IntegrationTestResultItemDto>? = null
    open var humanDeliveryConfirmedAtUtc:Date? = null
    open var requiresHumanDeliveryConfirmation:Boolean? = null
}

@DataContract
open class ExecutionIdentitySummaryDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var isDefault:Boolean? = null

    @DataMember
    open var status:String? = null
}

@DataContract
open class MarketplaceListingSourceRefDto
{
    @DataMember
    open var toolkit:String? = null

    @DataMember
    open var version:String? = null

    @DataMember
    open var toolsCount:Int? = null
}

enum class MarketplaceAvailability
{
    Development,
    Staging,
    Production,
}

@DataContract
open class MarketplaceWorkflowTemplateDto
{
    @DataMember
    open var definitionJson:String? = null

    @DataMember
    open var references:IReadOnlyList<MarketplaceWorkflowReferenceDto>? = null
}

@DataContract
open class MarketplaceFieldDefinitionDto
{
    @DataMember
    open var key:String? = null

    @DataMember
    open var label:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var documentationUrl:String? = null

    @DataMember
    @SerializedName("type") open var Type:MarketplaceFieldType? = null

    @DataMember
    open var isRequired:Boolean? = null

    @DataMember
    open var defaultValue:String? = null

    @DataMember
    open var placeholder:String? = null

    @DataMember
    open var validationPattern:String? = null

    @DataMember
    open var allowedValues:IReadOnlyList<String>? = null
}

@DataContract
open class MarketplaceInstallFormDto
{
    @DataMember
    open var dataSchema:String? = null

    @DataMember
    open var uiSchema:String? = null

    @DataMember
    open var secretKeys:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class MarketplaceValidationStepDto
{
    @DataMember
    open var key:String? = null

    @DataMember
    open var label:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var requiredForFunctions:Boolean? = null

    @DataMember
    open var probe:MarketplaceHttpRequestSpecDto? = null

    @DataMember
    open var authKinds:ArrayList<String>? = null
}

enum class MarketplaceFormKind
{
    Generic,
    DatabaseQuery,
    DatabaseWrite,
    Message,
    Prompt,
    Web,
    MembershipUser,
    Document,
}

@DataContract
open class MarketplaceHttpRequestSpecDto
{
    @DataMember
    open var method:String? = null

    @DataMember
    open var pathTemplate:String? = null

    @DataMember
    open var parameters:IReadOnlyList<MarketplaceParameterSpecDto>? = null

    @DataMember
    open var contentType:String? = null
}

open class AiChatEntryAttachmentWireDto
{
    open var id:String? = null
    open var name:String? = null
}

open class AiChatEntryWireDto
{
    open var kind:String? = null
    open var id:String? = null
    open var seq:Long? = null
    open var atUtc:Date? = null
    open var refEntryId:String? = null
    open var workItemId:String? = null
    open var feedback:String? = null
    open var feedbackAtUtc:Date? = null
    open var feedbackByUserAuthId:String? = null
}

open class AiChatEntrySourceWireDto
{
    open var kind:String? = null
    open var requirementId:String? = null
    open var sessionId:String? = null
    open var entryId:String? = null
    open var entrySeq:Long? = null
    open var artifactId:String? = null
    open var label:String? = null
    open var step:Int? = null
    open var number:Int? = null
    open var sourceKind:String? = null
    open var sourceId:String? = null
    open var score:Double? = null
    open var cited:Boolean? = null
}

open class AiChatQuestionWireDto
{
    open var id:String? = null
    open var text:String? = null
    open var options:ArrayList<AiChatQuestionOptionWireDto> = ArrayList<AiChatQuestionOptionWireDto>()
    @SerializedName("default") open var Default:String? = null
    open var allowFreeText:Boolean? = null
}

open class AiChatGateResultWireDto
{
    @SerializedName("class") open var Class:String? = null
    open var reason:String? = null
    open var affectedRequirementIds:ArrayList<String> = ArrayList<String>()
}

open class AiChatPlanStepWireDto
{
    open var n:Int? = null
    open var tool:String? = null
    open var title:String? = null
    open var goal:String? = null
    open var inputs:AiChatPlanStepInputsWireDto? = null
    open var dependsOn:ArrayList<Int> = ArrayList<Int>()
    open var replaces:Int? = null
    open var done:ArrayList<AiChatPlanStepDoneCheckWireDto> = ArrayList<AiChatPlanStepDoneCheckWireDto>()
    open var loop:AiChatPlanStepLoopWireDto? = null
    open var difficulty:Int? = null
}

open class AiChatStepLogLineWireDto
{
    open var seq:Int? = null
    open var tool:String? = null
    open var agent:String? = null
    open var status:String? = null
    open var detail:String? = null
}

enum class CodeFunctionCallerKind
{
    User,
    ApiKey,
    System,
}

@DataContract
open class MarketplaceFunctionCallDto
{
    @DataMember
    open var functionId:String? = null

    @DataMember
    open var functionKey:String? = null

    @DataMember
    open var integrationId:String? = null

    @DataMember
    open var payload:HashMap<String,Object> = HashMap<String,Object>()
}

@DataContract
open class WorkflowStepInfoDto
{
    @DataMember
    open var workflowId:String? = null

    @DataMember
    open var runId:String? = null

    @DataMember
    open var stepId:String? = null

    @DataMember
    open var version:Int? = null

    @DataMember
    open var request:HashMap<String,Object>? = null
}

open class DocumentRefDto : ResourceRefDto()
{
    override var kind:ResourceKindDto? = null
    open var databaseIntegrationId:String? = null
    open var schemaId:String? = null
    open var externalId:String? = null
}

@DataContract
open class DatabaseRecordsBatchDto
{
    @DataMember
    open var ids:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var count:Long? = null

    @DataMember
    open var truncated:Boolean? = null

    @DataMember
    open var documents:ArrayList<HashMap<String,Object>>? = null
}

open class JsonSchemaFieldDto
{
    @DataMember
    open var fieldName:String? = null
}

open class CurrencyDefaultDto
{
    @DataMember
    open var value:BigDecimal? = null

    @DataMember
    open var currency:String? = null
}

@DataContract
open class TagTranslationDto
{
    @DataMember
    open var language:String? = null

    @DataMember
    open var content:TagDescriptionDto? = null
}

@DataContract
open class TagDefinitionBaseDto
{
    @DataMember
    open var tag:String? = null

    @DataMember
    open var translations:ArrayList<TagTranslationDto> = ArrayList<TagTranslationDto>()
}

enum class DeliveryChannel
{
    Email,
    Push,
    Sms,
    WebPush,
    InApp,
    ChatBot,
    ChatPlatform,
}

@DataContract
open class AiPlanModelDto
{
    @DataMember
    open var llmIntegrationId:String? = null

    @DataMember
    open var model:String? = null
}

enum class AiPlanQuotaUnit
{
    None,
    Credits,
    Tokens,
}

@DataContract
open class AiPlanFeaturesDto
{
    @DataMember
    open var attachments:Boolean? = null

    @DataMember
    open var memory:Boolean? = null
}

@DataContract
open class FileResourceDto
{
    @DataMember(Order=1)
    open var id:String? = null

    @DataMember(Order=2)
    open var originalFileName:String? = null

    @DataMember(Order=3)
    open var extension:String? = null

    @DataMember(Order=4)
    open var storedFileName:String? = null

    @DataMember(Order=5)
    open var sizeBytes:Long? = null

    @DataMember(Order=6)
    open var checksum:FileChecksumDto? = null
}

open class UserGeneralInfoDto
{
    open var phone:String? = null
    open var primaryEmail:String? = null
    open var displayName:String? = null
    open var firstName:String? = null
    open var lastName:String? = null
    open var fullName:String? = null
    open var addressLine1:String? = null
    open var addressLine2:String? = null
    open var country:String? = null
    open var city:String? = null
    open var state:String? = null
    open var postalCode:String? = null
    open var company:String? = null
    open var gender:Gender? = null
    open var birthDate:Long? = null
    open var timeZone:String? = null
    open var language:String? = null
    open var blockAllMarketingMessages:Boolean? = null
    open var blockedTags:HashMap<String,HashSet<String>>? = null
    open var blockReasons:ArrayList<MarketingBlockReason>? = null
    open var extraMetadata:String? = null
    open var notes:String? = null
}

@DataContract
open class MembershipTokenTranslationDto
{
    @DataMember
    open var language:String? = null

    @DataMember
    open var value:String? = null
}

open class CursorArgs : ICursorArgs
{
    override var field:String? = null
    override var order:Int? = null
}

open class SchemaUniqueIndexDto
{
    @DataMember
    open var fields:ArrayList<String> = ArrayList<String>()
}

open class SchemaListColumnDto
{
    @DataMember
    open var field:String? = null

    @DataMember
    open var primary:Boolean? = null

    @DataMember
    open var linkReference:Boolean? = null
}

open class SchemaListSortDto
{
    @DataMember
    open var field:String? = null

    @DataMember
    open var order:Int? = null
}

@DataContract
enum class EmailValidationProvider(val value:Int)
{
    ZeroBounce(1),
    NeverBounce(2),
    Bouncer(3),
    MailgunValidate(4),
}

@DataContract
open class EmailMessageContentDto : IHasRazorTemplateCode
{
    @DataMember
    open var subject:String? = null

    @DataMember
    open var body:EmailBodyDto? = null

    @DataMember
    open var staticAttachments:ArrayList<FileResourceRefDto>? = null
}

enum class TokenMappingResolverType
{
    NotSet,
    Custom,
    Project,
    ProjectSocials,
    Initiator,
    Recipient,
    SchemaRecord,
    TargetUser,
    TagDefinitions,
    EmailSignatures,
    Campaign,
    Template,
    EmailFooters,
    Old,
    New,
    RequestInput,
    IntegrationConfig,
    IntegrationSecret,
    StepOutput,
}

enum class SecretValueFormat
{
    Raw,
    Bearer,
    Basic,
    Prefixed,
}

@DataContract
open class SmsMessageContentDto : IHasRazorTemplateCode
{
    @DataMember
    open var body:String? = null
}

@DataContract
open class WorkflowStepDto
{
    /**
    * ^[A-Za-z_][A-Za-z0-9_]{0,63}$, unique in the definition.
    */
    @DataMember
    @ApiMember(Description="^[A-Za-z_][A-Za-z0-9_]{0,63}$, unique in the definition.", IsRequired=true)
    open var id:String? = null

    /**
    * email.send | sms.send | push.send | code.invoke | webhook.call | sse.publish | marketplace.invoke | condition | transform | log | delay | wait | parallel | join | workflow.start | database.find | database.insert | database.update | database.replace | database.delete | ai.invoke | foreach | files.delete
    */
    @DataMember
    @ApiMember(Description="email.send | sms.send | push.send | code.invoke | webhook.call | sse.publish | marketplace.invoke | condition | transform | log | delay | wait | parallel | join | workflow.start | database.find | database.insert | database.update | database.replace | database.delete | ai.invoke | foreach | files.delete", IsRequired=true)
    open var kind:String? = null

    @DataMember
    open var name:String? = null

    /**
    * The step after this one; absent = the branch ends.
    */
    @DataMember
    @ApiMember(Description="The step after this one; absent = the branch ends.")
    open var next:String? = null

    /**
    * condition: the step when the expression is true.
    */
    @DataMember
    @ApiMember(Description="condition: the step when the expression is true.")
    open var then:String? = null

    /**
    * condition: the step when the expression is false.
    */
    @DataMember
    @ApiMember(Description="condition: the step when the expression is false.")
    @SerializedName("else") open var Else:String? = null

    /**
    * wait (approval): the step when rejected; absent = the branch ends.
    */
    @DataMember
    @ApiMember(Description="wait (approval): the step when rejected; absent = the branch ends.")
    open var rejected:String? = null

    /**
    * wait: the step when the wait times out; absent = the run fails (-022).
    */
    @DataMember
    @ApiMember(Description="wait: the step when the wait times out; absent = the run fails (-022).")
    open var onTimeout:String? = null

    /**
    * The earlier steps whose output this step also uses, beside its input (the output of the step it was reached from, @Model.Input): step ids. The step reads each as @Model.Steps.<id>.Output; the run keeps every step's output, so nothing has to be carried along.
    */
    @DataMember
    @ApiMember(Description="The earlier steps whose output this step also uses, beside its input (the output of the step it was reached from, @Model.Input): step ids. The step reads each as @Model.Steps.<id>.Output; the run keeps every step's output, so nothing has to be carried along.")
    open var uses:ArrayList<String>? = null

    @DataMember
    open var retry:WorkflowStepRetryDto? = null

    /**
    * A step still running after it is failed with reason=timeout (default 300, cap 3600).
    */
    @DataMember
    @ApiMember(Description="A step still running after it is failed with reason=timeout (default 300, cap 3600).")
    open var timeoutSeconds:Int? = null

    @DataMember
    open var onError:WorkflowOnErrorDto? = null

    /**
    * Action kinds: the trigger action body (type may be left out — the kind implies it).
    */
    @DataMember
    @ApiMember(Description="Action kinds: the trigger action body (type may be left out — the kind implies it).")
    open var action:HashMap<String,Object>? = null

    /**
    * Flow kinds: expression | level, message, meta | seconds, until | mode, key, inputs, assignees, timeoutSeconds, notify | branches, join | mode | workflowRef, payload, wait, timeoutSeconds | items, body, concurrency. One assignees entry is a usr_ id, a @Model.* binding, or a rule: role:<name or id>, tag:<name>, the two joined with '+', or teamrole:<name>.
    */
    @DataMember
    @ApiMember(Description="Flow kinds: expression | level, message, meta | seconds, until | mode, key, inputs, assignees, timeoutSeconds, notify | branches, join | mode | workflowRef, payload, wait, timeoutSeconds | items, body, concurrency. One assignees entry is a usr_ id, a @Model.* binding, or a rule: role:<name or id>, tag:<name>, the two joined with '+', or teamrole:<name>.")
    open var config:HashMap<String,Object>? = null
}

@DataContract
open class WorkflowOnErrorDto
{
    /**
    * fail | continue | goto
    */
    @DataMember
    @ApiMember(Description="fail | continue | goto", IsRequired=true)
    open var action:String? = null

    /**
    * goto: the step to jump to.
    */
    @DataMember
    @ApiMember(Description="goto: the step to jump to.")
    open var goto:String? = null
}

@DataContract
open class WorkflowLimitsDto
{
    /**
    * Step executions per run; default 200, cap 5000.
    */
    @DataMember
    @ApiMember(Description="Step executions per run; default 200, cap 5000.")
    open var maxStepRuns:Int? = null

    /**
    * Wall-clock from start, including parked time; default 604800 (7 days), cap 31536000 (one year).
    */
    @DataMember
    @ApiMember(Description="Wall-clock from start, including parked time; default 604800 (7 days), cap 31536000 (one year).")
    open var maxDurationSeconds:Int? = null

    /**
    * The longest one delay / wait may park; default 604800 (7 days), cap 31536000 (one year). A signed resume link still lives at most 7 days, so a longer wait is answered in the dashboard, the CLI or an SDK.
    */
    @DataMember
    @ApiMember(Description="The longest one delay / wait may park; default 604800 (7 days), cap 31536000 (one year). A signed resume link still lives at most 7 days, so a longer wait is answered in the dashboard, the CLI or an SDK.")
    open var maxWaitSeconds:Int? = null

    /**
    * Branch heads per parallel; default 10, cap 20.
    */
    @DataMember
    @ApiMember(Description="Branch heads per parallel; default 10, cap 20.")
    open var maxParallelBranches:Int? = null

    /**
    * Nesting of workflow.start and trigger-started descendants; default 3, cap 5.
    */
    @DataMember
    @ApiMember(Description="Nesting of workflow.start and trigger-started descendants; default 3, cap 5.")
    open var maxDepth:Int? = null

    /**
    * Elements one foreach accepts; a longer list fails the step. Default 100, cap 1000.
    */
    @DataMember
    @ApiMember(Description="Elements one foreach accepts; a longer list fails the step. Default 100, cap 1000.")
    open var maxForeachItems:Int? = null

    /**
    * Elements of one foreach queued or running at once; default 5, cap 20.
    */
    @DataMember
    @ApiMember(Description="Elements of one foreach queued or running at once; default 5, cap 20.")
    open var maxForeachConcurrency:Int? = null
}

@DataContract
open class PushMessageContentDto : IHasRazorTemplateCode
{
    @DataMember
    open var title:String? = null

    @DataMember
    open var body:String? = null
}

enum class DeviceType
{
    Unknown,
    Phone,
    Tablet,
    Desktop,
    Tv,
}

enum class EmbeddingProvider
{
    Voyage,
    OpenAI,
}

enum class ResourceKindDto
{
    Contact,
    Document,
    File,
    PaymentCustomer,
    Order,
    Payment,
    Product,
    Integration,
}

enum class CaseResolutionFixKind
{
    CodeFix,
    ConfigChange,
    CustomerInstruction,
    KnownLimitation,
    Duplicate,
}

open class EchoAgentSnippetDto
{
    open var client:String? = null
    open var kind:String? = null
    open var recommended:Boolean? = null
    open var auth:String? = null
    open var config:String? = null
}

open class PublicSocialSignInDto
{
    open var provider:String? = null
    open var displayName:String? = null
    open var startPath:String? = null
    open var startUrl:String? = null
    open var callbackUrl:String? = null
}

open class PublicPasswordPolicyDto
{
    open var minLength:Int? = null
    open var maxLength:Int? = null
    open var minNumbers:Int? = null
    open var minUpper:Int? = null
    open var minLower:Int? = null
    open var minSpecial:Int? = null
    open var allowedSpecial:String? = null
}

open class PublicAiAssistantDto
{
    open var id:String? = null
    open var name:String? = null
    open var welcome:String? = null
}

open class ErrorDto
{
    open var message:String? = null
    open var errorCode:String? = null
    open var context:HashMap<String,String>? = null
    open var stackTrace:ArrayList<ErrorDto>? = null
}

@DataContract
open class WorkflowRunActorDto
{
    @DataMember
    open var userId:String? = null

    @DataMember
    open var kind:String? = null
}

@DataContract
open class TriggerRunProducedDto
{
    @DataMember
    open var kind:String? = null

    @DataMember
    open var id:String? = null
}

@DataContract
open class FlexClusterDatabaseDto
{
    @DataMember
    open var projectId:String? = null

    @DataMember
    open var projectName:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var integrationId:String? = null

    @DataMember
    open var integrationName:String? = null

    @DataMember
    open var databaseName:String? = null
}

@DataContract
open class FlexClusterUsageDto
{
    @DataMember
    open var databaseCount:Int? = null

    @DataMember
    open var storageBytes:Long? = null

    @DataMember
    open var connections:Int? = null

    @DataMember
    open var operationsPerSecond:Double? = null
}

@Flags()
enum class AccountStatus(val value:Int)
{
    @SerializedName("1") Registered(1),
    @SerializedName("2") PendingValidation(2),
    @SerializedName("8") Active(8),
    @SerializedName("16") InActive(16),
    @SerializedName("32") Blocked(32),
    @SerializedName("64") Unregistered(64),
}

@DataContract
open class BundlePriceDto
{
    @DataMember
    open var amount:Long? = null

    @DataMember
    open var currency:String? = null
}

@DataContract
open class ExtraRegionPriceDto
{
    @DataMember
    open var monthly:BundlePriceDto? = null

    @DataMember
    open var annual:BundlePriceDto? = null
}

@DataContract
open class UsageBillingPeriodDto
{
    @DataMember
    open var period:String? = null

    @DataMember
    open var totalCents:Long? = null

    @DataMember
    open var perCluster:ArrayList<UsageBillingClusterChargeDto> = ArrayList<UsageBillingClusterChargeDto>()

    @DataMember
    open var recordedAtUtc:Date? = null

    @DataMember
    open var waived:String? = null
}

@DataContract
open class UsageBillingIngestionFailureDto
{
    @DataMember
    open var reason:String? = null

    @DataMember
    open var period:String? = null

    @DataMember
    open var stripeEventId:String? = null

    @DataMember
    open var message:String? = null

    @DataMember
    open var reportedAtUtc:Date? = null
}

@DataContract
open class UsageWorkflowPeriodDto
{
    @DataMember
    open var period:String? = null

    @DataMember
    open var runs:Long? = null

    @DataMember
    open var stepRuns:Long? = null

    @DataMember
    open var perProject:ArrayList<UsageWorkflowProjectDto> = ArrayList<UsageWorkflowProjectDto>()
}

@DataContract
open class CostsPlanDto
{
    @DataMember
    open var bundle:ManagedServiceBundle? = null

    @DataMember
    open var billingPeriod:SubscriptionBillingPeriod? = null

    @DataMember
    open var isTrial:Boolean? = null

    @DataMember
    open var renewsOn:Date? = null

    @DataMember
    open var enabledProjects:Int? = null

    @DataMember
    open var projectCap:Int? = null

    @DataMember
    open var includedRegions:Int? = null

    @DataMember
    open var regions:ArrayList<CostsRegionRefDto> = ArrayList<CostsRegionRefDto>()
}

@DataContract
open class CostsExtraUsageDto
{
    @DataMember
    open var totalCents:Long? = null

    @DataMember
    open var waived:String? = null

    @DataMember
    open var lines:ArrayList<CostsChargeDto> = ArrayList<CostsChargeDto>()
}

@DataContract
open class CostsClusterDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var displayName:String? = null

    @DataMember
    open var region:CostsRegionRefDto? = null

    @DataMember
    open var tierCode:String? = null

    @DataMember
    open var databaseCount:Int? = null

    @DataMember
    open var thisMonthCents:Long? = null

    @DataMember
    open var databases:ArrayList<CostsDatabaseDto> = ArrayList<CostsDatabaseDto>()
}

@DataContract
open class CostsAddOnDto
{
    @DataMember
    open var code:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var quantity:Int? = null
}

@DataContract
open class CostsRegionDto
{
    @DataMember
    open var region:CostsRegionRefDto? = null

    @DataMember
    open var projectCount:Int? = null

    @DataMember
    open var clusters:ArrayList<CostsClusterDto> = ArrayList<CostsClusterDto>()
}

@DataContract
open class PromotionSummaryDto
{
    @DataMember
    open var added:Int? = null

    @DataMember
    open var changed:Int? = null

    @DataMember
    open var unchanged:Int? = null

    @DataMember
    open var deleted:Int? = null

    @DataMember
    open var kept:Int? = null

    @DataMember
    open var skipped:Int? = null

    @DataMember
    open var recordsAtRisk:Long? = null

    @DataMember
    open var integrationsSeeded:Int? = null

    @DataMember
    open var integrationsSkipped:Int? = null

    @DataMember
    open var integrationsMapped:Int? = null

    @DataMember
    open var integrationsRemoved:Int? = null

    @DataMember
    open var isNoOp:Boolean? = null
}

@DataContract
open class PromotionItemChangeDto
{
    @DataMember
    @SerializedName("type") open var Type:String? = null

    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var matchedBy:String? = null

    @DataMember
    open var previousTargetId:String? = null

    @DataMember
    open var builtIn:Boolean? = null

    @DataMember
    open var recordCount:Long? = null

    @DataMember
    open var note:String? = null
}

@DataContract
open class PromotionIntegrationChangeDto
{
    @DataMember
    open var module:String? = null

    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var provider:String? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var defaultAction:String? = null

    @DataMember
    open var action:String? = null

    @DataMember
    open var targetId:String? = null

    @DataMember
    open var mapToId:String? = null

    @DataMember
    open var holdsSecret:Boolean? = null

    @DataMember
    open var isFake:Boolean? = null

    @DataMember
    open var realSender:Boolean? = null

    @DataMember
    open var targets:ArrayList<PromotionIntegrationTargetDto> = ArrayList<PromotionIntegrationTargetDto>()

    @DataMember
    open var warning:String? = null

    @DataMember
    open var note:String? = null
}

@DataContract
open class PromotionNotPromotedDto
{
    @DataMember
    open var area:String? = null

    @DataMember
    open var scope:String? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var count:Int? = null
}

@DataContract
open class PromotionItemDto
{
    @DataMember
    @SerializedName("type") open var Type:String? = null

    @DataMember
    open var id:String? = null
}

@DataContract
open class PromotionBlockerDto
{
    @DataMember
    open var contentType:String? = null

    @DataMember
    open var contentId:String? = null

    @DataMember
    open var refKind:String? = null

    @DataMember
    open var unresolvedRef:String? = null
}

@DataContract
open class PromotionTermChangeDto
{
    @DataMember
    open var taxonomyId:String? = null

    @DataMember
    open var termId:String? = null

    @DataMember
    open var slug:String? = null

    @DataMember
    open var change:String? = null
}

enum class ProjectStatus
{
    Active,
    Provisioning,
    ProvisioningFailed,
    NoDatabase,
    Disabled,
    Suspended,
    Removed,
}

@DataContract
open class ProjectBrandDto
{
    @DataMember
    open var mainColor:String? = null

    @DataMember
    open var accentColor:String? = null

    @DataMember
    open var logo:FileResourceRefDto? = null

    @DataMember
    open var icon:FileResourceRefDto? = null

    @DataMember
    open var logoEnv:String? = null

    @DataMember
    open var iconEnv:String? = null
}

open class NotificationSettingsDto
{
    open var channels:ArrayList<NotificationSettingsChannelDto> = ArrayList<NotificationSettingsChannelDto>()
    open var allGroups:ArrayList<GroupDefinitionDto> = ArrayList<GroupDefinitionDto>()
    open var allTags:ArrayList<TagDefinitionDto> = ArrayList<TagDefinitionDto>()
}

@DataContract
open class ProjectEnvironmentAdminUrlDto
{
    @DataMember
    open var env:String? = null

    @DataMember
    open var url:String? = null
}

@DataContract
open class ProjectEnvironmentExecutionIdentityDto
{
    @DataMember
    open var env:String? = null

    @DataMember
    open var userId:String? = null
}

@DataContract
open class AuthenticationFlowSummaryDto
{
    @DataMember
    @SerializedName("type") open var Type:String? = null

    @DataMember
    open var provider:String? = null

    @DataMember
    open var passwordComplexity:AuthenticationFlowPasswordPolicyDto? = null

    @DataMember
    open var requireEmailVerification:Boolean? = null

    @DataMember
    open var requireSignInEmailCode:Boolean? = null
}

@DataContract
open class DatabaseDto
{
    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var triggers:ArrayList<SchemaTriggerDto>? = null

    @DataMember
    open var defaultIntegrationViewIds:HashMap<String,String> = HashMap<String,String>()
}

@DataContract
open class EmailDto
{
    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var defaultIntegrationViewIds:HashMap<String,String> = HashMap<String,String>()
}

@DataContract
open class AiDto
{
    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var defaultIntegrationViewIds:HashMap<String,String> = HashMap<String,String>()

    @DataMember
    open var defaultIntegrationViewId:String? = null
}

@DataContract
open class MembershipDto
{
    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var triggers:ArrayList<MembershipTriggerDto>? = null

    @DataMember
    open var customRoles:ArrayList<RoleItemDto>? = null

    @DataMember
    open var customPolicies:ArrayList<PolicyItemDto>? = null

    @DataMember
    open var systemRoleAttachments:ArrayList<RoleItemDto>? = null

    @DataMember
    open var systemRoleAttachmentsRevisions:HashMap<String,Long>? = null

    @DataMember
    open var authorization:AuthorizationDto? = null

    @DataMember
    open var requireEmailValidation:Boolean? = null
}

@DataContract
open class LoggingDto
{
    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var isEstablished:Boolean? = null

    @DataMember
    open var settings:LogSettingsDto? = null
}

@DataContract
open class ServerEventsDto
{
    @DataMember
    open var isEnabled:Boolean? = null
}

@DataContract
open class PushDto
{
    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var defaultIntegrationViewIds:HashMap<String,String> = HashMap<String,String>()

    @DataMember
    open var marketingTags:ArrayList<TagDefinitionDto>? = null

    @DataMember
    open var transactionalTags:ArrayList<TagDefinitionDto>? = null
}

@DataContract
open class SchedulerDto
{
    @DataMember
    open var isEnabled:Boolean? = null
}

@DataContract
open class CodeDto
{
    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var workflowsEnabled:Boolean? = null
}

@DataContract
open class FilesDto
{
    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var triggers:ArrayList<FilesTriggerDto>? = null

    @DataMember
    open var defaultIntegrationViewIds:HashMap<String,String> = HashMap<String,String>()
}

@DataContract
open class PaymentsDto
{
    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var triggers:ArrayList<PaymentTriggerDto>? = null
}

@DataContract
open class SmsDto
{
    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var defaultIntegrationViewIds:HashMap<String,String> = HashMap<String,String>()
}

enum class Continent
{
    Africa,
    Antarctica,
    Asia,
    Europe,
    NorthAmerica,
    Oceania,
    SouthAmerica,
}

@DataContract
open class ProjectHealthWarningDto
{
    @DataMember
    open var code:String? = null

    @DataMember
    open var severity:ProjectHealthSeverity? = null

    @DataMember
    open var module:ApplicationModule? = null

    @DataMember
    open var title:String? = null

    @DataMember
    open var detail:String? = null

    @DataMember
    open var fixPath:String? = null

    @DataMember
    open var itemId:String? = null
}

@DataContract
open class ProjectHealthStatsDto
{
    @DataMember
    open var usersTotal:Long? = null

    @DataMember
    open var periodDays:Int? = null

    @DataMember
    open var usersNew30d:Long? = null

    @DataMember
    open var usersNewPrev30d:Long? = null

    @DataMember
    open var emailsSent30d:Long? = null

    @DataMember
    open var emailsSentPrev30d:Long? = null

    @DataMember
    open var emailsFailed30d:Long? = null

    @DataMember
    open var emailsFailedPrev30d:Long? = null

    @DataMember
    open var apiCallsThisMonth:Long? = null

    @DataMember
    open var apiCallsPrevMonth:Long? = null
}

@DataContract
open class ProjectHealthSkippedCheckDto
{
    @DataMember
    open var check:String? = null

    @DataMember
    open var reason:String? = null
}

@DataContract
open class AiAssistantDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var welcomeMessage:String? = null

    @DataMember
    open var systemPrompt:String? = null

    @DataMember
    open var toolsets:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var llmIntegrationId:String? = null

    @DataMember
    open var model:String? = null

    @DataMember
    open var memoryEnabled:Boolean? = null

    @DataMember
    open var ragSourceIds:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var weakMatchThreshold:Double? = null

    @DataMember
    open var planId:String? = null

    @DataMember
    open var isDefault:Boolean? = null
}

@DataContract
open class AiUsageGroupDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var llmInputTokens:Long? = null

    @DataMember
    open var llmOutputTokens:Long? = null

    @DataMember
    open var embeddingTokens:Long? = null

    @DataMember
    open var rerankCalls:Long? = null

    @DataMember
    open var totalTokens:Long? = null

    @DataMember
    open var chargeableTokens:Long? = null

    @DataMember
    open var chargeableRerankCalls:Long? = null

    @DataMember
    open var credits:Long? = null
}

@DataContract
open class ProjectAiWalletDto
{
    @DataMember
    open var period:String? = null

    @DataMember
    open var includedCredits:Long? = null

    @DataMember
    open var purchasedCredits:Long? = null

    @DataMember
    open var consumedCredits:Long? = null

    @DataMember
    open var remainingCredits:Long? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var lines:ArrayList<AiWalletLineDto> = ArrayList<AiWalletLineDto>()
}

enum class LanguageGapKind
{
    Template,
    Footer,
    Signature,
}

enum class AuthType
{
    Service,
    Email,
    UserName,
    Phone,
    Guest,
    Social,
}

open class RegistrationDto
{
    open var registrationInformation:AccessInformationDto? = null
}

open class LoginDto
{
    open var needChangePasswordOnNextLogin:Boolean? = null
    open var lastAccessInformation:AccessInformationDto? = null
}

enum class AuthStatus(val value:Int)
{
    Registered(0),
    PendingValidation(2),
    Invited(4),
    Active(8),
    Unregistered(16),
    Suspended(32),
    InActive(64),
    Blocked(128),
}

@DataContract
open class TeamMemberRoleDto
{
    @DataMember
    open var roleId:String? = null

    @DataMember
    open var environments:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var projects:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class TeamMemberPushDeviceDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var deviceOs:String? = null

    @DataMember
    open var deviceName:String? = null

    @DataMember
    open var brand:String? = null

    @DataMember
    open var modelName:String? = null

    @DataMember
    open var osName:String? = null

    @DataMember
    open var osVersion:String? = null

    @DataMember
    open var appVersion:String? = null

    @DataMember
    open var updatedAtUtc:Date? = null
}

open class PermissionDto
{
    open var sid:String? = null
    open var effect:PermissionEffect? = null
    open var actions:ArrayList<String> = ArrayList<String>()
    open var resources:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class AiServiceUserKeyDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var hint:String? = null

    @DataMember
    open var issuedAt:Date? = null
}

@DataContract
open class ImportUserOutcomeDto
{
    @DataMember(Name="row")
    @SerializedName("row")
    open var row:Int? = null

    @DataMember(Name="login")
    @SerializedName("login")
    open var login:String? = null

    @DataMember(Name="outcome")
    @SerializedName("outcome")
    open var outcome:String? = null

    @DataMember(Name="userId")
    @SerializedName("userId")
    open var userId:String? = null

    @DataMember(Name="errors")
    @SerializedName("errors")
    open var errors:ArrayList<ImportUserErrorDto> = ArrayList<ImportUserErrorDto>()
}

@DataContract
open class TriggerDto : IHasViewId, IQueuedTrigger
{
    @DataMember
    @SerializedName("type") open var Type:TriggerType? = null

    @DataMember
    override var viewId:String? = null

    @DataMember
    override var name:String? = null

    @DataMember
    open var thenAction:TriggerActionDto? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var activationCode:String? = null

    @DataMember
    open var savedByAuthId:String? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var executionIdentity:ExecutionIdentitySummaryDto? = null

    @DataMember
    open var managedByWorkflowId:String? = null
}

interface IQueuedTrigger
{
    var viewId:String?
    var name:String?
}

@DataContract
open class TriggerProjectionList : IHasViewId, IQueuedTrigger
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    override var name:String? = null

    @DataMember
    open var actionType:TriggerActionType? = null

    @DataMember
    open var hasPreExecuteCode:Boolean? = null

    @DataMember
    open var isEnabled:Boolean? = null

    @DataMember
    open var executionIdentityId:String? = null

    @DataMember
    open var managedByWorkflowId:String? = null
}

@DataContract
open class MembershipTriggerEventValuesDto
{
    @DataMember
    @SerializedName("when") open var When:String? = null

    @DataMember
    open var subject:String? = null

    @DataMember
    open var subjectBefore:String? = null

    @DataMember
    open var values:ArrayList<MembershipTriggerEventValueDto> = ArrayList<MembershipTriggerEventValueDto>()

    @DataMember
    open var initiatorNote:String? = null
}

open class IntegrationListProjection : IHasViewId
{
    override var viewId:String? = null
    open var integrationName:String? = null
    open var isEnabled:Boolean? = null
    open var lastIntegrationTestAtUtc:Date? = null
    open var lastIntegrationTestSucceeded:Boolean? = null
    open var lastIntegrationTestErrors:IReadOnlyList<String>? = null
    open var humanDeliveryConfirmedAtUtc:Date? = null
    open var requiresHumanDeliveryConfirmation:Boolean? = null
}

@DataContract
open class ExecutionIdentityUsageDto
{
    @DataMember
    open var triggers:Int? = null

    @DataMember
    open var tasks:Int? = null

    @DataMember
    open var workflows:Int? = null
}

@DataContract
open class MembershipEmailPreferencesDto
{
    @DataMember
    open var registrationViaEmail:MembershipEmailActionSettingsDto? = null

    @DataMember
    open var verificationViaEmail:MembershipEmailActionSettingsDto? = null

    @DataMember
    open var passwordResetViaEmail:MembershipEmailActionSettingsDto? = null

    @DataMember
    open var invitationViaEmail:MembershipEmailActionSettingsDto? = null

    @DataMember
    open var deactivationViaEmail:MembershipEmailActionSettingsDto? = null

    @DataMember
    open var passwordChangedViaEmail:MembershipEmailActionSettingsDto? = null
}

@DataContract
open class PasswordComplexityDto
{
    @DataMember
    open var minLength:Int? = null

    @DataMember
    open var maxLength:Int? = null

    @DataMember
    open var minNumbers:Int? = null

    @DataMember
    open var maxNumbers:Int? = null

    @DataMember
    open var minUpper:Int? = null

    @DataMember
    open var maxUpper:Int? = null

    @DataMember
    open var minLower:Int? = null

    @DataMember
    open var maxLower:Int? = null

    @DataMember
    open var minSpecial:Int? = null

    @DataMember
    open var maxSpecial:Int? = null

    @DataMember
    open var allowedSpecial:String? = null
}

@DataContract
open class MembershipEmailTokenDto
{
    @DataMember
    open var token:String? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var source:String? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var isHelper:Boolean? = null

    @DataMember
    open var resolver:MembershipTokenBindingDto? = null

    @DataMember
    open var hasValue:Boolean? = null
}

@DataContract
open class MembershipEventFieldDto
{
    @DataMember
    open var key:String? = null

    @DataMember
    open var label:String? = null
}

@DataContract
open class MembershipCredentialsSettingsDto
{
    @DataMember
    open var allowUsernames:Boolean? = null
}

open class DataSchemaDto
{
    @DataMember
    open var json:String? = null

    @DataMember
    open var fields:ArrayList<JsonSchemaFieldDto> = ArrayList<JsonSchemaFieldDto>()
}

open class VisualSchemaDto
{
    @DataMember
    open var json:String? = null
}

open class TaxonomyRef
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null
}

open class TermMultiParentDto
{
    @DataMember
    open var taxonomyId:String? = null

    @DataMember
    open var parentId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var names:HashMap<String,String>? = null
}

@DataContract
open class EndUserOwnRecordsRowDto
{
    @DataMember(Name="schemaId")
    @SerializedName("schemaId")
    open var schemaId:String? = null

    @DataMember(Name="schemaName")
    @SerializedName("schemaName")
    open var schemaName:String? = null

    @DataMember(Name="hasRecordOwner")
    @SerializedName("hasRecordOwner")
    open var hasRecordOwner:Boolean? = null

    @DataMember(Name="endUserOwnRecords")
    @SerializedName("endUserOwnRecords")
    open var endUserOwnRecords:Boolean? = null

    @DataMember(Name="action")
    @SerializedName("action")
    open var action:String? = null
}

open class SchemaIndexIntegrationStatusDto
{
    @DataMember
    open var integrationId:String? = null

    @DataMember
    open var state:String? = null

    @DataMember
    open var wanted:ArrayList<SchemaIndexDto> = ArrayList<SchemaIndexDto>()

    @DataMember
    open var created:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var dropped:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var overCap:ArrayList<SchemaIndexDto> = ArrayList<SchemaIndexDto>()

    @DataMember
    open var refusedReason:String? = null

    @DataMember
    open var lastRunUtc:Date? = null
}

open class CollectionIndexKeyDto
{
    @DataMember
    open var field:String? = null

    @DataMember
    open var order:Int? = null
}

@DataContract
open class SeedCollectionReportItemDto
{
    @DataMember
    open var collectionName:String? = null

    @DataMember
    open var requested:Int? = null

    @DataMember
    open var inserted:Int? = null

    @DataMember
    open var ids:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var errors:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class NotificationModuleDependencyItemDto
{
    @DataMember
    open var name:String? = null

    @DataMember
    open var viewId:String? = null

    @DataMember
    open var category:String? = null
}

@DataContract
open class TemplateListProjection : IHasViewId, IHasDatabaseId
{
    @DataMember
    override var id:String? = null

    @DataMember
    override var viewId:String? = null

    @DataMember
    open var templateName:String? = null

    @DataMember
    open var isActive:Boolean? = null

    @DataMember
    @SerializedName("type") open var Type:CommunicationChannel? = null

    @DataMember
    open var tags:ArrayList<String>? = null

    @DataMember
    open var env:String? = null
}

@DataContract
open class MjmlParseError
{
    @DataMember(Name="line")
    @SerializedName("line")
    open var line:Int? = null

    @DataMember(Name="message")
    @SerializedName("message")
    open var message:String? = null

    @DataMember(Name="tagName")
    @SerializedName("tagName")
    open var tagName:String? = null

    @DataMember(Name="formattedMessage")
    @SerializedName("formattedMessage")
    open var formattedMessage:String? = null
}

@DataContract
open class ListItemProjection : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var displayName:String? = null
}

@DataContract
open class WorkflowStepDiffDto
{
    @DataMember
    open var stepId:String? = null

    @DataMember
    open var paths:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class WorkflowPortOutputDto
{
    @DataMember
    open var format:String? = null

    @DataMember
    open var collection:String? = null

    @DataMember
    open var choices:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var description:String? = null

    @DataMember
    open var value:String? = null
}

@DataContract
open class WorkflowStepPortsDto
{
    @DataMember
    open var stepId:String? = null

    @DataMember
    open var inputs:ArrayList<WorkflowPortInputDto> = ArrayList<WorkflowPortInputDto>()

    @DataMember
    open var output:WorkflowPortOutputDto? = null

    @DataMember
    open var uses:ArrayList<WorkflowPortUsedDto> = ArrayList<WorkflowPortUsedDto>()

    @DataMember
    open var takes:ArrayList<WorkflowPortTakeDto> = ArrayList<WorkflowPortTakeDto>()
}

@DataContract
open class WorkflowLastRunDto
{
    @DataMember
    open var runId:String? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var finishedAt:Date? = null
}

@DataContract
open class WorkflowStepKindSchemaDto
{
    @DataMember
    open var kind:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var configSchema:HashMap<String,Object>? = null

    @DataMember
    open var outputSchema:HashMap<String,Object>? = null

    @DataMember
    open var outputFormats:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var outputDescription:String? = null

    @DataMember
    open var requires:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class WorkflowBindingFamilyDto
{
    @DataMember
    open var family:String? = null

    @DataMember
    open var description:String? = null
}

@DataContract
open class WorkflowFormatDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var label:String? = null

    @DataMember
    open var description:String? = null
}

@DataContract
open class WorkflowStartOutputDto
{
    @DataMember
    open var source:String? = null

    @DataMember
    open var event:String? = null

    @DataMember
    open var format:String? = null

    @DataMember
    open var reads:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var description:String? = null
}

@DataContract
open class MarketplaceAccessCustomPolicyDto
{
    @DataMember
    open var policyId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var usedByRoles:Int? = null
}

enum class MarketplaceDiscoveryState
{
    Ready,
    OnConnection,
    NotConnected,
}

enum class MarketplaceDiscoveryNextStep
{
    Invoke,
    AddFunction,
    Enable,
}

enum class MarketplaceDiscoveryMissing
{
    ComposioKey,
    SignIn,
    Validation,
}

enum class CodeFunctionQualifierKindDto
{
    Alias,
    Version,
}

@DataContract
open class WorkflowWaitingOnDto
{
    @DataMember
    open var stepId:String? = null

    @DataMember
    open var kind:String? = null

    @DataMember
    open var until:Date? = null

    @DataMember
    open var key:String? = null

    /**
    * The people told when the wait parked. An approval addressed to a role tells everybody who held that role then, so this list can be longer or shorter than `slots` — count `slots`, never this.
    */
    @DataMember
    @ApiMember(Description="The people told when the wait parked. An approval addressed to a role tells everybody who held that role then, so this list can be longer or shorter than `slots` — count `slots`, never this.")
    open var assignees:ArrayList<String>? = null

    /**
    * A group approval: how many of `slots` must approve. Absent = the first answer decides.
    */
    @DataMember
    @ApiMember(Description="A group approval: how many of `slots` must approve. Absent = the first answer decides.")
    open var require:Int? = null

    /**
    * One entry per thing the approval asks for: a person or a rule, and whether it is filled. The unit `require`, `approvals` and `rejections` count.
    */
    @DataMember
    @ApiMember(Description="One entry per thing the approval asks for: a person or a rule, and whether it is filled. The unit `require`, `approvals` and `rejections` count.")
    open var slots:ArrayList<WorkflowWaitSlotDto>? = null

    @DataMember
    open var answers:ArrayList<WorkflowWaitAnswerDto>? = null

    /**
    * Inbox rows only: true = this approval is yours; false = none of it is yours, so answering it is an override, if you hold the right. Absent = nobody is asked for a slot here, or it was not worked out.
    */
    @DataMember
    @ApiMember(Description="Inbox rows only: true = this approval is yours; false = none of it is yours, so answering it is an override, if you hold the right. Absent = nobody is asked for a slot here, or it was not worked out.")
    open var mine:Boolean? = null

    @DataMember
    open var childRunId:String? = null
}

@DataContract
open class WorkflowRunStepDto
{
    @DataMember
    open var stepId:String? = null

    @DataMember
    open var kind:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var foreachStepId:String? = null

    @DataMember
    open var itemIndex:Int? = null

    @DataMember
    open var status:String? = null

    @DataMember
    open var attempt:Int? = null

    @DataMember
    open var pass:Int? = null

    @DataMember
    open var startedAt:Date? = null

    @DataMember
    open var finishedAt:Date? = null

    @DataMember
    open var durationMs:Long? = null

    @DataMember
    open var input:Object? = null

    @DataMember
    open var inputTruncated:Boolean? = null

    @DataMember
    open var output:Object? = null

    @DataMember
    open var outputTruncated:Boolean? = null

    @DataMember
    open var error:WorkflowRunErrorDto? = null

    @DataMember
    open var resumedBy:WorkflowRunActorDto? = null

    @DataMember
    open var decision:String? = null
}

open class PaymentsWebhookRunOrderDto
{
    open var orderId:String? = null
    open var kind:String? = null
    open var from:String? = null
    open var to:String? = null
    open var reason:String? = null
}

open class PaymentsWebhookRunActionDto
{
    open var triggerId:String? = null
    open var triggerName:String? = null
    open var action:String? = null
    open var status:String? = null
    open var reason:String? = null
    open var queue:String? = null
    open var messageId:String? = null
    open var deliveries:Int? = null
    open var norbixEvent:String? = null
    open var at:Date? = null
    open var triggerRunId:String? = null
}

open class PaymentsWebhookRawCallDto
{
    open var callId:String? = null
    open var receivedOn:Date? = null
    open var contentType:String? = null
    open var body:String? = null
    open var truncated:Boolean? = null
    open var maskedFields:Int? = null
    open var headers:HashMap<String,String> = HashMap<String,String>()
    open var answerStatus:Int? = null
    open var answerBody:String? = null
    open var parts:Int? = null
}

open class AiProjectContextCallerWireDto
{
    open var kind:String? = null
    open var name:String? = null
    open var accountId:String? = null
}

open class AiProjectContextProjectWireDto
{
    open var id:String? = null
    open var name:String? = null
    open var uniqueName:String? = null
    open var access:String? = null
    open var description:String? = null
    open var defaultLanguage:String? = null
    open var languages:ArrayList<String> = ArrayList<String>()
    open var environments:ArrayList<String>? = null
    open var primaryRegion:String? = null
    open var additionalRegions:ArrayList<String>? = null
    open var corsOrigins:ArrayList<String>? = null
    open var apiHost:String? = null
    open var adminUrl:String? = null
    open var marketingUrl:String? = null
    open var modules:ArrayList<AiProjectContextModuleWireDto>? = null
}

open class AiToolManifestParameter
{
    open var name:String? = null
    @SerializedName("type") open var Type:String? = null
    open var required:Boolean? = null
    open var description:String? = null
}

open class ScaffoldStepReportWithLink
{
    open var order:Int? = null
    open var title:String? = null
    open var tool:String? = null
    open var status:String? = null
    open var id:String? = null
    open var dashboardUrl:String? = null
    open var note:String? = null
    open var errors:IReadOnlyList<String>? = null
}

open class TemplatePreviewPartResult
{
    open var name:String? = null
    open var rendered:String? = null
    open var errors:IReadOnlyList<String>? = null
}

open class ProjectBriefRequirementWireDto
{
    open var id:String? = null
    open var text:String? = null
    open var status:String? = null
    open var confidence:Double? = null
    open var isAssumption:Boolean? = null
    open var sources:ArrayList<ProjectBriefSourceWireDto> = ArrayList<ProjectBriefSourceWireDto>()
    open var satisfiedBy:ArrayList<ProjectBriefSatisfiedByWireDto> = ArrayList<ProjectBriefSatisfiedByWireDto>()
    open var sinceEventId:String? = null
}

open class ProjectBriefDecisionWireDto
{
    open var eventId:String? = null
    open var text:String? = null
    open var confidence:Double? = null
    open var atUtc:Date? = null
    open var sources:ArrayList<ProjectBriefSourceWireDto> = ArrayList<ProjectBriefSourceWireDto>()
}

open class ProjectBriefAssumptionWireDto
{
    open var requirementId:String? = null
    open var eventId:String? = null
    open var text:String? = null
    open var confidence:Double? = null
    open var atUtc:Date? = null
}

open class ProjectBriefSourceWireDto
{
    open var kind:String? = null
    open var sessionId:String? = null
    open var entryId:String? = null
    open var entrySeq:Long? = null
    open var eventId:String? = null
    open var userAuthId:String? = null
    open var atUtc:Date? = null
    open var surface:String? = null
    open var quote:String? = null
    open var workItemId:String? = null
}

open class ProjectBriefSatisfiedByWireDto
{
    open var artifactId:String? = null
    open var tool:String? = null
    open var orphaned:Boolean? = null
}

open class AiSkillFileDto
{
    open var path:String? = null
    open var uri:String? = null
    open var digest:String? = null
    open var size:Int? = null
    open var mimeType:String? = null
    open var text:String? = null
}

open class AppTemplateCollectionDto
{
    open var entity:String? = null
    open var tier:String? = null
}

enum class AiTriggerType
{
    OnCreditsWarning,
    OnCreditsExhausted,
    OnQuotaWarning,
    OnQuotaExhausted,
}

interface IVirtualDirectory
{
}

interface IVirtualPathProvider
{
    var rootDirectory:IVirtualDirectory?
    var virtualPathSeparator:String?
    var realPathSeparator:String?
}

interface IResponse
{
    var originalResponse:Object?
    var request:IRequest?
    var statusCode:Int?
    var statusDescription:String?
    var contentType:String?
    var outputStream:InputStream?
    var dto:Object?
    var useBufferedStream:Boolean?
    var isClosed:Boolean?
    var keepAlive:Boolean?
    var hasStarted:Boolean?
    var items:HashMap<String,Object>?
}

@Flags()
enum class RequestAttributes(val value:Int)
{
    @SerializedName("0") None(0),
    @SerializedName("1") Localhost(1),
    @SerializedName("2") LocalSubnet(2),
    @SerializedName("4") External(4),
    @SerializedName("8") Secure(8),
    @SerializedName("16") InSecure(16),
    @SerializedName("24") AnySecurityMode(24),
    @SerializedName("32") HttpHead(32),
    @SerializedName("64") HttpGet(64),
    @SerializedName("128") HttpPost(128),
    @SerializedName("256") HttpPut(256),
    @SerializedName("512") HttpDelete(512),
    @SerializedName("1024") HttpPatch(1024),
    @SerializedName("2048") HttpOptions(2048),
    @SerializedName("4096") HttpOther(4096),
    @SerializedName("8160") AnyHttpMethod(8160),
    @SerializedName("8192") OneWay(8192),
    @SerializedName("16384") Reply(16384),
    @SerializedName("24576") AnyCallStyle(24576),
    @SerializedName("32768") Soap11(32768),
    @SerializedName("65536") Soap12(65536),
    @SerializedName("131072") Xml(131072),
    @SerializedName("262144") Json(262144),
    @SerializedName("524288") Jsv(524288),
    @SerializedName("1048576") ProtoBuf(1048576),
    @SerializedName("2097152") Csv(2097152),
    @SerializedName("4194304") Html(4194304),
    @SerializedName("8388608") Jsonl(8388608),
    @SerializedName("16777216") MsgPack(16777216),
    @SerializedName("33554432") FormatOther(33554432),
    @SerializedName("67076096") AnyFormat(67076096),
    @SerializedName("67108864") Http(67108864),
    @SerializedName("134217728") MessageQueue(134217728),
    @SerializedName("268435456") Tcp(268435456),
    @SerializedName("536870912") Grpc(536870912),
    @SerializedName("1073741824") EndpointOther(1073741824),
    @SerializedName("2080374784") AnyEndpoint(2080374784),
    @SerializedName("-2147483648") InProcess(-2147483648),
    @SerializedName("-2147483645") InternalNetworkAccess(-2147483645),
    @SerializedName("-2147483641") AnyNetworkAccessType(-2147483641),
    @SerializedName("-1") Any(-1),
}

interface IRequestPreferences
{
    var acceptsBrotli:Boolean?
    var acceptsDeflate:Boolean?
    var acceptsGzip:Boolean?
}

interface IHttpFile
{
    var name:String?
    var fileName:String?
    var contentLength:Long?
    var contentType:String?
    var inputStream:InputStream?
}

enum class SchedulerTaskRunOutcome(val value:Int)
{
    Fired(1),
    Failed(2),
    Skipped(3),
}

@DataContract
open class SchedulerTaskRunAnswerDto
{
    @DataMember
    open var destinationId:String? = null

    @DataMember
    open var statusCode:Int? = null

    @DataMember
    open var body:String? = null

    @DataMember
    open var detail:String? = null

    @DataMember
    @SerializedName("try") open var Try:Int? = null

    @DataMember
    open var delivered:Boolean? = null

    @DataMember
    @SerializedName("final") open var Final:Boolean? = null

    @DataMember
    open var nextTryAtUnix:Long? = null

    @DataMember
    open var durationMs:Long? = null

    @DataMember
    open var atUtc:Date? = null

    @DataMember
    open var atUnix:Long? = null
}

enum class ResolvedRefStatus
{
    Ok,
    NotFound,
    Unauthorized,
    SourceError,
    Erased,
}

@DataContract
open class ChannelSubscriptionStateDto
{
    @DataMember
    open var unsubscribed:Boolean? = null

    @DataMember
    open var blockedTags:HashMap<String,ArrayList<String>> = HashMap<String,ArrayList<String>>()

    @DataMember
    open var bounceState:String? = null

    @DataMember
    open var lastBounceAt:Date? = null

    @DataMember
    open var spamComplaint:Boolean? = null
}

@DataContract
open class SchemaRefDto
{
    @DataMember(Order=1)
    open var schemaId:String? = null

    @DataMember(Order=2)
    open var schemaName:String? = null

    @DataMember(Order=3)
    open var databaseIntegrationId:String? = null
}

open class ImportFileColumnDto
{
    @DataMember
    open var index:Int? = null

    @DataMember
    open var header:String? = null

    @DataMember
    open var samples:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var detectedType:String? = null
}

open class CampaignStatusChangeEntryDto
{
    open var time:Date? = null
    open var status:CampaignStatus? = null
    open var errors:ArrayList<ErrorDto>? = null
}

@DataContract
open class CampaignOutcomeDto
{
    @DataMember
    open var sent:Int? = null

    @DataMember
    open var failed:Int? = null

    @DataMember
    open var blocked:Int? = null

    @DataMember
    open var cancelled:Int? = null

    @DataMember
    open var removedRecipients:Int? = null

    @DataMember
    open var blockedReason:String? = null
}

@DataContract
open class CampaignDto : IHasResponsibleUserId, IHasDatabaseId
{
    @DataMember
    open var viewId:String? = null

    @DataMember
    open var createdOn:Date? = null

    @DataMember
    open var language:String? = null

    @DataMember
    open var forceCampaignLanguage:Boolean? = null

    @DataMember
    open var campaignProcessingIntegrationId:String? = null

    @DataMember
    open var statusHistory:ArrayList<CampaignStatusChangeEntryDto> = ArrayList<CampaignStatusChangeEntryDto>()

    @DataMember
    open var status:CampaignStatusChangeEntryDto? = null

    @DataMember
    open var tokenMappingValues:ArrayList<TokenMappingDto>? = null

    @DataMember
    open var notes:String? = null

    @DataMember
    open var createdById:String? = null

    @DataMember
    open var timeZoneId:String? = null

    @DataMember
    override var userId:String? = null

    @DataMember
    open var triggerId:String? = null

    @DataMember
    open var triggerType:TriggerType? = null

    @DataMember
    open var outcome:CampaignOutcomeDto? = null

    @DataMember
    override var id:String? = null
}

interface IHasResponsibleUserId
{
    var userId:String?
}

enum class CampaignStatus
{
    Pending,
    Registered,
    Scheduled,
    Started,
    Stopped,
    Processing,
    Completed,
    Failed,
}

@DataContract
open class EmailRecipientsDto
{
    @DataMember
    open var to:ArrayList<EmailRecipientDto>? = null

    @DataMember
    open var cc:ArrayList<EmailRecipientDto>? = null

    @DataMember
    open var bcc:ArrayList<EmailRecipientDto>? = null

    @DataMember
    open var startingAfter:String? = null

    @DataMember
    open var hasMore:Boolean? = null
}

@DataContract
open class CampaignBatchDto : IHasDatabaseId
{
    @DataMember
    open var campaignId:String? = null

    @DataMember
    open var batchId:String? = null

    @DataMember
    open var startAfter:String? = null

    @DataMember
    open var statusHistory:ArrayList<BatchStatusChangeEntryDto> = ArrayList<BatchStatusChangeEntryDto>()

    @DataMember
    override var id:String? = null
}

@DataContract
open class RemovedRecipientDto
{
    @DataMember
    open var address:String? = null

    @DataMember
    open var field:EmailRecipientField? = null

    @DataMember
    open var reason:RecipientRemovalReason? = null

    @DataMember
    open var tag:String? = null
}

@DataContract
open class SentAttachmentDto
{
    @DataMember
    open var fileName:String? = null

    @DataMember
    open var sizeBytes:Long? = null

    @DataMember
    open var contentType:String? = null
}

open class NotificationStatusChangeEntryDto
{
    open var time:Date? = null
    open var status:CampaignNotificationStatus? = null
    open var sourceId:String? = null
    open var errors:ArrayList<ErrorDto>? = null
    open var tags:ArrayList<String>? = null
    open var flag:String? = null
    open var flagReason:String? = null
}

enum class NotificationDeliveryState
{
    Pending,
    Sending,
    Retrying,
    Accepted,
    Failed,
    Blocked,
    Cancelled,
}

@DataContract
open class NotificationAttemptDto
{
    @DataMember
    open var attemptId:String? = null

    @DataMember
    open var number:Int? = null

    @DataMember
    open var startedAt:Date? = null

    @DataMember
    open var finishedAt:Date? = null

    @DataMember
    open var outcome:NotificationAttemptOutcome? = null

    @DataMember
    open var category:SendErrorCategory? = null

    @DataMember
    open var statusCode:Int? = null

    @DataMember
    open var errorCode:String? = null

    @DataMember
    open var message:String? = null

    @DataMember
    open var providerRef:String? = null

    @DataMember
    open var retryAfterSeconds:Int? = null

    @DataMember
    open var exhausted:Boolean? = null

    @DataMember
    open var nextRetryAt:Date? = null

    @DataMember
    open var correlationId:String? = null

    @DataMember
    open var trigger:NotificationAttemptTrigger? = null

    @DataMember
    open var retryRequestId:String? = null
}

@DataContract
open class NotificationDeliveryEventDto
{
    @DataMember
    open var eventId:String? = null

    @DataMember
    open var outcome:DeliveryEventOutcome? = null

    @DataMember
    open var at:Date? = null

    @DataMember
    open var provider:String? = null

    @DataMember
    open var providerRef:String? = null

    @DataMember
    open var reason:String? = null
}

enum class DeliveryEventOutcome
{
    Delivered,
    Bounced,
    Complained,
    Rejected,
    Deferred,
}

@DataContract
open class CampaignBatchNotificationDto : IHasDatabaseId
{
    @DataMember
    open var campaignId:String? = null

    @DataMember
    open var batchId:String? = null

    @DataMember
    open var notificationId:String? = null

    @DataMember
    open var refNotificationId:String? = null

    @DataMember
    open var body:String? = null

    @DataMember
    open var model:HashMap<String,String>? = null

    @DataMember
    open var statusHistory:ArrayList<NotificationStatusChangeEntryDto> = ArrayList<NotificationStatusChangeEntryDto>()

    @DataMember
    open var state:NotificationDeliveryState? = null

    @DataMember
    open var stateChangedAt:Date? = null

    @DataMember
    open var attempts:ArrayList<NotificationAttemptDto>? = null

    @DataMember
    open var deliveryEvents:ArrayList<NotificationDeliveryEventDto>? = null

    @DataMember
    open var deliveryOutcome:DeliveryEventOutcome? = null

    @DataMember
    open var deliveryOutcomeRank:Int? = null

    @DataMember
    override var id:String? = null
}

enum class CampaignBatchStatus
{
    Registered,
    Processing,
    Completed,
    Failed,
}

@DataContract
open class SmsRecipientsDto
{
    @DataMember
    open var to:ArrayList<SmsRecipientDto>? = null

    @DataMember
    open var startingAfter:String? = null

    @DataMember
    open var hasMore:Boolean? = null
}

@DataContract
open class PushRecipientsDto
{
    @DataMember
    open var to:ArrayList<PushRecipientDto>? = null

    @DataMember
    open var startingAfter:String? = null

    @DataMember
    open var hasMore:Boolean? = null
}

@DataContract
open class NotificationReadMarkDto
{
    @DataMember
    open var userId:String? = null

    @DataMember
    open var readAtUtc:Date? = null
}

open class ConsentPurposeDto
{
    open var key:String? = null
    open var name:String? = null
    open var channel:String? = null
    open var mappedTags:ArrayList<String> = ArrayList<String>()
    open var regulatoryBasis:ArrayList<String> = ArrayList<String>()
    open var description:String? = null
    open var isDeprecated:Boolean? = null
}

open class RetentionWindowDto
{
    open var dataKind:String? = null
    open var days:Int? = null
    open var action:String? = null
}

@DataContract
open class SupportCaseDto : IHasViewId
{
    @DataMember
    override var viewId:String? = null

    @DataMember
    open var accountId:String? = null

    @DataMember
    open var projectId:String? = null

    @DataMember
    open var reporterId:String? = null

    @DataMember
    open var kind:SupportCaseKind? = null

    @DataMember
    open var severity:SupportCaseSeverity? = null

    @DataMember
    open var status:SupportCaseStatus? = null

    @DataMember
    open var customerStatus:SupportCustomerStatus? = null

    @DataMember
    open var subject:String? = null

    @DataMember
    open var affectedModule:String? = null

    @DataMember
    open var deploymentMode:DeploymentMode? = null

    @DataMember
    open var gatewayVersion:String? = null

    @DataMember
    open var region:String? = null

    @DataMember
    open var planTier:String? = null

    @DataMember
    open var openedOn:Long? = null

    @DataMember
    open var firstResponseOn:Long? = null

    @DataMember
    open var resolvedOn:Long? = null

    @DataMember
    open var closedOn:Long? = null

    @DataMember
    open var resolution:String? = null

    @DataMember
    open var assigneeId:String? = null

    @DataMember
    open var assigneeName:String? = null

    @DataMember
    open var source:SupportCaseSource? = null

    @DataMember
    open var automatic:Boolean? = null

    @DataMember
    open var reportedBy:String? = null

    @DataMember
    open var messageCount:Int? = null

    @DataMember
    open var countedMessageIds:ArrayList<String>? = null

    @DataMember
    open var lastMessageOn:Long? = null

    @DataMember
    open var lastMessageAuthorKind:SupportMessageAuthorKind? = null

    @DataMember
    open var attachmentCount:Int? = null

    @DataMember
    open var attachmentIds:ArrayList<String>? = null

    @DataMember
    open var removedAttachmentIds:ArrayList<String>? = null
}

@DataContract
open class SupportCaseMessageDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var caseId:String? = null

    @DataMember
    open var authorKind:SupportMessageAuthorKind? = null

    @DataMember
    open var authorId:String? = null

    @DataMember
    open var authorDisplayName:String? = null

    @DataMember
    open var body:String? = null

    @DataMember
    open var sentOn:Long? = null

    @DataMember
    open var evidence:HashMap<String,String>? = null
}

enum class SupportCaseKind
{
    Question,
    Bug,
    Incident,
    Billing,
    Security,
    FeatureRequest,
}

enum class SupportCaseSeverity(val value:Int)
{
    S1(1),
    S2(2),
    S3(3),
    S4(4),
}

enum class SupportCaseStatus
{
    Open,
    Triaged,
    InProgress,
    WaitingOnCustomer,
    Resolved,
    Closed,
}

enum class SupportCustomerStatus
{
    Pending,
    Open,
    Solved,
    Closed,
}

enum class SupportMessageAuthorKind
{
    Customer,
    Staff,
    Ai,
    System,
}

enum class SupportCaseSource
{
    Cloud,
    Api,
    Cli,
    Sdk,
    Mcp,
}

@DataContract
open class DiagnosticPackStepDescriptorDto
{
    @DataMember
    open var stepId:String? = null

    @DataMember
    open var kind:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var parameters:HashMap<String,String> = HashMap<String,String>()
}

@DataContract
open class DiagnosticPackStepResultDto
{
    @DataMember
    open var stepId:String? = null

    @DataMember
    open var kind:String? = null

    @DataMember
    open var isSuccess:Boolean? = null

    @DataMember
    open var result:Object? = null

    @DataMember
    open var errorMessage:String? = null
}

@DataContract
open class DiagnosticEchoRegionDto
{
}

@DataContract
open class DiagnosticEventItemDto
{
    @DataMember
    open var position:Long? = null

    @DataMember
    open var eventType:String? = null

    @DataMember
    open var payload:HashMap<String,String>? = null
}

@DataContract
open class DiagnosticRedisListItemDto
{
    @DataMember
    open var viewId:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var status:String? = null
}

@DataContract
open class PaymentOrderLineDto
{
    @DataMember
    open var sku:String? = null

    @DataMember
    open var title:String? = null

    @DataMember
    open var quantity:Int? = null

    @DataMember
    open var unitAmountMinor:Long? = null

    @DataMember
    open var amountMinor:Long? = null
}

@DataContract
open class PaymentOrderCheckoutDto
{
    @DataMember
    open var attempt:Int? = null

    @DataMember
    open var integrationId:String? = null

    @DataMember
    open var provider:String? = null

    @DataMember
    open var providerOrderId:String? = null

    @DataMember
    open var providerReference:String? = null

    @DataMember
    open var paymentUrl:String? = null

    @DataMember
    open var method:String? = null

    @DataMember
    open var startedOnUtc:Date? = null

    @DataMember
    open var expiresAtUtc:Date? = null
}

@DataContract
open class MarketplaceWorkflowReferenceDto
{
    @DataMember
    open var key:String? = null

    @DataMember
    open var kind:String? = null

    @DataMember
    open var label:String? = null

    @DataMember
    open var description:String? = null
}

enum class MarketplaceFieldType
{
    String,
    Number,
    Boolean,
    Url,
    Email,
    Json,
    MultilineText,
}

@DataContract
open class MarketplaceParameterSpecDto
{
    @DataMember
    open var name:String? = null

    @DataMember
    open var location:MarketplaceParameterLocation? = null

    @DataMember
    open var argument:String? = null

    @DataMember
    open var bodyPath:String? = null

    @DataMember
    open var valueTemplate:String? = null

    @DataMember
    open var label:String? = null

    @DataMember
    open var description:String? = null

    @DataMember
    open var documentationUrl:String? = null

    @DataMember
    @SerializedName("type") open var Type:String? = null

    @DataMember
    open var isRequired:Boolean? = null
}

open class AiChatQuestionOptionWireDto
{
    open var value:String? = null
    open var label:String? = null
}

open class AiChatPlanStepInputsWireDto
{
    open var artifacts:ArrayList<String> = ArrayList<String>()
    open var requirements:ArrayList<String> = ArrayList<String>()
}

open class AiChatPlanStepDoneCheckWireDto
{
    open var check:String? = null
    open var argsJson:String? = null
}

open class AiChatPlanStepLoopWireDto
{
    open var maxIterations:Int? = null
    open var maxToolCalls:Int? = null
}

@DataContract
open class TagDescriptionDto
{
    @DataMember
    open var title:String? = null

    @DataMember
    open var description:String? = null
}

@DataContract
open class FileChecksumDto
{
    @DataMember(Order=1)
    open var algorithm:String? = null

    @DataMember(Order=2)
    open var hash:String? = null
}

enum class Gender
{
    Male,
    Female,
    Other,
}

enum class MarketingBlockReason
{
    Unspecified,
    Unsubscribed,
    Complaint,
    HardBounce,
    InvalidEmail,
    AdminBlock,
}

interface ICursorArgs
{
    var field:String?
    var order:Int?
}

@DataContract
open class EmailBodyDto : IHasRazorTemplateCode
{
    @DataMember
    open var structure:String? = null

    @DataMember
    open var code:String? = null

    @DataMember
    open var templateEngine:EmailTemplateEngine? = null
}

@DataContract
open class WorkflowStepRetryDto
{
    /**
    * 0–10 automatic retries.
    */
    @DataMember
    @ApiMember(Description="0–10 automatic retries.")
    open var count:Int? = null

    /**
    * 1–3600 seconds before the first retry, doubled per attempt.
    */
    @DataMember
    @ApiMember(Description="1–3600 seconds before the first retry, doubled per attempt.")
    open var backoffSeconds:Int? = null
}

@DataContract
open class UsageBillingClusterChargeDto
{
    @DataMember
    open var atlasProjectId:String? = null

    @DataMember
    open var atlasClusterName:String? = null

    @DataMember
    open var cents:Long? = null
}

@DataContract
open class UsageWorkflowProjectDto
{
    @DataMember
    open var projectId:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var runs:Long? = null

    @DataMember
    open var stepRuns:Long? = null
}

@DataContract
open class CostsRegionRefDto
{
    @DataMember
    open var code:String? = null

    @DataMember
    open var name:String? = null
}

@DataContract
open class CostsChargeDto
{
    @DataMember
    open var name:String? = null

    @DataMember
    open var clusterId:String? = null

    @DataMember
    open var cents:Long? = null
}

@DataContract
open class CostsDatabaseDto
{
    @DataMember
    open var projectId:String? = null

    @DataMember
    open var projectName:String? = null

    @DataMember
    open var env:String? = null

    @DataMember
    open var integrationName:String? = null
}

@DataContract
open class PromotionIntegrationTargetDto
{
    @DataMember
    open var id:String? = null

    @DataMember
    open var name:String? = null

    @DataMember
    open var provider:String? = null

    @DataMember
    open var isDefault:Boolean? = null
}

open class NotificationSettingsChannelDto
{
    open var channel:CommunicationChannel? = null
    open var groups:ArrayList<NotificationsSettingsGroupDto> = ArrayList<NotificationsSettingsGroupDto>()
}

@DataContract
open class AuthenticationFlowPasswordPolicyDto
{
    @DataMember
    open var minLength:Int? = null

    @DataMember
    open var maxLength:Int? = null

    @DataMember
    open var minNumbers:Int? = null

    @DataMember
    open var minUpper:Int? = null

    @DataMember
    open var minLower:Int? = null

    @DataMember
    open var minSpecial:Int? = null

    @DataMember
    open var allowedSpecial:String? = null
}

@DataContract
open class AuthorizationDto
{
    @DataMember
    open var userRegistersAsRole:String? = null

    @DataMember
    open var allowedRegisterRoles:ArrayList<String>? = null

    @DataMember
    open var allowedProviderRegisterRoles:ArrayList<String>? = null
}

@DataContract
open class LogSettingsDto
{
    @DataMember
    open var skipCloudDashboardLogs:Boolean? = null

    @DataMember
    open var skipHttpBodyMeta:Boolean? = null

    @DataMember
    open var aiChatLoggingEnabled:Boolean? = null
}

@DataContract
open class AiWalletLineDto
{
    @DataMember
    open var kind:String? = null

    @DataMember
    open var credits:Long? = null

    @DataMember
    open var reference:String? = null

    @DataMember
    open var purchasedBalance:Long? = null

    @DataMember
    open var includedUsed:Long? = null

    @DataMember
    open var purchasedUsed:Long? = null

    @DataMember
    open var atUtc:Date? = null
}

open class AccessInformationDto
{
    open var ip:String? = null
    open var date:Date? = null
    open var timeZone:String? = null
}

enum class PermissionEffect
{
    Allow,
    Deny,
}

@DataContract
open class ImportUserErrorDto
{
    @DataMember(Name="code")
    @SerializedName("code")
    open var code:String? = null

    @DataMember(Name="message")
    @SerializedName("message")
    open var message:String? = null
}

@DataContract
open class MembershipTriggerEventValueDto
{
    @DataMember
    open var key:String? = null

    @DataMember
    open var owner:String? = null

    @DataMember
    open var label:String? = null

    @DataMember
    open var resolver:String? = null
}

@DataContract
open class MembershipEmailActionSettingsDto
{
    @DataMember
    open var sendEmail:Boolean? = null

    @DataMember
    open var template:MembershipMessageTemplateDto? = null

    @DataMember
    open var callback:String? = null
}

open class SchemaIndexDto
{
    @DataMember
    open var name:String? = null

    @DataMember
    open var keys:ArrayList<String> = ArrayList<String>()

    @DataMember
    open var unique:Boolean? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var field:String? = null
}

@DataContract
open class WorkflowPortInputDto
{
    @DataMember
    open var from:String? = null

    @DataMember
    open var exit:String? = null

    @DataMember
    open var format:String? = null

    @DataMember
    open var collection:String? = null
}

@DataContract
open class WorkflowPortUsedDto
{
    @DataMember
    open var stepId:String? = null

    @DataMember
    open var format:String? = null

    @DataMember
    open var collection:String? = null
}

@DataContract
open class WorkflowPortTakeDto
{
    @DataMember
    open var field:String? = null

    @DataMember
    open var accepts:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class WorkflowWaitSlotDto
{
    /**
    * As the author wrote it: a usr_ id, role:<name>, tag:<name>, role:<name>+tag:<name> or teamrole:<name>. Show this.
    */
    @DataMember
    @ApiMember(Description="As the author wrote it: a usr_ id, role:<name>, tag:<name>, role:<name>+tag:<name> or teamrole:<name>. Show this.")
    open var label:String? = null

    @DataMember
    open var userId:String? = null

    @DataMember
    open var role:String? = null

    @DataMember
    open var tag:String? = null

    @DataMember
    open var teamRole:Boolean? = null

    /**
    * Set when this slot is an AI agent's: the agent's id in the step. `userId` is then the agent's service user.
    */
    @DataMember
    @ApiMember(Description="Set when this slot is an AI agent's: the agent's id in the step. `userId` is then the agent's service user.")
    open var agent:String? = null

    /**
    * The reason given with the answer that filled this slot. An AI agent always gives one.
    */
    @DataMember
    @ApiMember(Description="The reason given with the answer that filled this slot. An AI agent always gives one.")
    open var reason:String? = null

    @DataMember
    open var answeredBy:String? = null

    @DataMember
    open var decision:String? = null

    @DataMember
    open var at:Date? = null

    /**
    * True = somebody who was not asked answered for this slot, using the override right.
    */
    @DataMember
    @ApiMember(Description="True = somebody who was not asked answered for this slot, using the override right.")
    open var override:Boolean? = null
}

@DataContract
open class WorkflowWaitAnswerDto
{
    @DataMember
    open var userId:String? = null

    @DataMember
    open var kind:String? = null

    @DataMember
    open var reason:String? = null

    @DataMember
    open var decision:String? = null

    /**
    * Which slots this answer filled (places in `slots`, from 0). One person who matches two rules fills both with one answer.
    */
    @DataMember
    @ApiMember(Description="Which slots this answer filled (places in `slots`, from 0). One person who matches two rules fills both with one answer.")
    open var slots:ArrayList<Int>? = null

    /**
    * True = this person was not asked and answered on the override right.
    */
    @DataMember
    @ApiMember(Description="True = this person was not asked and answered on the override right.")
    open var override:Boolean? = null

    @DataMember
    open var at:Date? = null
}

open class AiProjectContextModuleWireDto
{
    open var name:String? = null
    open var integrationsReadable:Boolean? = null
    open var integrations:ArrayList<AiProjectContextIntegrationWireDto>? = null
}

@DataContract
open class EmailRecipientDto
{
    @DataMember
    open var emailAddress:String? = null

    @DataMember
    open var language:String? = null

    @DataMember
    open var timeZoneId:String? = null

    @DataMember
    open var userTokenMappings:ArrayList<TokenMappingDto>? = null
}

enum class EmailRecipientField
{
    NotSet,
    To,
    Cc,
    Bcc,
}

enum class RecipientRemovalReason
{
    NotSet,
    OptedOut,
    Compliance,
    Undeliverable,
}

enum class CampaignNotificationStatus
{
    Completed,
    BlockedByUserPreferenceBlockAll,
    BlockedByUserPreferenceBlockByTag,
    Failed,
    Viewed,
    Clicked,
    BlockedByValidation,
}

enum class NotificationAttemptOutcome
{
    Accepted,
    Failed,
    Blocked,
}

enum class SendErrorCategory
{
    Unknown,
    Transient,
    Permanent,
    Ambiguous,
}

enum class NotificationAttemptTrigger
{
    Initial,
    AutoRetry,
    ManualRetry,
}

@DataContract
open class SmsRecipientDto
{
    @DataMember
    open var phoneNumber:String? = null

    @DataMember
    open var userId:String? = null

    @DataMember
    open var language:String? = null

    @DataMember
    open var userTokenMappings:ArrayList<TokenMappingDto>? = null

    @DataMember
    open var timeZoneId:String? = null

    @DataMember
    open var record:String? = null
}

@DataContract
open class PushRecipientDto
{
    @DataMember
    open var deviceTokens:ArrayList<PushDeviceDeliveryTokenDto> = ArrayList<PushDeviceDeliveryTokenDto>()

    @DataMember
    open var userId:String? = null

    @DataMember
    open var language:String? = null

    @DataMember
    open var userTokenMappings:ArrayList<TokenMappingDto>? = null

    @DataMember
    open var timeZoneId:String? = null

    @DataMember
    open var record:String? = null
}

enum class DeploymentMode
{
    Managed,
    SelfHosted,
    Enterprise,
}

enum class MarketplaceParameterLocation
{
    Body,
    Header,
    Query,
    Path,
}

enum class EmailTemplateEngine
{
    NotSet,
    Handlebars,
    Mjml,
    Liquid,
    Razor,
    Mustache,
}

open class NotificationsSettingsGroupDto
{
    open var tag:String? = null
    open var tags:ArrayList<String> = ArrayList<String>()
}

@DataContract
open class MembershipMessageTemplateDto
{
    @DataMember
    open var id:String? = null
}

open class AiProjectContextIntegrationWireDto
{
    open var id:String? = null
    open var name:String? = null
    open var kind:String? = null
    open var enabled:Boolean? = null
    open var defaultIn:ArrayList<String> = ArrayList<String>()
    open var env:String? = null
}

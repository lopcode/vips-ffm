package app.photofox.vipsffm.enums;

import app.photofox.vipsffm.VImage;
import app.photofox.vipsffm.VNamedEnum;
import java.lang.Override;
import java.lang.String;

/// The set of supported CICP transfer functions. See [VImage#CICP2scRGB].
public enum VipsCICPTransferCharacteristics implements VNamedEnum {
  CICP_TRANSFER_BT709("VIPS_CICP_TRANSFER_BT709", "bt709", 1),

  CICP_TRANSFER_UNSPECIFIED("VIPS_CICP_TRANSFER_UNSPECIFIED", "unspecified", 2),

  /// Gamma 2.2
  CICP_TRANSFER_BT470M("VIPS_CICP_TRANSFER_BT470M", "bt470m", 4),

  /// Gamma 2.8
  CICP_TRANSFER_BT470BG("VIPS_CICP_TRANSFER_BT470BG", "bt470bg", 5),

  CICP_TRANSFER_BT601("VIPS_CICP_TRANSFER_BT601", "bt601", 6),

  CICP_TRANSFER_SMPTE240("VIPS_CICP_TRANSFER_SMPTE240", "smpte240", 7),

  CICP_TRANSFER_LINEAR("VIPS_CICP_TRANSFER_LINEAR", "linear", 8),

  CICP_TRANSFER_LOG_100("VIPS_CICP_TRANSFER_LOG_100", "log-100", 9),

  CICP_TRANSFER_LOG_100_SQRT10("VIPS_CICP_TRANSFER_LOG_100_SQRT10", "log-100-sqrt10", 10),

  CICP_TRANSFER_IEC61966("VIPS_CICP_TRANSFER_IEC61966", "iec61966", 11),

  CICP_TRANSFER_BT1361("VIPS_CICP_TRANSFER_BT1361", "bt1361", 12),

  CICP_TRANSFER_SRGB("VIPS_CICP_TRANSFER_SRGB", "srgb", 13),

  CICP_TRANSFER_BT2020_10BIT("VIPS_CICP_TRANSFER_BT2020_10BIT", "bt2020-10bit", 14),

  CICP_TRANSFER_BT2020_12BIT("VIPS_CICP_TRANSFER_BT2020_12BIT", "bt2020-12bit", 15),

  /// Also known as ITU-R BT.2100 PQ
  CICP_TRANSFER_PQ("VIPS_CICP_TRANSFER_PQ", "pq", 16),

  CICP_TRANSFER_SMPTE428("VIPS_CICP_TRANSFER_SMPTE428", "smpte428", 17),

  /// Also known as ITU-R BT.2100 HLG
  CICP_TRANSFER_HLG("VIPS_CICP_TRANSFER_HLG", "hlg", 18);

  public static final String parentName = "VipsCICPTransferCharacteristics";

  private final String vipsName;

  private final String vipsNickname;

  private final int rawValue;

  VipsCICPTransferCharacteristics(String vipsName, String vipsNickname, int rawValue) {
    this.vipsName = vipsName;
    this.vipsNickname = vipsNickname;
    this.rawValue = rawValue;
  }

  @Override
  public String getName() {
    return this.vipsName;
  }

  @Override
  public String getNickname() {
    return this.vipsNickname;
  }

  @Override
  public int getRawValue() {
    return this.rawValue;
  }
}

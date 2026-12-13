package app.photofox.vipsffm.enums;

import app.photofox.vipsffm.VImage;
import app.photofox.vipsffm.VNamedEnum;
import java.lang.Override;
import java.lang.String;

/// The set of supported CICP primaries. See [VImage#CICP2scRGB].
public enum VipsCICPColourPrimaries implements VNamedEnum {
  CICP_COLOUR_PRIMARIES_BT709("VIPS_CICP_COLOUR_PRIMARIES_BT709", "bt709", 1),

  CICP_COLOUR_PRIMARIES_UNSPECIFIED("VIPS_CICP_COLOUR_PRIMARIES_UNSPECIFIED", "unspecified", 2),

  CICP_COLOUR_PRIMARIES_BT470M("VIPS_CICP_COLOUR_PRIMARIES_BT470M", "bt470m", 4),

  CICP_COLOUR_PRIMARIES_BT470BG("VIPS_CICP_COLOUR_PRIMARIES_BT470BG", "bt470bg", 5),

  CICP_COLOUR_PRIMARIES_BT601("VIPS_CICP_COLOUR_PRIMARIES_BT601", "bt601", 6),

  CICP_COLOUR_PRIMARIES_SMPTE240("VIPS_CICP_COLOUR_PRIMARIES_SMPTE240", "smpte240", 7),

  CICP_COLOUR_PRIMARIES_GENERIC_FILM("VIPS_CICP_COLOUR_PRIMARIES_GENERIC_FILM", "generic-film", 8),

  CICP_COLOUR_PRIMARIES_BT2020("VIPS_CICP_COLOUR_PRIMARIES_BT2020", "bt2020", 9),

  CICP_COLOUR_PRIMARIES_SMPTE428("VIPS_CICP_COLOUR_PRIMARIES_SMPTE428", "smpte428", 10),

  /// Also knows as dci-p3
  CICP_COLOUR_PRIMARIES_SMPTE431("VIPS_CICP_COLOUR_PRIMARIES_SMPTE431", "dci-p3", 11),

  /// Also known as display-p3
  CICP_COLOUR_PRIMARIES_SMPTE432("VIPS_CICP_COLOUR_PRIMARIES_SMPTE432", "display-p3", 12),

  CICP_COLOUR_PRIMARIES_EBU3213("VIPS_CICP_COLOUR_PRIMARIES_EBU3213", "ebu3213", 22);

  public static final String parentName = "VipsCICPColourPrimaries";

  private final String vipsName;

  private final String vipsNickname;

  private final int rawValue;

  VipsCICPColourPrimaries(String vipsName, String vipsNickname, int rawValue) {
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

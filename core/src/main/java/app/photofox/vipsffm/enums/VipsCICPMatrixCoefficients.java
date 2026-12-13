package app.photofox.vipsffm.enums;

import app.photofox.vipsffm.VNamedEnum;
import java.lang.Override;
import java.lang.String;

/// The CICP matrix coefficients. Only the identity matrix is supported.
public enum VipsCICPMatrixCoefficients implements VNamedEnum {
  /// Identity
  CICP_MATRIX_RGB("VIPS_CICP_MATRIX_RGB", "rgb", 0),

  CICP_MATRIX_BT709("VIPS_CICP_MATRIX_BT709", "bt709", 1),

  CICP_MATRIX_UNSPECIFIED("VIPS_CICP_MATRIX_UNSPECIFIED", "unspecified", 2),

  CICP_MATRIX_FCC("VIPS_CICP_MATRIX_FCC", "fcc", 4),

  CICP_MATRIX_BT470BG("VIPS_CICP_MATRIX_BT470BG", "bt470bg", 5),

  CICP_MATRIX_BT601("VIPS_CICP_MATRIX_BT601", "bt601", 6),

  CICP_MATRIX_SMPTE240("VIPS_CICP_MATRIX_SMPTE240", "smpte240", 7),

  CICP_MATRIX_YCGCO("VIPS_CICP_MATRIX_YCGCO", "ycgco", 8),

  CICP_MATRIX_BT2020_NCL("VIPS_CICP_MATRIX_BT2020_NCL", "bt2020-ncl", 9),

  CICP_MATRIX_BT2020_CL("VIPS_CICP_MATRIX_BT2020_CL", "bt2020-cl", 10),

  CICP_MATRIX_SMPTE2085("VIPS_CICP_MATRIX_SMPTE2085", "smpte2085", 11),

  CICP_MATRIX_CHROMA_NCL("VIPS_CICP_MATRIX_CHROMA_NCL", "chroma-ncl", 12),

  CICP_MATRIX_CHROMA_CL("VIPS_CICP_MATRIX_CHROMA_CL", "chroma-cl", 13),

  CICP_MATRIX_ICTCP("VIPS_CICP_MATRIX_ICTCP", "ictcp", 14);

  public static final String parentName = "VipsCICPMatrixCoefficients";

  private final String vipsName;

  private final String vipsNickname;

  private final int rawValue;

  VipsCICPMatrixCoefficients(String vipsName, String vipsNickname, int rawValue) {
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

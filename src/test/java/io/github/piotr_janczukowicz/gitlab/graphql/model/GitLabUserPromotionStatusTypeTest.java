package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabUserPromotionStatusTypeTest extends AbstractOpenStringEnumTest<GitLabUserPromotionStatusType> {

    GitLabUserPromotionStatusTypeTest() {
        super(
                GitLabUserPromotionStatusType.class,
                GitLabUserPromotionStatusType::of,
                GitLabUserPromotionStatusType::value,
                "unknown-value",
                GitLabUserPromotionStatusType.UNRECOGNIZED);
    }
}

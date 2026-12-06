package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiDomainSettingTypeTest extends AbstractClosedStringEnumTest<GitLabAiDomainSettingType> {

    GitLabAiDomainSettingTypeTest() {
        super(
                GitLabAiDomainSettingType.class,
                GitLabAiDomainSettingType::of,
                GitLabAiDomainSettingType::value,
                "unknown-value");
    }
}

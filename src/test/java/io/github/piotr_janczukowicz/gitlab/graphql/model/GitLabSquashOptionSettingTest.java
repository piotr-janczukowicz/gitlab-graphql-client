package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSquashOptionSettingTest extends AbstractClosedStringEnumTest<GitLabSquashOptionSetting> {

    GitLabSquashOptionSettingTest() {
        super(
                GitLabSquashOptionSetting.class,
                GitLabSquashOptionSetting::of,
                GitLabSquashOptionSetting::value,
                "unknown-value");
    }
}

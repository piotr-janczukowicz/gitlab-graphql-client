package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigJobRestrictionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigNeedSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiConfigJobV2SelectorImplTest {

    private static final String RESPONSE = "{" + "\"afterScript\":[\"x\"]" + "," + "\"allowFailure\":true" + ","
            + "\"beforeScript\":[\"x\"]" + "," + "\"environment\":\"x\"" + "," + "\"except\":{\"refs\": [\"x\"]}" + ","
            + "\"groupName\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"needs\":[{\"name\": \"x\"}]" + ","
            + "\"only\":{\"refs\": [\"x\"]}" + "," + "\"script\":[\"x\"]" + "," + "\"stage\":\"x\"" + ","
            + "\"tags\":[\"x\"]" + "," + "\"when\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigJobV2SelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.afterScript());
        values.add(selector.allowFailure());
        values.add(selector.beforeScript());
        values.add(selector.environment());
        values.add(selector.except(GitLabCiConfigJobRestrictionSelector::refs));
        values.add(selector.groupName());
        values.add(selector.name());
        values.add(selector.needs(GitLabCiConfigNeedSelector::name));
        values.add(selector.only(GitLabCiConfigJobRestrictionSelector::refs));
        values.add(selector.script());
        values.add(selector.stage());
        values.add(selector.tags());
        values.add(selector.when());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigJobV2SelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiConfigJobV2SelectorImpl::new, GitLabCiConfigJobV2SelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        true,
                        List.of("x"),
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        List.of("x"),
                        List.of("x"),
                        List.of("x"),
                        "x",
                        List.of("x"),
                        "x");
    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStatusActionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabDetailedStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"action\":{\"buttonTitle\": \"x\"}" + ","
            + "\"deploymentDetailsPath\":\"x\"" + "," + "\"detailsPath\":\"x\"" + "," + "\"favicon\":\"x\"" + ","
            + "\"group\":\"x\"" + "," + "\"hasDetails\":true" + "," + "\"icon\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"label\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"text\":\"x\"" + "," + "\"tooltip\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDetailedStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.action(GitLabStatusActionSelector::buttonTitle));
        values.add(selector.deploymentDetailsPath());
        values.add(selector.detailsPath());
        values.add(selector.favicon());
        values.add(selector.group());
        values.add(selector.hasDetails());
        values.add(selector.icon());
        values.add(selector.id());
        values.add(selector.label());
        values.add(selector.name());
        values.add(selector.text());
        values.add(selector.tooltip());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDetailedStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDetailedStatusSelectorImpl::new,
                GitLabDetailedStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", true, "x", "x", "x", "x", "x", "x");
    }
}

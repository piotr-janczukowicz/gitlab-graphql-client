package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecondarySecurityFeatureSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityFeatureSelectorImplTest {

    private static final String RESPONSE = "{" + "\"anchor\":\"x\"" + "," + "\"configurationHelpPath\":\"x\"" + ","
            + "\"description\":\"x\"" + "," + "\"helpPath\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"secondary\":{\"configurationText\": \"x\"}" + "," + "\"shortName\":\"x\"" + "," + "\"type\":\"x\""
            + "}";

    private static List<Object> readWithArguments(final GitLabSecurityFeatureSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.anchor());
        values.add(selector.configurationHelpPath());
        values.add(selector.description());
        values.add(selector.helpPath());
        values.add(selector.name());
        values.add(selector.secondary(GitLabSecondarySecurityFeatureSelector::configurationText));
        values.add(selector.shortName());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityFeatureSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityFeatureSelectorImpl::new,
                GitLabSecurityFeatureSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", "x", "x");
    }
}

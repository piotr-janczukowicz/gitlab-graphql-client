package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApiFuzzingScanMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApiFuzzingScanProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApiFuzzingCiConfigurationSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"scanModes\":[\"HAR\"]" + "," + "\"scanProfiles\":[{\"description\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabApiFuzzingCiConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.scanModes());
        values.add(selector.scanProfiles(GitLabApiFuzzingScanProfileSelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabApiFuzzingCiConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabApiFuzzingCiConfigurationSelectorImpl::new,
                GitLabApiFuzzingCiConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(GitLabApiFuzzingScanMode.HAR), List.of("x"));
    }
}

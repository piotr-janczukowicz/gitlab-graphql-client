package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVirtualRegistriesSettingSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateVirtualRegistriesSettingPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"virtualRegistriesSetting\":{\"enabled\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabUpdateVirtualRegistriesSettingPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.virtualRegistriesSetting(GitLabVirtualRegistriesSettingSelector::enabled));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUpdateVirtualRegistriesSettingPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUpdateVirtualRegistriesSettingPayloadSelectorImpl::new,
                GitLabUpdateVirtualRegistriesSettingPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), true);
    }
}

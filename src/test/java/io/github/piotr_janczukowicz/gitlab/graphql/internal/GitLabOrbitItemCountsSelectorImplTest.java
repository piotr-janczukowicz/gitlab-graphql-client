package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountAreaSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountDomainSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitItemCountsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"areas\":[{\"name\": \"x\"}]" + "," + "\"domains\":[{\"name\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitItemCountsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.areas(GitLabOrbitItemCountAreaSelector::name));
        values.add(selector.domains(GitLabOrbitItemCountDomainSelector::name));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitItemCountsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitItemCountsSelectorImpl::new,
                GitLabOrbitItemCountsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"));
    }
}

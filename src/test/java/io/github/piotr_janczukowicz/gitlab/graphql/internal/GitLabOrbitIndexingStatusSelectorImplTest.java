package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingDomainSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingPhase;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingProjectsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitIndexingStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"domains\":[{\"name\": \"x\"}]" + "," + "\"phase\":\"NOT_STARTED\""
            + "," + "\"projects\":{\"gaps\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitIndexingStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.domains(GitLabOrbitIndexingDomainSelector::name));
        values.add(selector.phase());
        values.add(selector.projects(GitLabOrbitIndexingProjectsSelector::gaps));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitIndexingStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitIndexingStatusSelectorImpl::new,
                GitLabOrbitIndexingStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), GitLabOrbitIndexingPhase.NOT_STARTED, 1);
    }
}
